
import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DGMOMGLHQYWTQDFKListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
  * 同步点击事件
  * @remarks 
  * @returns 
  */
  toolBarItemClick(): any {
    const datagrid = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']);
    const datagridcheckedRows = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    let statusflag=datagridcheckedRows.every(item=>{
      return item.data.synStatus==0
    })
    const datagridcheckedRowsids = datagridcheckedRows.map(item => {
      return item.id
    })
    console.log(datagrid)
    if (datagridcheckedRows.length < 1) {
      return this.messageService.error("请选择数据!")
    }else if(!statusflag){
      return this.messageService.error("请同步：同步状态为未同步的数据!")

    } else if (datagridcheckedRows.length > 0) {
      //只能同步：未同步
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'batchsyn';
        const body = {
          ids: datagridcheckedRowsids,
          requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            this.messageService.info("同步成功!");
            this.commandService.execute("LoadList1")
          })
        })
    }


  }





  /**
   * 撤回点击事件3
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(): any {
    //只能撤回 已经同步
    const datagrid = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']);
    const datagridcheckedRows = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    let statusflag=datagridcheckedRows.every(item=>{
      return item.data.synStatus==1
    })
    const datagridcheckedRowsids = datagridcheckedRows.map(item => {
      return item.data.momProblemNumber
    })
    console.log(datagrid)
    if (datagridcheckedRows.length < 1) {
      return this.messageService.error("请选择数据!")
    }else if(!statusflag){
      return this.messageService.error("请撤回：同步状态为已同步的数据!")

    } else if (datagridcheckedRows.length > 0) {
      //只能同步：未同步
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'batchrevoke';
        const body = {
          "MomProblemNumbers": datagridcheckedRowsids,
          requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            this.messageService.info("撤回成功!");
            this.commandService.execute("LoadList1")
          })
        })
    }

  }
}
