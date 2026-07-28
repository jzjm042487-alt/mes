import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class ZZPConfiglistFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
 * 启用
 * @remarks 
 * @returns 
 */
  start(mainIds): any {
    let idsarr = [];
    idsarr.push(mainIds)
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'modifyenablestatus';
    const body = {
      mainIds: idsarr,
      flag: "0",
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.commandService.execute("Load1", "root-component")
    })

  }
  /**
  * 停用
  * @remarks 
  * @returns 
  */
  stop(mainIds): any {
    let idsarr = [];
    idsarr.push(mainIds)
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'modifyenablestatus';
    const body = {
      mainIds: idsarr,
      flag: "1",
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.commandService.execute("Load1", "root-component")
    })
  }
}
