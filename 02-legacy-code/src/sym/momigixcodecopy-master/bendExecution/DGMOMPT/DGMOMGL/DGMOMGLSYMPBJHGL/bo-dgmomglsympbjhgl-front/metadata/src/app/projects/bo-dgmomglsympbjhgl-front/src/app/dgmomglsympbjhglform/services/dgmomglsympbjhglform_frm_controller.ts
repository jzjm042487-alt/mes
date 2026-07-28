import { Injectable } from '@angular/core';
import { FrameContext} from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import {  BeActionService, FormMessageService } from '@farris/command-services';
import { tap } from 'rxjs/operators';
@Injectable()
export class DGMOMGLSYMPBJHGLFormFrmControllerService {
  constructor(
    private frameContext: FrameContext,
        private beActionService: BeActionService,
        private messageService: FormMessageService
  ) {}

  /**
   * 方法1
   * @remarks 
   * @returns 
   */
  method1(): any {
    
  }

  /**
   * isDelete
   * @remarks 
   * @returns 
   */
  isDelete(id,flag): any {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'isdelete';
    const body = {
      id: id,
      flag: flag,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    return action$.pipe(
      tap((responseInfo: ResponseInfo) => {
        this.messageService.info("删除成功!");
      })
    )
  }
}
