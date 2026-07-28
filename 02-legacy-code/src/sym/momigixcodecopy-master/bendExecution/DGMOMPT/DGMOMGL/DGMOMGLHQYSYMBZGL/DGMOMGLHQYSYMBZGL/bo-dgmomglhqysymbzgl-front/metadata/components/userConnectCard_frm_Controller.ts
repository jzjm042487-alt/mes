import { Injectable } from '@angular/core';
import { BeActionService, FormLoadingService, ListDataService, CommandService, FormMessageService, } from '@farris/command-services';
import { FrameContext } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { map, switchMap } from 'rxjs/operators'

@Injectable()
export class UserConnectCardFrmControllerService {
  constructor(
    private beActionService: BeActionService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private formLoadingService: FormLoadingService,
    private listDataService: ListDataService
  ) { }

  /**
   * 用户关联确认点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //默认选的弹框第一条数据
    // const currentid = this.frameContext.root.bindingData["id"];
    const currentid = this.frameContext.appContext.frameContextManager.getFrameContextById("userConnectCard-u97q-component_userconnectcard_root-component").uiState['id'];
    const employees = this.frameContext.appContext.componentManager.get(['userConnectCard-u97q-component_userconnectcard_data-grid-component', 'dataGrid']).checkeds.map(item => { return item.id })
    ////console.log("currentid==================================" + currentid);
    ////console.log("employeeIds==================================" + employeeIds);
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri = 'saveemployeeinfo';//这里的值填写的是eapi的URI末尾的值
    const body = {
      requestInfo: requestInfo, //注意是小写
      employees: employees,
      mainId: currentid//班组id
    };
    const _this = this
    this.formLoadingService.show();//显示加载数据图标

    // //调用vo上自定义动作
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.formLoadingService.hide();//隐藏显示加载数据图标
      this.frameContext.repository.updateById(currentid).subscribe(() => {
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri2 = 'synteampersondatatojk';
        const body2 = {
          requestInfo: requestInfo
        }
        const action$2 = _this.beActionService.invokeAction(actionUri2, 'PUT', null, null, body2);
        action$2.subscribe(() => {
          _this.messageService.info("关联用户成功!");
          //  _this.commandService.execute("rootviewmodelClose1", "userConnectCard-u97q-component_userconnectcard_root-component")
          // _this.commandService.execute("Load1", "root-component")
          _this.commandService.execute("Filter1", "root-component")
        })
      })
    })

  }
  /**
  * 自定义调用弹窗
  * @remarks 
  * @returns 
  */
  mymethod(): any {
    // //console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['userConnectCard-u97q-component_userconnectcard_data-grid-component', 'dataGrid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择数据!")
    }
    else {
      this.commandService.execute(this.toolBarItemClick())
    }

  }
}
