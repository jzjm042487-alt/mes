import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { tap, switchMap } from 'rxjs/operators';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { of } from 'rxjs/observable/of';
@Injectable()
export class MomReportingEquipmentFrmControllerService {
  constructor(private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService) { }

  /**
   * 报工点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    // console.log(989898)
    //未选中数据不可以弹
    if (this.frameContext.bindingData.list.length < 1) {
      this.messageService.info("未选中数据不可报工")
    } else if (this.frameContext.bindingData.list.length > 0) {
      //调用弹窗方法
      this.commandService.execute("rootviewmodelopenDialog1")
    }

  }

  /**
   * 筛选方案查询事件
   * @remarks 
   * @returns 
   */
  querySchemeOnQuery(): any {
    //先查询再跳转
    //获取筛选的值
    var laniddat = this.frameContext.viewModel.uiState['originalFilterConditionList'];
    laniddat = JSON.parse(laniddat);
    var landId = laniddat[0]['Value'];
    // console.log("获取筛选的值", landId)

    //设置vo上的变量Lanid
    if (landId.length > 0) {
      //设置了变量值传递给后端
      this.frameContext.viewModel.uiState['lineid'] = landId;
      //调用筛选方法
      this.commandService.execute("Filter1")
    }

  }
}
