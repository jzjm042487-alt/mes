import { Injectable } from '@angular/core';
import { FrameContext} from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import {  BeActionService, FormMessageService ,CommandService} from '@farris/command-services';
import { tap,switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';
@Injectable()
export class DgYjyPartCategoryFormZFrmControllerService {
   constructor(
        private frameContext: FrameContext,
        private beActionService: BeActionService,
        private messageService: FormMessageService,
         private commandService: CommandService
    ) { }

  /**
   *自定义删除
   * @remarks 
   * @returns 
   */
  delclick(id, flag): any {
    if(id.length==0){
      return this.messageService.info("请选择一条数据!");
      }
   return this.messageService.confirm("确定删除?").pipe(
      switchMap((value) => {
        if (value) {
           const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'customdelbill';
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const body = {
      ids: id,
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
        return of({});
      }
      )
    )
  }

  /**
   *自定义编辑
   * @remarks 
   * @remarks 
   * @returns 
   */
  ZDYedit(id): any {
     const bindingData= this.frameContext.bindingData;
     console.log(id)
  }

  /**
   * 判断是否选择多条并打开弹框
   * @param id 数据id
   * @param method 需要调用的方法
   * @remarks 
   * @returns 
   */
  selectOpenTk(id,method): any {
    if(id.length!==1){
      return this.messageService.info("请选择一条数据!");
    }else{
      this.commandService.execute(method);
    }
  }
}
