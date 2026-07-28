import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService, ListDataService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class WTQDFKList104FrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private listDataService: ListDataService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 删除点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //制单可以删除   编辑

    let selarr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"]
    // console.log('selarr', selarr)

    let selarrBillingflag = selarr.some(item => {
      return item.data["billStatus"]['billState'] != 'Billing'
    })
    if (selarr.length == 0) {
      return this.messageService.warning("请选择数据进行删除操作!")
    } else if (selarrBillingflag) {
      return this.messageService.warning("请选择状态为制单的数据进行删除操作!")
    } else {
      let selids = selarr.map(item => {
        return item.id
      })
      //调用系统保存方法
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'havepermission';
      const body = {
        ids: selids,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        // console.log("res", res)
        if (res.returnValue) {
          this.commandService.execute("RemoveRows1")
        } else {
          return this.messageService.warning("您无权限操作!")
        }

      })
    }

  }

  /**
   * 编辑点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //制单可以删除   编辑
    // let getisteamleader = false;//班组长 是的情况可以编辑

    let selarr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"]
    // console.log('selarr', selarr,  )
    let selarrBillingflag = selarr.some(item => {
      return item.data["billStatus"]['billState'] != 'Billing'
    })
    let selarrApprovedflag = selarr.some(item => {
      return item.data["billStatus"]['billState'] == 'Approved'
    })
    if (selarr.length == 0) {
      return this.messageService.warning("请选择1条数据进行编辑操作!")
    } else if (selarrApprovedflag) {

      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为Eapi中稽核动作URI尾部字段
      const actionUri = 'getisteamleader';
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res: any) => {
        // console.log("res.returnValue", res.returnValue)
        if (res.returnValue) {
          this.commandService.execute("rootOpenDialog2")

        } else {
          return this.messageService.warning("非班组长请选择状态为制单的数据进行编辑操作!")
        }
      })

    } else if (selarrBillingflag) {
      return this.messageService.warning("请选择状态为制单的数据进行编辑操作!")

    } else {
      this.commandService.execute("rootOpenDialog2")
    }
  }


  /**
  * 查看点击事件2
  * @remarks 
  * @returns 
  */
  toolBarItemClick3(): any {
    //制单可以删除   编辑

    let selarr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"]
    console.log('selarr', selarr)
    if (selarr.length == 0) {
      return this.messageService.warning("请选择1条数据进行查看操作!")
    } else {
      this.commandService.execute("rootOpenDialog3")
    }
  }



  /**
  *自定义初始化查询
  * @remarks 
  * @returns 
  */
  myinit() {
    console.log(88)
    const uiState = this.frameContext.uiState
    //this.frameContext.appContext.frameContextManager.getFrameContextById("root-component")['uiState'];
    var originalFilter = uiState['originalFilterConditionList'];
    let filter: any;
    var finalFilters = "";
    var sort = "";
    //自己组织过滤条件
    if (originalFilter == "") {
      filter = { "filterField": "BillStatus.BillState", "value": "SubmitApproval", "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 };
    }
    //组织筛选方案过滤条件
    if (originalFilter !== "" && originalFilter !== "[]") {
      var queryString = JSON.parse(originalFilter);
      // queryString.push(filter);
      finalFilters = JSON.stringify(queryString);


    }
    else {
      finalFilters = '[' + JSON.stringify(filter) + ']';

    }


    // return this.listDataService.filter(finalFilters, sort);
    // #将分页参数加上
    let pagesize = this.frameContext.bindingData.pagingInfo.pageSize;
    let pageIndex = this.frameContext.bindingData.pagingInfo.pageIndex;
    // console.log("pagesize",pagesize,"pageIndex",pageIndex)

    return this.listDataService.query(finalFilters, sort, pagesize, pageIndex);
    // return this.listDataService.query(finalFilters, sort, 20, 1);
  }
}
