import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { NavigationService, RouterService } from '@farris/command-services';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService,CommandService} from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class DGMOMGLSYMXTSJSBTZFormFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService:CommandService
  ) {}
   /**
 * 自定义调用弹窗
 * @remarks 
 * @returns 
 */
  mymethod(method) {
    // console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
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
 /**
 * 自定义删除
 * @remarks 
 * @returns 
 */
  mydelete(method) {
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择数据后进行删除!")
    } else {
      this.commandService.execute(method)
    }
  }

  /**
   * 启用停用点击事件
   * @remarks 
   * @returns 
   */
  EnableDeactivateClick(ids,flag): any {
   const bindingData = this.frameContext.bindingData;
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        const actionUri = 'enabledeactivate';
        console.log(ids);
        const body = {
            ids: ids,
            flag: flag,
            requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        if(flag==0){
            return action$.pipe(
            tap((responseInfo: ResponseInfo) => {
                this.messageService.info("启用成功!");
                this.commandService.execute('rootviewmodelrefresh1');
            })
        )
        }
       if(flag==1){
            return action$.pipe(
            tap((responseInfo: ResponseInfo) => {
                this.messageService.info("停用成功!");
                this.commandService.execute('rootviewmodelrefresh1');
            })
        )
        }

    
  }
}
