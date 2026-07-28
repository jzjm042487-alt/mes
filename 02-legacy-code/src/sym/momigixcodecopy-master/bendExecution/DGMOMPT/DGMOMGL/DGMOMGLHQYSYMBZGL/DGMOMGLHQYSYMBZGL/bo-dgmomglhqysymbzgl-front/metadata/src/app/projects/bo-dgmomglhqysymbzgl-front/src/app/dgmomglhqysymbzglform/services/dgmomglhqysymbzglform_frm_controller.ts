import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class DGMOMGLHQYSYMBZGLFormFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService
  ) { }

  /**
   * isDelete
   * 逻辑删除
   * @remarks 
   * @returns 
   */
  isDelete(mainIds, flag, logo, sonIds): any {
    let selectdata = this.frameContext.appContext.componentManager.get(["left-data-grid-component", "left-data-grid"])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择数据后进行删除!")
    } else {
      return this.messageService.confirm("是否确认删除?").pipe(
        switchMap((value) => {
          if (value) {
            const repository = this.frameContext.repository as BefRepository<any>;
            const requestInfo = repository.restService.buildRequestInfo();
            //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
            const actionUri = 'isdelete';
            const body = {
              mainIds: mainIds,
              flag: flag,
              logo: logo,
              sonIds: sonIds,
              requestInfo: requestInfo
            }
            const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            return action$.pipe(
              switchMap(() => {
                return this.frameContext.repository.updateById(mainIds).pipe(
                  tap(() => {
                    this.messageService.info("删除成功!");
                  })
                )
              })
            )
          }
          return of({});
        }
        )
      )
    }

  }
  /**
    * isDeletenew
    * 逻辑删除
    * @remarks 
    * @returns 
    */
  isDeletenew(mainIds, flag, logo, sonIds, component, dataGrid): any {
    //console.log("==>", component, dataGrid)
    let selectdata = this.frameContext.appContext.componentManager.get([component, dataGrid])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择数据后进行删除!")
    } else {
      return this.messageService.confirm("是否确认删除?").pipe(
        switchMap((value) => {
          if (value) {
            const repository = this.frameContext.repository as BefRepository<any>;
            const requestInfo = repository.restService.buildRequestInfo();
            //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
            const actionUri = 'isdelete';
            const body = {
              mainIds: mainIds,
              flag: flag,
              logo: logo,
              sonIds: sonIds,
              requestInfo: requestInfo
            }
            const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            return action$.pipe(
              switchMap(() => {
                return this.frameContext.repository.updateById(mainIds).pipe(
                  tap(() => {
                    this.messageService.info("删除成功!");
                  })
                )
              })
            )
          }
          return of({});
        }
        )
      )
    }

  }

  /**
    * isDeletenew2
    * 逻辑删除
    * @remarks 
    * @returns 
    */
  isDeletenew2( sonIds, component, dataGrid,mainId): any {
    //console.log("==>", component, dataGrid)
    let selectdata = this.frameContext.appContext.componentManager.get([component, dataGrid])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择数据后进行删除!")
    } else {
      return this.messageService.confirm("是否确认删除?").pipe(
        switchMap((value) => {
          if (value) {
            const repository = this.frameContext.repository as BefRepository<any>;
            const requestInfo = repository.restService.buildRequestInfo();
            //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
            const actionUri = 'deleteusers';
            const body = {
              mainId:mainId,
             childIds:sonIds,
              requestInfo: requestInfo
            }
            const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            // return action$.pipe(
            //   switchMap(() => {
            //     return this.frameContext.repository.updateById(mainIds).pipe(
            //       tap(() => {
            //         this.messageService.info("删除成功!");
            //         this.commandService.execute("LoadSubList1","left-data-grid-component")
            //       })
            //     )
            //   })
            // )
            action$.subscribe(() => {
              this.frameContext.repository.updateById(mainId).subscribe(() => {
              this.messageService.info("删除成功!");
              // this.commandService.execute("LoadSubList1", "left-data-grid-component")
              this.commandService.execute("rightdatagridcomponentviewmodelbatchDelete1", "left-data-grid-component")
              })
            })
          }
          return of({});
        }
        )
      )
    }

  }
 

  /**
 * 自定义调用弹窗
 * @remarks 
 * @returns 
 */
  mymethod(method, component, dataGrid): any {
    // //console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get([component, dataGrid])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择一条数据进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("只能选择一条数据进行操作!")
    } else {
      this.commandService.execute(method)
    }

  }

}
