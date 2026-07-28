import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService, ListDataService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
// import { filter } from '@progress/kendo-data-query/dist/npm/transducers';
@Injectable()
export class DedicatedQuantityListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private listDataService: ListDataService,
    private appContext: AppContext) { }
  /**
  *init
  * @remarks 
  * @returns 
  */
  init() {
    // this.commandService.execute("Filter1")
    let gh = this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component").viewModel.uiState["gh"];
    let bjth = this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component").viewModel.uiState["bjth"];
    let ckId = this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component").viewModel.uiState["ckid"];
    let wlId = this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component").viewModel.uiState["wlid"];
    const uiState = this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component")['uiState'];
    // var originalFilter = uiState['originalFilterConditionList']; //页面有筛选条件时
    var originalFilter = "[]"; //页面没有筛选条件时
    // console.log("初始化", gh,bjth,ckId, wlId, uiState, originalFilter)

    let filter:any,filter2:any,filter3:any, filter4:any;
    var finalFilters = "";//json格式
    var sort = "";
    //根据上一个页面的部件图号自己组织过滤条件
    if (ckId !== "" && wlId != "") {
      filter = { "filterField": "CkId", "value": ckId, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 },
        filter2 = { "filterField": "WlId", "value": wlId, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 },
        filter3 = { "filterField": "Gh", "value": gh, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 },
        filter4 = { "filterField": "Bjth", "value": bjth, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 }
    }
    //组织筛选方案过滤条件
    if (originalFilter !== "" && originalFilter !== "[]") {
      var queryString = JSON.parse(originalFilter);
      queryString.push(filter, filter2,filter3,filter4);
      finalFilters = JSON.stringify(queryString);
      // console.log("111",finalFilters)

    }
    else {
      finalFilters = '[' + JSON.stringify(filter) + ',' + JSON.stringify(filter2)+',' + JSON.stringify(filter3) + ',' + JSON.stringify(filter4)  +']';
      // console.log("222",finalFilters)

    }
    // return this.listDataService.filter(finalFilters, sort);
    // #将分页参数加上
    let pagesize = this.frameContext.bindingData.pagingInfo.pageSize;
    let pageIndex = this.frameContext.bindingData.pagingInfo.pageIndex;
    // console.log("pagesize",pagesize,"pageIndex",pageIndex)

    return this.listDataService.query(finalFilters, sort, pagesize, pageIndex);
  }
  /**
    * 验证是否多选
    * @remarks 
    * @returns 
    */
  method1(): any {
    //获取主表的选中状态


    const datagrids = this.frameContext.appContext.componentManager.get(['DedicatedQuantityList-wl7b-component_dedicatedquantitylist_data-grid-component', 'dataGrid']);
    // console.log("所有选中的数据", datagrids["checkeds"])
    if (datagrids["checkeds"].length < 1) {
      return this.messageService.error("请选择数据!")
    } else if (datagrids["checkeds"].length > 1) {
      return this.messageService.error("一次只能操作一条数据")
    } else {
      //赋值页面的变量
      this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component")['uiState']['seldata']=datagrids["checkeds"];
    // console.log("选中的数据",this.frameContext.appContext.frameContextManager.getFrameContextById("DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component")['uiState']['seldata'])

      //调用对应的方法
      this.commandService.execute("rootviewmodelClose1")//,"DedicatedQuantityList-wl7b-component_dedicatedquantitylist_root-component"
    }
  }

}
