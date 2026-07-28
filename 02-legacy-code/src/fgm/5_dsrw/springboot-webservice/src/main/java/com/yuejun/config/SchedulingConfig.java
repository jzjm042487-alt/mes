package com.yuejun.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

/**
 * Spring 定时任务调度配置。
 * <p>
 * 默认情况下，{@code @EnableScheduling} 使用单线程调度器（poolSize=1），
 * 这意味着所有 {@code @Scheduled} 方法共享一个线程：
 * 一旦某个 cron 方法体执行时间较长（例如提交任务到串行队列前的逻辑耗时），
 * 其它整点触发可能被错过。
 * <p>
 * 这里显式配置一个多线程 {@link ThreadPoolTaskScheduler}，保证每个 cron 触发都能被及时接收。
 * <p>
 * 注意：业务任务的“串行执行”由 {@link SerialTaskExecutor} 保证，与本调度线程池的并发度无关。
 * 即：调度线程池可以并发接收多个 cron 触发（让触发不丢失），
 * 但每个触发最终都提交到 {@link SerialTaskExecutor} 的单线程队列里，业务仍然严格串行。
 *
 * @author fgm
 */
@Configuration
public class SchedulingConfig implements SchedulingConfigurer {

    /** 调度线程池大小：2 足够及时接收所有 cron 触发（业务串行由 SerialTaskExecutor 保证）。 */
    private static final int POOL_SIZE = 2;

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(POOL_SIZE);
        scheduler.setThreadNamePrefix("dg-cron-");
        scheduler.setWaitForTasksToCompleteOnShutdown(true);
        scheduler.setAwaitTerminationSeconds(30);
        scheduler.initialize();
        taskRegistrar.setTaskScheduler(scheduler);
    }
}
