import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class GCJMSYMQYGLFormFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService
  ) { }

  /**
   * delete逻辑删除
   * @remarks 
   * @returns 
   */
  delete(id, flag): any {
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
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
              id: id,
              flag: flag,
              requestInfo: requestInfo
            }
            const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            return action$.pipe(
              switchMap(() => {
                return this.frameContext.repository.updateById(id).pipe(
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
  * 自定义方法
  * @remarks 
  * @returns 
  */
  mymethod(method): any {
    // console.log(82)
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择一条数据进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("只能选择一条数据进行操作!")
    } else{
      this.commandService.execute(method)
    }

  }
}
