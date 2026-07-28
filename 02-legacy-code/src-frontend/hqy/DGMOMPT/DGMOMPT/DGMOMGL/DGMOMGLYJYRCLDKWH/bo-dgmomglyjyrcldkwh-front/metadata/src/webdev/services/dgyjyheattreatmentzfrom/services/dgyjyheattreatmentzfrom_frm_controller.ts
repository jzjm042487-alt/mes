import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { tap } from 'rxjs/operators';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';

@Injectable()
export class DgYjyheatTreatmentZFromFrmControllerService {
  constructor(
    private commandService: CommandService,
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private messageService: FormMessageService
  ) { }

  /**
   * 判断是否选择多条并打开弹框
   * @param id 数据id
   * @param method 需要调用的方法
   * @remarks 
   * @returns 
   */
  selectOpenTk(id, method): any {
    if (id.length !== 1) {
      return this.messageService.info("请选择一条数据!");
    } else {
      this.commandService.execute(method);
    }
  }
  /**
   * 停用 * 
   * @remarks 
   * @returns 
   */
  stopdata(): any {
    let rowData = this['context'].eventParam.rowData;//获取整行数据
    console.log('停用',rowData)


    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'enableandstop';
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const body = {
      id: rowData.id,
      datastate:'1',
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    return action$.pipe(
      tap((responseInfo: ResponseInfo) => {
         this.commandService.execute("datagridcomponentviewmodelLoad1");

      })
    )


  }
  /**
   * 启用
   * @remarks 
   * @returns 
   */
  opendata(): any {
    let rowData = this['context'].eventParam.rowData;//获取整行数据
    console.log('启用',rowData)
     const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'enableandstop';
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const body = {
      id: rowData.id,
      datastate:'0',
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    return action$.pipe(
      tap((responseInfo: ResponseInfo) => {
                this.commandService.execute("datagridcomponentviewmodelLoad1");
      })
    )
  }
}
