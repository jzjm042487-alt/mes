import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { NavigationService, RouterService } from '@farris/command-services';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class DGMOMQUALITYDATAXCFZFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService
  ) { }

  /**
     * 启用停用点击事件
     * @remarks 
     * @returns 
     */
  EnableDeactivateClick(ids, flag): any {
      let rowData = this['context'].eventParam.rowData;//获取整行数据
    const bindingData = this.frameContext.bindingData;
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'enabledeactivate';
    console.log(ids,rowData.id);
    const body = {
      ids: [rowData.id],
      flag: flag,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    if (flag == 0) {
      return action$.pipe(
        tap((responseInfo: ResponseInfo) => {
          this.commandService.execute('datagridcomponentviewmodelrefresh1');
        })
      )
    }
    if (flag == 1) {
      return action$.pipe(
        tap((responseInfo: ResponseInfo) => {
          this.commandService.execute('datagridcomponentviewmodelrefresh1');
        })
      )
    }
  }

 /**
   * 判断是否选择多条并打开弹框
   * @param id 数据id
   * @remarks 
   * @returns 
   */
 selectOpenTk(id): any {
 if(id.length!==1){
 return this.messageService.info("请选择一条数据!");
 }else{
 this.commandService.execute('rootviewmodelopenDialog2');
 }
}
}
