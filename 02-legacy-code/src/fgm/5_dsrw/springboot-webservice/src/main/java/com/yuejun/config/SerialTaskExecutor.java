package com.yuejun.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Date;
import javax.annotation.PreDestroy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 定时任务串行执行器。
 * <p>
 * 目的：解决 {@code @Scheduled} 默认单线程调度器“整点触发被占用线程丢弃”的问题，
 * 同时保证所有定时任务严格串行执行（业务有先后顺序/数据依赖，绝不能并发）。
 * <p>
 * 工作方式：
 * <ul>
 *   <li>定时方法被 cron 触发时，只调用 {@link #submit(String, Runnable)} 把任务放入队列后立即返回，
 *       不会错过任何一次整点触发；</li>
 *   <li>内部使用单线程执行队列，任务按到达顺序逐个执行，天然满足“先触发的先跑、不能并发”；</li>
 *   <li>单个任务异常被捕获并记录日志，不会中断后续任务，也不会让该任务被调度器永久移除。</li>
 * </ul>
 *
 * @author fgm
 */
@Component
public class SerialTaskExecutor {

    private static final Logger log = LoggerFactory.getLogger(SerialTaskExecutor.class);

    /** 队列中累计提交的任务总数（用于监控，非阻塞计数） */
    private final AtomicLong submittedCount = new AtomicLong(0);
    /** 累计已完成（无论成功/失败）的任务总数 */
    private final AtomicLong completedCount = new AtomicLong(0);

    /** 单线程串行执行：保证业务任务之间绝不并发，且按到达顺序执行。 */
    private final ExecutorService serial = Executors.newSingleThreadExecutor(new ThreadFactory() {
        private final AtomicInteger counter = new AtomicInteger(0);

        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "dg-serial-task-" + counter.incrementAndGet());
            t.setDaemon(true);
            return t;
        }
    });

    /**
     * 提交一个定时任务到串行执行队列。
     * <p>
     * 该方法会立即返回，不阻塞调度线程，从而保证 cron 触发不会因前一个任务未完成而被丢弃。
     *
     * @param taskName 任务名称（用于日志识别）
     * @param task     真正的业务逻辑
     */
    public void submit(String taskName, Runnable task) {
        submittedCount.incrementAndGet();
        serial.submit(() -> {
            long seq = submittedCount.get();
            long start = System.currentTimeMillis();
            log.info("[串行队列] >>> 任务入队执行开始 seq={}, name={}, 待执行前队列剩余约={}",
                    seq, taskName, submittedCount.get() - completedCount.get());
            try {
                task.run();
                long cost = System.currentTimeMillis() - start;
                log.info("[串行队列] <<< 任务执行成功 seq={}, name={}, 耗时={}ms, 时间={}",
                        seq, taskName, cost, new Date());
            } catch (Throwable e) {
                // 关键：捕获并吞掉异常，避免污染串行队列中后续任务的执行，
                // 同时避免 @Scheduled 周期任务因抛出未捕获异常被调度器永久移除。
                long cost = System.currentTimeMillis() - start;
                log.error("[串行队列] !!! 任务执行失败 seq={}, name={}, 耗时={}ms, 时间={}, 错误={}",
                        seq, taskName, cost, new Date(), e.getMessage(), e);
            } finally {
                completedCount.incrementAndGet();
            }
        });
    }

    /** 已提交任务总数 */
    public long getSubmittedCount() {
        return submittedCount.get();
    }

    /** 已完成任务总数 */
    public long getCompletedCount() {
        return completedCount.get();
    }

    /** 当前排队/执行中的任务数（近似值）。 */
    public long getPendingCount() {
        return submittedCount.get() - completedCount.get();
    }

    /**
     * 应用关闭时优雅停机：拒绝新任务，等待已提交任务执行完毕（最多 60 秒）。
     * 由 Spring 容器销毁时回调。
     */
    @PreDestroy
    public void shutdown() {
        log.info("[串行队列] 收到关闭信号，等待队列内任务执行完毕（最多 60 秒）... 当前待执行={}, 已提交={}, 已完成={}",
                getPendingCount(), getSubmittedCount(), getCompletedCount());
        serial.shutdown();
        try {
            if (!serial.awaitTermination(60, TimeUnit.SECONDS)) {
                log.warn("[串行队列] 等待 60 秒后仍有任务未完成，强制关闭");
                serial.shutdownNow();
            }
        } catch (InterruptedException e) {
            serial.shutdownNow();
            Thread.currentThread().interrupt();
        }
        log.info("[串行队列] 已关闭");
    }
}
