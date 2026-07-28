import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { tap, switchMap } from 'rxjs/operators';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { of } from 'rxjs/observable/of';
@Injectable()
export class SelectReportUserFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
  ) { }

  /**获取穿梭框选中数据
   * 
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //设置变量赋值
    //选中的数据赋值给当前页面的变量再组件通信传过去
    let frameContext = this.frameContext.appContext.frameContextManager.getFrameContextById("selectReportUser-hgfr-component_selectreportuser_root-component");
    var selections = this.frameContext.componentRefManager.get('multiSelect')[0].selections;
    frameContext.viewModel.uiState['userwindow'] = selections;
    //console.log("穿梭框设置变量赋值",frameContext.viewModel.uiState['userwindow'])
    //关闭窗口
    this.commandService.execute("rootviewmodelClose1","selectReportUser-hgfr-component_selectreportuser_root-component").subscribe()
  }


  /**
   * 保存点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //班组id
    var teamid = this.frameContext.root.appContext.frameContextManager.getFrameContextById("selectReportUser-ud7o-component_selectreportuser_root-component").uiState['teamid2']
    //派工明细选中行id 动态
    var selectid = this.frameContext.root.appContext.frameContextManager.getFrameContextById("HqyReportWindow-cjw8-component_hqyreportwindow_root-component").uiState['selectId']
    var momTeamNameIds = this.frameContext.frameComponent['momTeamName'];//班组人员关联表的数据行id
    var selectidDatas = this.frameContext.bindingData.list['innerList']._tail.array

    // 人员的ids
    var users = selectidDatas.filter(function (item) {
      if (momTeamNameIds.includes((item.id))) { return item.momEmployeeID.momEmployeeID }
    })
    var useridss = users.map(item => { return item.momEmployeeID.momEmployeeID }).join(",")
    var useridsss = this.frameContext.uiState['userids'];
    //设置人员变量值
    this.frameContext.uiState.setPropertyValue('userids', useridss);
    this.frameContext.root.appContext.frameContextManager.getFrameContextById("selectReportUser-ud7o-component_selectreportuser_root-component").uiState.setPropertyValue('userids', useridss)
    //设置报告弹窗的变量 第一个弹窗
    this.frameContext.root.appContext.frameContextManager.getFrameContextById("HqyReportWindow-cjw8-component_hqyreportwindow_root-component").uiState.setPropertyValue('userids', useridss)
    //console.log(60, useridss, useridsss)
    return this.messageService.confirm("是否确认添加用户?").pipe(
      switchMap((value) => {
        if (value) {
          const repository = this.frameContext.repository as BefRepository<any>;
          const requestInfo = repository.restService.buildRequestInfo();
          //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
          const actionUri = 'workreportdetails';//换成eapi变更集
          const body = {
            teamID: teamid,//班组id
            MomDispatchOrderDetailId: selectid,//派工明细行id
            userIds: useridss,//人员ids
            requestInfo: requestInfo
          }
          const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
          return action$.pipe(
            switchMap(() => {
              return this.frameContext.repository.updateById(selectid).pipe(
                tap(() => {
                  this.messageService.info("添加用户成功!");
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
