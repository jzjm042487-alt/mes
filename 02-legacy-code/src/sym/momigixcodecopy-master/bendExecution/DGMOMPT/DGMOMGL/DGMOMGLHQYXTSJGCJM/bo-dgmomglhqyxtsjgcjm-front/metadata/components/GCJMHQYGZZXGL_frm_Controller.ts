import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class GCJMHQYGZZXGLFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private messageService: FormMessageService
  ) { }

  /**
   * isDelete
   * @remarks 
   * @returns 
   */
  // isDelete(id, flag): any {
  //   return this.messageService.confirm("是否确认删除?").pipe(
  //     switchMap((value) => {
  //       if (value) {
  //         const repository = this.frameContext.repository as BefRepository<any>;
  //         const requestInfo = repository.restService.buildRequestInfo();
  //         //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
  //         const actionUri = 'isdelete';
  //         const body = {
  //           id: id,
  //           flag: flag,
  //           requestInfo: requestInfo
  //         }
  //         const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
  //         return action$.pipe(
  //           switchMap(() => {
  //             return this.frameContext.repository.updateById(id).pipe(
  //               tap(() => {
  //                 this.messageService.info("删除成功!");
  //               })
  //             )
  //           })
  //         )
  //       }
  //       return of({});
  //     }
  //     )
  //   )
  // }
}
