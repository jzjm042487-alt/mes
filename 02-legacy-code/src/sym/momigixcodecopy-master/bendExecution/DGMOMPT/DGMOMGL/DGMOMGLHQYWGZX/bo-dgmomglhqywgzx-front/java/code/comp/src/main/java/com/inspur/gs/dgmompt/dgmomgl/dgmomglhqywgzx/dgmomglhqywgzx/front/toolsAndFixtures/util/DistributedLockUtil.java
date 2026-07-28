package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.util;

import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Redis分布式锁工具类
 * 用于解决多服务器并发操作导致的锁表问题
 *
 * @Author sym
 * @Date 2024
 */
public class DistributedLockUtil {

    private static final Logger logger = LoggerFactory.getLogger(DistributedLockUtil.class);

    /**
     * 锁的前缀
     */
    private static final String LOCK_PREFIX = "GJGZ:LOCK:";

    /**
     * 默认锁超时时间（秒）
     */
    private static final long DEFAULT_LOCK_TIMEOUT = 30;

    /**
     * 默认获取锁等待时间（秒）
     */
    private static final long DEFAULT_WAIT_TIMEOUT = 10;

    /**
     * 重试间隔（毫秒）
     */
    private static final long RETRY_INTERVAL = 100;

    /**
     * 释放锁的Lua脚本，保证原子性
     */
    private static final String RELEASE_LOCK_SCRIPT =
            "if redis.call('get', KEYS[1]) == ARGV[1] then " +
                    "return redis.call('del', KEYS[1]) " +
                    "else " +
                    "return 0 " +
                    "end";

    private static StringRedisTemplate redisTemplate;

    /**
     * 获取RedisTemplate实例
     */
    private static StringRedisTemplate getRedisTemplate() {
        if (redisTemplate == null) {
            synchronized (DistributedLockUtil.class) {
                if (redisTemplate == null) {
                    try {
                        redisTemplate = SpringBeanUtils.getBean(StringRedisTemplate.class);
                    } catch (Exception e) {
                        logger.error("获取StringRedisTemplate失败，分布式锁功能将不可用", e);
                    }
                }
            }
        }
        return redisTemplate;
    }

    /**
     * 获取分布式锁
     *
     * @param lockKey     锁的key
     * @param waitTimeout 等待获取锁的最大时间（秒）
     * @param lockTimeout 锁的自动过期时间（秒）
     * @return 锁的值（用于释放锁），获取失败返回null
     */
    public static String tryLock(String lockKey, long waitTimeout, long lockTimeout) {
        StringRedisTemplate template = getRedisTemplate();
        if (template == null) {
            logger.warn("RedisTemplate未初始化，跳过分布式锁");
            return UUID.randomUUID().toString(); // 返回一个值让业务继续执行
        }

        String fullKey = LOCK_PREFIX + lockKey;
        String lockValue = UUID.randomUUID().toString();
        long startTime = System.currentTimeMillis();
        long waitTimeoutMillis = waitTimeout * 1000;

        while (System.currentTimeMillis() - startTime < waitTimeoutMillis) {
            try {
                Boolean success = template.opsForValue().setIfAbsent(fullKey, lockValue, lockTimeout, TimeUnit.SECONDS);
                if (Boolean.TRUE.equals(success)) {
                    logger.debug("获取分布式锁成功: key={}, value={}", fullKey, lockValue);
                    return lockValue;
                }
                // 等待一段时间后重试
                Thread.sleep(RETRY_INTERVAL);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                logger.error("获取分布式锁被中断: key={}", fullKey);
                return null;
            } catch (Exception e) {
                logger.error("获取分布式锁异常: key={}", fullKey, e);
                return null;
            }
        }

        logger.warn("获取分布式锁超时: key={}, waitTimeout={}s", fullKey, waitTimeout);
        return null;
    }

