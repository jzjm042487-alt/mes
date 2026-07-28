package com.yuejun.dgwebservice.timingTask;

import com.yuejun.plm.zhz.service.IGYLXKLsxgService;
import com.yuejun.plm.zhz.service.ILjqdLsxgZsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * 定时任务:将临时修改表的数据补全并同步数据至临改正式表中
 */
@TimingTaskComponent
public class TimingTaskLG {

    @Autowired
    private ILjqdLsxgZsService ljqdLsxgZsService;

    @Autowired
    private IGYLXKLsxgService gYLXKLsxgService;


        //@Scheduled(cron = "0 47 15 * * ? ")//每天的10.35
        public void allTask() {
            //将接口收到的零件清单，同步到零件清单临时表中;
//            System.out.println("------------------定时任务:将临时修改表的数据补全并同步数据至临改正式表中-------已经执行");
//            ljqdLsxgZsService.syncLjqdLsxgData();

            System.out.println("---------寻找到该卡对应的零件id，然后回填到临改的卡中--------");
            gYLXKLsxgService.findljIDreCard();

        }

}







