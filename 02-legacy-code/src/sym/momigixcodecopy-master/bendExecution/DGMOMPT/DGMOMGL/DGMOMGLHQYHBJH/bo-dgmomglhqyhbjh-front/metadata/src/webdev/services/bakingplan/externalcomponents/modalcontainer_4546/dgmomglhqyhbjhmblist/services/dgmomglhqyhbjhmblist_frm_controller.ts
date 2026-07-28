import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DGMOMGLHQYHBJHMBListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
     * 选择单条数据
     * @remarks 
     * @returns 
     */
  mymethod(method): any {
    console.log("调用的方法",method)
    //没有选择数据进行提示
    // this.frameContext.appContext.componentManager.get(['DGMOMGLHQYHBJHMBList-515i-component_dgmomglhqyhbjhmblist_left-data-grid-component', 'left-data-grid'])
    let selectdata = this.frameContext.appContext.componentManager.get(['DGMOMGLHQYHBJHMBList-haqt-component_dgmomglhqyhbjhmblist_left-data-grid-component', 'left-data-grid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择一条数据进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("只能选择一条数据进行操作!")
    } else {
      this.commandService.execute(method)
    }


  }
}