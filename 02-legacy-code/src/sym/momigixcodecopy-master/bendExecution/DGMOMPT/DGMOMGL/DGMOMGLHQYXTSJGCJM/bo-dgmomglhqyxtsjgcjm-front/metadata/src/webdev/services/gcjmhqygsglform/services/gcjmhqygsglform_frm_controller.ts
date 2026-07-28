import { Injectable } from '@angular/core';
import { FrameContext, CommandContext, BindingData, } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, CommandService, FormMessageService, NavigationService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class GCJMHQYGSGLFormFrmControllerService extends UIState {
  constructor(private frameContext: FrameContext, private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService) {
    super();
  }

  /**
   * 关联页面
   * @remarks 
   * @returns 
   */
  connectPages(): any {
    const tabId = "abf2e600-4c11-c716-5d44-0a9387749971";
    const funcId = "abf2e600-4c11-c716-5d44-0a9387749971";
    const params = "";
    // 不设置上下文会导致切换到主页面或关闭子页面时主界面不刷新
    this.navigationService.context = { frameContext: this.frameContext };
    //获取行信息判断他在哪个功能组并打开对应功能组
    this.navigationService.openMenu(tabId, funcId, params);

  }

  /**
   * 逻辑删除
   * @remarks 
   * @returns 
   */
  delete(id, flag): any {
    //  console.log(82)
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
            //将行ids给vo变量赋值
            //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
            const actionUri = 'verifydelete';
            const body = {
              // id: id,
              // flag: flag,
              ids : id,
              requestInfo: requestInfo
            }
            const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            return action$.pipe(
              switchMap(() => {
                return this.frameContext.repository.updateById(id).pipe(
                  tap(() => {
                    // this.commandService.execute('RemoveRows1')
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
   * 自定义修改查看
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
