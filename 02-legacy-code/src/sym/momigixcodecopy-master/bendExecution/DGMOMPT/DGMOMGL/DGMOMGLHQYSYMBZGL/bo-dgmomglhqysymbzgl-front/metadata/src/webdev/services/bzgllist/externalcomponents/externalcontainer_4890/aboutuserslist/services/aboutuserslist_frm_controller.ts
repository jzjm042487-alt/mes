import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class AboutUsersListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private formLoadingService: FormLoadingService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }



  /**
   * 设置班组长点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //只能选择一条数据
    console.log("变成全选", document.querySelector("multiSelect"))
    let sonids = this.frameContext.appContext.componentManager.get(['AboutUsersList-0juc-component_aboutuserslist_data-grid-component', 'dataGrid']).checkValues
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'setteamleader';//设置班组长
    const body = {
      ids: sonids,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.frameContext.repository.updateById('').subscribe(() => {
        this.messageService.info("更改班组长成功!");
        this.commandService.execute("Load1")
      })
    })
  }

  /**
   * 设置作业长点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    // setforman
    //只能选择一条数据
    console.log("变成全选", document.querySelector("multiSelect"))
    let sonids = this.frameContext.appContext.componentManager.get(['AboutUsersList-0juc-component_aboutuserslist_data-grid-component', 'dataGrid']).checkValues
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'setforman';//设置作业长
    const body = {
      ids: sonids,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.frameContext.repository.updateById('').subscribe(() => {
        this.messageService.info("更改作业长成功!");
        this.commandService.execute("Load1")
      })
    })
  }

  /**
   * 取消关联点击事件3
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(mainId) {


    // 人员选中数组
    const selectedPersons = this.frameContext.appContext.componentManager.get(['AboutUsersList-0juc-component_aboutuserslist_data-grid-component', 'dataGrid']).checkeds

    // 封装函数
    const buildBody = (mainId: string, selectedPersons: any[]) => {

      // 子表ID,人员ID 格式的字符串数组
      const childIds = selectedPersons.map(item =>
        `${item.id},${item.data.momEmployeeID.momEmployeeID}`
      );

      return {
        mainId,
        childIds: childIds,
        requestInfo: {

        }
      };
    };

    // 调用
    const body1: any = buildBody(
      mainId,
      selectedPersons
    );
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const actionUri1 = 'cancleconnect';
    const actionUri2 = 'synteampersondatatojk';
    // const body1:any = {
    //   mainId: mainId,
    //   childIds: childIds,
    //   requestInfo: {}//requestInfo
    // }

    const body2 = {
      requestInfo: requestInfo
    }
    const _this = this
    console.log("mainId,childIds", body1, mainId)
    const action$ = this.beActionService.invokeAction(actionUri1, 'PUT', null, null, body1);
    action$.subscribe(() => {
      this.formLoadingService.hide();//隐藏显示加载数据图标
      const action$2 = this.beActionService.invokeAction(actionUri2, 'PUT', null, null, body2);
      action$2.subscribe(() => {
        // console.log(666)
        this.formLoadingService.hide();//隐藏显示加载数据图标
        _this.commandService.execute('Load1').subscribe(() => {
          this.messageService.info("取消关联成功!");
          _this.commandService.execute("rootviewmodelClose1", "AboutUsersList-0juc-component_aboutuserslist_data-grid-component")
        })
      })
    })

  }


}
