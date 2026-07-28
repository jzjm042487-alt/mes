import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { tap } from 'rxjs/operators';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';


@Injectable()
export class DgYjylineManagementFromZFrmControllerService {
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
   * 删除前状态改为3（删除）
   * @remarks 
   * @returns 
   */
  beforeDelete(selectid): any {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'delet';
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const body = {
      ids: selectid,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    return action$.pipe(
      tap((responseInfo: ResponseInfo) => {
        console.log('状态修改成功')
      })
    )


  }
  /**
   * 自定义多行删除
   * @remarks 
   * @returns 
   */
  zdyDeletDate(selectid): any {
    this.messageService.question2("是否确认删除").subscribe(
    value => {
        console.log(value);
        this.beforeDelete(selectid)
    }
);


  }


}
