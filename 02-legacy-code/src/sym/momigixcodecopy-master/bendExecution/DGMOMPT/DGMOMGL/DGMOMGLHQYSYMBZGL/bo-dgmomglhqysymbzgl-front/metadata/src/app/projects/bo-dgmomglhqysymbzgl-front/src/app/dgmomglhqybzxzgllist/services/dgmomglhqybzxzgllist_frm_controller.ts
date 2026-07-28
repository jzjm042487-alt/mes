import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { of } from 'rxjs';
import { tap, switchMap } from 'rxjs/operators';
@Injectable()
export class DGMOMGLHQYBZXZGLListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * userHelp帮助后事件
   * @remarks 
   * @returns 
   */
  userInfoLookupPicked(mainId): any {
    //选择的人员id
    // console.log("id已经映射给变量了", this.frameContext.viewModel.uiState['userinfo'])
    let objarr = this.frameContext.viewModel.uiState['userinfo']['key'].split(",")
    // console.log("objarr", objarr)
    //调用后端构件
    if (objarr.length > 0) {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'savexzemployee';
      const body = {
        mainId: mainId,
        employeeIds: objarr,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        //  console.log("this1",this)

        this.frameContext.repository.updateById(mainId).subscribe(() => {
          //  console.log("this",this)
          this.commandService.execute("rootviewmodelFilter1", "root-component")
        })

      })
    }
  }



  /**
   * helpId帮助前事件2
   * @remarks 
   * @returns 
   */
  userinfoLookupPicking2(): any {
    //把当前行的班组id选过去
    const orgId = this.frameContext.bindingData.getValue(['momTeamGroupId', 'momTeamGroupId']);
    const data = { org: orgId ? orgId : "" };
    return of({ showDialog: true, data: data });
  }


  /**
   * 关联用户点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //选择一条数据
    let arr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections;
    // console.log(arr)
    if (arr.length < 1) {
      this.messageService.error("请选择需要关联的数据!")
    } else if (arr.length > 1) {
      this.messageService.error("请选择一条数据!")
    } else {
      this.commandService.execute("rootviewmodelopenHiddenHelp1").subscribe(() => {
        this.commandService.execute("rootviewmodelSave1")
      })
    }
  }


  /**
   * 表格行点击事件
   * @remarks 
   * @returns 
   */
  dataGridRowClick(mainId): any {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'checkstatus';
    const body = {
      mainId: mainId,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe((res) => {

      // console.log("this",this,"_this") //false 不能编辑

      this.frameContext.bindingData.setValue(['editflag'], !res.returnValue, true, true);

    })

  }

  /**
   * 是否为默认小组值变化事件
   * @remarks 
   * @returns 
   */
  momIsDefaultTeamValueChanged(val): any {
    // console.log("--行--", val)
  }

  /**
   * 新增点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //先调用新增事件

    this.commandService.execute("Add1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'getdefaultteam';
      const body = {
        requestInfo: requestInfo
      }

      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        // console.log("thisresresresresres1", res.returnValue, this)
      
        this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.setValue(['momTeamGroupId', 'momTeamGroupId'], res.returnValue[0].id, true, true)
        this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.setValue(['momTeamGroupId', 'momTeamGroupId_ID'], res.returnValue[0].id, true, true)
        this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData.setValue(['momTeamGroupId', 'momTeamGroupId_MomTeamName'], res.returnValue[0].momTeamName, true, true)
        // console.log("this.frameContext", this.frameContext)

      })
    })

    //获取当前登录人所在的默认班组
    //设置当前行的默认班组
  }

  /**
   * 默认小组点击事件3
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(mainId, teamId): any {
    // console.log(mainId, teamId)
    //选择一条数据
    let arr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections;
    //是否本身就是关联的情况
    let momIsDefaultTeamflag = arr.some(item => { return item.data.momIsDefaultTeam == "1" })
    if (arr.length < 1) {
      this.messageService.error("请选择需要关联的数据!")
    } else if (arr.length > 1) {
      this.messageService.error("请选择一条数据!")
    } else if (momIsDefaultTeamflag) {
      this.messageService.error("所选数据包含本身为默认小组!")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'setdefaultteam';
      const body = {
        mainId: mainId,
        teamId: teamId,
        requestInfo: requestInfo
      }

      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        this.messageService.info("已设置为小组!")
        this.commandService.execute("rootviewmodelSave1").subscribe(() => {
          this.commandService.execute("Load1")
        })


      })
    }
  }

  /**
    * 保存
    * @remarks 
    * @returns 
    */
  mysave() {
     this.commandService.execute("Save1").subscribe(() => {
      let mainIds = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).data.map(val => { return val.id })
    //调用后端构件
    const repository2 = this.frameContext.repository as BefRepository<any>;
    const requestInfo2 = repository2.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri2 = 'savebzxzinfo';
    const body2 = {
      mainIds: mainIds,
      teamId:  this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").bindingData['momTeamGroupId']['momTeamGroupId'],
      requestInfo: requestInfo2
    }
    const action2$ = this.beActionService.invokeAction(actionUri2, 'PUT', null, null, body2);
    action2$.subscribe(() => {
      this.frameContext.repository.updateById("").subscribe(() => {
        // this.messageService.info("报工成功!");
        // this.commandService.execute("rootviewmodelrefresh1")
      })
    })
       });
  }
  /**
   * 取消默认点击事件4
   * @remarks 
   * @returns 
   */
  toolBarItemClick4(): any {
    //选择一条数据
    let arr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections;
    let mainIds = arr.map(item => {
      return item.id
    })
    //是否本身就是否的情况
    let momIsDefaultTeamflag = arr.some(item => { return item.data.momIsDefaultTeam == "0" })
    // console.log(momIsDefaultTeamflag)
    if (arr.length < 1) {
      this.messageService.error("请选择需要取消的数据!")
    } else if (momIsDefaultTeamflag) {
      this.messageService.error("所选数据包含本身非默认小组!")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'canceldefault';
      const body = {
        mainIds: mainIds,
        requestInfo: requestInfo
      }

      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        this.messageService.info("已取消默认小组!")
        this.commandService.execute("rootviewmodelSave1").subscribe(() => {
          this.commandService.execute("Load1")
        })
      })
    }
  }
}
