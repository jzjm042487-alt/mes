import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class PartInehistoryFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 红冲点击事件
   * @remarks 
   * @returns 
   */
  hongchong(mainid) {
    let id = mainid;//主表id
    //子表的ids集合;
    // let sonids = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].map(val => { return val.data.childId });
    let sonids=this.frameContext.appContext.componentManager.get(['PartInehistory-lcgs-component_partinehistory_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).checkedRows.map(val => { return val.id });
    //已经红冲过得就不可以再次红冲
    let selectdata = this.frameContext.appContext.componentManager.get(['PartInehistory-lcgs-component_partinehistory_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).checkedRows;
    let hongchongflag = selectdata.some(val => { return val.data.momFlag || val.data.momRedRush == '1' });//.some(val=>{return val.data.momFlag || val.data.momRedRush})
    console.log('hongchongflag', hongchongflag)
    if (selectdata.length == 0) {
      return this.messageService.warning("当前未进行数据选中，请选中一条数据后进行操作!")
    } else if (hongchongflag) {
      return this.messageService.warning("已红冲的数据不可以再次红冲!")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'copydatark';
      const body = {
        childIds: sonids,
        mainId: id,
        requestInfo: requestInfo
      }
      //调用构件
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("红冲完成!");
          //更新主表
            this.commandService.execute("Load1", "root-component")//调用主表的加载
        })
      })
    }

  }
}