    /**
     * 获取分布式锁（使用默认超时时间）
     *
     * @param lockKey 锁的key
     * @return 锁的值，获取失败返回null
     */
    public static String tryLock(String lockKey) {
        return tryLock(lockKey, DEFAULT_WAIT_TIMEOUT, DEFAULT_LOCK_TIMEOUT);
    }

    /**
     * 释放分布式锁
     *
     * @param lockKey   锁的key
     * @param lockValue 锁的值（获取锁时返回的值）
     * @return 是否释放成功
     */
    public static boolean releaseLock(String lockKey, String lockValue) {
        if (lockValue == null) {
            return true;
        }

        StringRedisTemplate template = getRedisTemplate();
        if (template == null) {
            return true;
        }

        String fullKey = LOCK_PREFIX + lockKey;
        try {
            DefaultRedisScript<Long> script = new DefaultRedisScript<>(RELEASE_LOCK_SCRIPT, Long.class);
            Long result = template.execute(script, Collections.singletonList(fullKey), lockValue);
            boolean success = result != null && result > 0;
            if (success) {
                logger.debug("释放分布式锁成功: key={}", fullKey);
            } else {
                logger.warn("释放分布式锁失败（锁可能已过期或被其他线程释放）: key={}", fullKey);
            }
            return success;
        } catch (Exception e) {
            logger.error("释放分布式锁异常: key={}", fullKey, e);
            return false;
        }
    }

    /**
     * 批量获取分布式锁
     *
     * @param lockKeys    锁的key列表
     * @param waitTimeout 等待获取锁的最大时间（秒）
     * @param lockTimeout 锁的自动过期时间（秒）
     * @return 锁信息列表，获取失败返回null（会自动释放已获取的锁）
     */
    public static List<LockInfo> tryLockBatch(List<String> lockKeys, long waitTimeout, long lockTimeout) {
        if (lockKeys == null || lockKeys.isEmpty()) {
            return new ArrayList<>();
        }

        List<LockInfo> acquiredLocks = new ArrayList<>();

        for (String lockKey : lockKeys) {
            String lockValue = tryLock(lockKey, waitTimeout, lockTimeout);
            if (lockValue == null) {
                // 获取锁失败，释放已获取的所有锁
                releaseLockBatch(acquiredLocks);
                return null;
            }
            acquiredLocks.add(new LockInfo(lockKey, lockValue));
        }

        return acquiredLocks;
    }

    /**
     * 批量释放分布式锁
     *
     * @param lockInfos 锁信息列表
     */
    public static void releaseLockBatch(List<LockInfo> lockInfos) {
        if (lockInfos == null || lockInfos.isEmpty()) {
            return;
        }
        for (LockInfo lockInfo : lockInfos) {
            releaseLock(lockInfo.getLockKey(), lockInfo.getLockValue());
        }
    }

    /**
     * 锁信息类
     */
    public static class LockInfo {
        private final String lockKey;
        private final String lockValue;

        public LockInfo(String lockKey, String lockValue) {
            this.lockKey = lockKey;
            this.lockValue = lockValue;
        }

        public String getLockKey() {
            return lockKey;
        }

        public String getLockValue() {
            return lockValue;
        }
    }

    /**
     * 带分布式锁执行业务逻辑
     *
     * @param lockKey  锁的key
     * @param supplier 业务逻辑
     * @param <T>      返回值类型
     * @return 业务逻辑执行结果
     * @throws Exception 获取锁失败或业务逻辑异常
     */
    public static <T> T executeWithLock(String lockKey, LockSupplier<T> supplier) throws Exception {
        String lockValue = tryLock(lockKey);
        if (lockValue == null) {
            throw new RuntimeException("系统繁忙，请稍后重试！");
        }
        try {
            return supplier.get();
        } finally {
            releaseLock(lockKey, lockValue);
        }
    }

    /**
     * 带返回值的函数式接口
     */
    @FunctionalInterface
    public interface LockSupplier<T> {
        T get() throws Exception;
    }
}

