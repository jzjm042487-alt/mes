import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class WorkshopProMainWHFrmControllerService {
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
    // console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择一条数据进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("只能选择一条数据进行操作!")
    } else{
      this.commandService.execute(method)
    }

  }

  /**
   * 删除点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    console.log(6666)
    let mainIds=this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid'])["checkedRows"].map(item=>{return item.id});
     const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'checkdelete';
      const body = {
       mainIds:mainIds,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.commandService.execute("rootviewmodelRemoveRows1")
        // console.log("删除点击事件",res)
        // this.frameContext.repository.updateById("").subscribe(() => {
        //   this.messageService.info("报工成功!");
        //   // this.commandService.execute("rootviewmodelrefresh1")
        // })
      })
  }
}
