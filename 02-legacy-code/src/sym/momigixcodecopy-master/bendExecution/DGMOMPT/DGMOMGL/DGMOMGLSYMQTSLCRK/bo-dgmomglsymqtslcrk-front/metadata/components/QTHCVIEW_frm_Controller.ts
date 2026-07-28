import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class QTHCVIEWFrmControllerService {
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
    console.log(mainid)
    //需要判断当前组件是入库还是出库
    let flag = this.frameContext.uiState['type'] == "qtrk" ? true : false;
    if (flag) {
      //入库红冲
      let sonids = this.frameContext.appContext.componentManager.get(['QTHCVIEW-tfjy-component_qthcview_ljslcrkmx-component', 'dataGrid_ljslcrkmx']).checkedRows.map(val => { return val.id });
      //已经红冲过得就不可以再次红冲
      let selectdata = this.frameContext.appContext.componentManager.get(['QTHCVIEW-tfjy-component_qthcview_ljslcrkmx-component', 'dataGrid_ljslcrkmx']).checkedRows;
      let hongchongflag2 = selectdata.some(val => { return val.data.momRedRush == '2' });
      let hongchongflag = selectdata.some(val => { return val.data.momRedRush == '1' });//.some(val=>{return val.data.momFlag || val.data.momRedRush})
      // console.log('hongchongflag', hongchongflag)
      if (selectdata.length == 0) {
        return this.messageService.warning("当前未进行数据选中，请选中一条数据后进行操作!")
      } else if (hongchongflag) {
        return this.messageService.warning("已红冲的数据不可以再次红冲!")
      } else if (hongchongflag2) {
        return this.messageService.warning("已红冲的数据不可以再次红冲!")
      } else {
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'hongchong';
        const body = {
          childIds: sonids,
          mainId: mainid,
          flag: '0',//0 入库 1出库
          requestInfo: requestInfo
        }
        //调用构件
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            this.messageService.info("红冲完成!");
            console.log(8888)

            this.commandService.execute("Load1", "QTHCVIEW-tfjy-component_qthcview_root-component")
            // .subscribe(()=>{
            console.log(6666611)
            this.commandService.execute("rootviewmodelsearch1", "root-component")//调用主表的加载
            // })
            //更新主表
          })
        })
      }
    } else {
      //QTHCVIEW-p49q-component
      //出库红冲
      let sonids = this.frameContext.appContext.componentManager.get(['QTHCVIEW-p49q-component_qthcview_ljslcrkmx-component', 'dataGrid_ljslcrkmx']).checkedRows.map(val => { return val.id });
      //已经红冲过得就不可以再次红冲
      let selectdata = this.frameContext.appContext.componentManager.get(['QTHCVIEW-p49q-component_qthcview_ljslcrkmx-component', 'dataGrid_ljslcrkmx']).checkedRows;
      let hongchongflag = selectdata.some(val => { return val.data.momFlag || val.data.momRedRush == '1' });//.some(val=>{return val.data.momFlag || val.data.momRedRush})
      let hongchongflag2 = selectdata.some(val => { return val.data.momFlag || val.data.momRedRush == '2' });//.some(val=>{return val.data.momFlag || val.data.momRedRush})
      // console.log('hongchongflag', hongchongflag)
      if (selectdata.length == 0) {
        return this.messageService.warning("当前未进行数据选中，请选中一条数据后进行操作!")
      } else if (hongchongflag) {
        return this.messageService.warning("已红冲的数据不可以再次红冲!")
      } else if (hongchongflag2) {
        return this.messageService.warning("已红冲的数据不可以再次红冲!")
      } else {
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'hongchong';
        const body = {
          childIds: sonids,
          mainId: mainid,
          flag: '1',//0 入库 1出库
          requestInfo: requestInfo
        }
        //调用构件
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            this.messageService.info("红冲完成!");
            // console.log(88881)

            // this.commandService.execute("Load1", "QTHCVIEW-p49q-component_qthcview_ljslcrkmx-component")
            this.commandService.execute("Load1", "QTHCVIEW-p49q-component_qthcview_root-component")
            // .subscribe(()=>{
            // console.log(8888)
            this.commandService.execute("rootviewmodelsearch1", "root-component")//调用主表的加载

            // })
            //更新主表
          })
        })
      }
    }


  }
}
