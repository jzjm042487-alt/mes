import { Injectable } from '@angular/core';
import { ListDataService, FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class QTRKLISTFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private listDataService: ListDataService,
    private appContext: AppContext) { }
  /**
* 自定义筛选事件
* @remarks 
* @returns 
*/
  search() {

    const uiState = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component")['uiState'];
    var originalFilter = uiState['originalFilterConditionList'];
    let filter: any;
    var finalFilters = "";
    var sort = "";
    filter = { "filterField": "MomDocumentType", "value": "7", "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 };
    //组织筛选方案过滤条件
    if (originalFilter !== "" && originalFilter !== "[]") {
      if (originalFilter.length < 20) {
        let queryString = [];
        queryString.push(filter);
        finalFilters = JSON.stringify(queryString);
      } else {
        let queryString = JSON.parse(originalFilter);
        queryString.push(filter);
        finalFilters = JSON.stringify(queryString);
      }

    }
    else {
      finalFilters = '[' + JSON.stringify(filter) + ']';
    }
    // return this.listDataService.filter(finalFilters, sort);
    // #将分页参数加上
    let pagesize = this.frameContext.bindingData.pagingInfo.pageSize;
    let pageIndex = this.frameContext.bindingData.pagingInfo.pageIndex;
    // console.log("pagesize",pagesize,"pageIndex",pageIndex)
    // // 调用函数并打印结果  
    // let filteredData = this.filterData(JSON.parse(finalFilters));
    return this.listDataService.query(finalFilters, sort, pagesize, pageIndex);
    // return this.listDataService.query(finalFilters, sort, 20, 1);
  }

  /**
* 复制点击事件
* @remarks 
* @returns 
*/
  toolBarItemClick(): any {
    console.log("复制")
    //1.校验当前是否选中数据，假如未选中数据，则进行错误提示“当前未进行数据选中，请选中一条数据后进行编辑”

    // 2.校验当前是否选中多个单据编号数据，假如选中多个单据编号数据则进行错误提示“当前选中多条数据，请选择一条数据后进行修改”

    // 执行后：新增并复制单据所有数据，除去单据编号，时间需要更新//到弹窗页面调用构件eapi
    const repository = this.frameContext.repository as BefRepository<any>;
    const selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])
    if (selectdata.selections.length == 0) {
      this.messageService.warning("当前未进行数据选中，请选中一条数据后进行复制!")
    } else if (selectdata.selections.length > 1) {
      this.messageService.warning("当前选中多条数据，请选择一条数据后进行复制!")
    } else {
      this.commandService.execute("rootviewmodelopenDialog2", "root-component")

    }
  
  }

   /**
   * 删除点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //只删除草稿
    // 
    const selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']);
    console.log(666666,selectdata)
    let flag = selectdata.selections.some(val => { return val.data.momDocumentStatus != 0 })
    if (selectdata.selections.length == 0) {
      this.messageService.warning("请选择要删除的数据!")
    } else if (flag) {
      this.messageService.warning("只能删除单据类型为存草稿的数据!")
    } else {
        let data=selectdata.selections.map(val=>{
        return val.data.id
      });
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      const actionUri = 'deletedata';
      const body = {
        mainIds: data,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById("").subscribe(() => {

          this.commandService.execute("rootviewmodelsearch1", "root-component")//调用主表得刷新
        })
      })

    }

  }

}
