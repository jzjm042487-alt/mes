import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class PartOuthistoryFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**test */
  test() {
    console.log(969696)
  }

  /**
   * 红冲点击事件
   * @remarks 
   * @returns 
   */
  hongchong(mainid) {
    let id = mainid;//主表id
    //子表的ids集合;
    // let sonids = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].map(val => { return val.data.childId });
    let sonids = this.frameContext.appContext.componentManager.get(['PartOuthistory-3q3b-component_partouthistory_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).checkedRows.map(val => { return val.id });
    //已经红冲过得就不可以再次红冲
    let selectdata = this.frameContext.appContext.componentManager.get(['PartOuthistory-3q3b-component_partouthistory_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).checkedRows;
    let hongchongflag = selectdata.some(val => { return val.data.momFlag || val.data.momRedRush == '1' });

    // let sendarr=selectdata.map(item =>{return item.data.id + ',' + item.data.momCopyId?item.data.momCopyId:item.data.momBBID});
    let sendarr = selectdata.map(item => {
      const id = item.data.id;
      const copyId = item.data.momCopyId || item.data.momBBID; // 简化为逻辑或操作
      return `${id},${copyId}`; // 使用模板字符串提高可读性
    });
    console.log('sendarr', sendarr, "selectdata", selectdata)

    if (selectdata.length == 0) {
      return this.messageService.warning("当前未进行数据选中，请选中一条数据后进行操作!")
    } else if (hongchongflag) {
      return this.messageService.warning("已红冲的数据不可以再次红冲!")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'copydatack';
      const body = {
        childIds: sendarr,
        mainId: id,
        requestInfo: requestInfo
      }
      //调用构件
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("红冲完成!");
          this.commandService.execute("Load1", "root-component")//调用主表的加载

        })
      })
    }
  }
}
