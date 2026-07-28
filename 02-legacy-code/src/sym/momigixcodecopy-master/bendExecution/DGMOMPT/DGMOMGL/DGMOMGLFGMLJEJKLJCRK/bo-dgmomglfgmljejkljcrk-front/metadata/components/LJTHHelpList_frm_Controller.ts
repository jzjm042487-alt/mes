import { Injectable } from '@angular/core';
import { ListDataService, FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { format } from 'date-fns';
import { of } from 'rxjs';
import { filter } from '@progress/kendo-data-query/dist/npm/transducers';
@Injectable()
export class LJTHHelpListFrmControllerService {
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
    let momPartNumber = this.frameContext.uiState['originalFilterConditionList'];
    // console.log("赋值前momPartNumber", momPartNumber)
    this.frameContext.bindingData.setValue(['momPartNumber'], momPartNumber, true, true);
    this.commandService.execute("rootviewmodelinit21")
  }
  /**
  *init2
  * @remarks 
  * @returns 
  */
  init2() {
    //
    let tuikuflag = this.frameContext.appContext.frameContextManager.getFrameContextById("LJTHHelpList-j2ym-component_ljthhelplist_root-component");
    let rukuflag = this.frameContext.appContext.frameContextManager.getFrameContextById("LJTHHelpList-laer-component_ljthhelplist_root-component");
    if (rukuflag && rukuflag.uiState['type'] == "ruku") {
      // console.log("ruku",rukuflag)
      this.commandService.execute("rootviewmodelrukusearch1", "LJTHHelpList-laer-component_ljthhelplist_root-component")
    }
    if (tuikuflag && tuikuflag.uiState['type'] == "tuiku") {
      // console.log("tuiku",tuikuflag)
      this.commandService.execute("rootviewmodeltuikusearch1", "LJTHHelpList-j2ym-component_ljthhelplist_root-component")

    }


  }
  /**
    * 入库搜索点击事件
    * @remarks 
    * @returns 
    */
  rukusearch() {
    let momPartNumberLJRKWH = this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_root-component").bindingData['momProductionPlan']['momProductionPlan_momPartsDrawingNumber'];
    const uiStateruku = this.frameContext.appContext.frameContextManager.getFrameContextById("LJTHHelpList-laer-component_ljthhelplist_root-component")['uiState'];
    var originalFilterruku = uiStateruku['originalFilterConditionList'];
    let filter: any;
    var finalFilters = "";
    var sort = "";
    //根据上一个页面的部件图号自己组织过滤条件
    if (momPartNumberLJRKWH !== "") {
      filter = { "filterField": "MomPartNumber", "value": momPartNumberLJRKWH, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 };
    }
    //组织筛选方案过滤条件
    if (originalFilterruku !== "" && originalFilterruku !== "[]") {
      if (originalFilterruku.length < 20) {
        let queryString = [];
        queryString.push(filter);
        finalFilters = JSON.stringify(queryString);
      } else {
        let queryString = JSON.parse(originalFilterruku);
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

    return this.listDataService.query(finalFilters, sort, pagesize, pageIndex);
    // return this.listDataService.query(finalFilters, sort, 20, 1);
  }
  /**
  * 退库搜索点击事件
  * @remarks 
  * @returns 
  */
  tuikusearch() {
    let momPartNumberLJTKWH = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData['momProductionPlan']['momProductionPlan_momPartsDrawingNumber'];
    const uiStatetuiku = this.frameContext.appContext.frameContextManager.getFrameContextById("LJTHHelpList-j2ym-component_ljthhelplist_root-component")['uiState'];
    var originalFiltertuiku = uiStatetuiku['originalFilterConditionList'];
    let filter: any;
    var finalFilters = "";
    var sort = "";
    //根据上一个页面的部件图号自己组织过滤条件
    if (momPartNumberLJTKWH !== "") {
      filter = { "filterField": "MomPartNumber", "value": momPartNumberLJTKWH, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 };
    }
    //组织筛选方案过滤条件
    if (originalFiltertuiku !== "" && originalFiltertuiku !== "[]") {
      if (originalFiltertuiku.length < 20) {
        let queryString = [];
        queryString.push(filter);
        finalFilters = JSON.stringify(queryString);
      } else {
        let queryString = JSON.parse(originalFiltertuiku);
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

    return this.listDataService.query(finalFilters, sort, pagesize, pageIndex);
  }

  /**
   * 确定点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //获取组件变量当前传递的是哪个组件;
    if (this.frameContext.uiState['type'] == "ruku") {
      //设置变量赋值
      //选中的数据赋值给当前页面的变量再组件通信传过去
      let frameContext = this.frameContext.appContext.frameContextManager.getFrameContextById("LJTHHelpList-laer-component_ljthhelplist_root-component");
      var selections = this.frameContext.appContext.componentManager.get(['LJTHHelpList-laer-component_ljthhelplist_data-grid-component', 'dataGrid']).checkedRows
      //selections;
      frameContext.viewModel.uiState['selectdatas'] = selections;
      // console.log("穿梭框设置变量赋值",frameContext.viewModel.uiState['selectdatas'])
      //关闭窗口
      this.commandService.execute("rootviewmodelClose1", "LJTHHelpList-laer-component_ljthhelplist_root-component").subscribe()
    } else {
      // console.log("tuiku")

      //设置变量赋值
      //选中的数据赋值给当前页面的变量再组件通信传过去
      let frameContext = this.frameContext.appContext.frameContextManager.getFrameContextById("LJTHHelpList-j2ym-component_ljthhelplist_root-component");
      var selections = this.frameContext.appContext.componentManager.get(['LJTHHelpList-j2ym-component_ljthhelplist_data-grid-component', 'dataGrid']).checkedRows
      //selections;
      frameContext.viewModel.uiState['selectdatas'] = selections;
      // console.log("穿梭框设置变量赋值",frameContext.viewModel.uiState['selectdatas'])
      //关闭窗口
      this.commandService.execute("rootviewmodelClose1", "LJTHHelpList-j2ym-component_ljthhelplist_root-component").subscribe()

    }


  }



  /**
   * 按钮点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    console.log(666666)
  }

  /**
   * 零件名称帮助前事件
   * @remarks 
   * @returns 
   */
  partDrawingNamePreEventCmd(): any {
    //drawing
    //把工号带出的drawing
    // console.log("6666")
    const orgId = this.frameContext.viewModel.uiState['drawing'];
    // console.log("orgId",orgId)

    const data = { drawing: orgId ? orgId : "" };
    return of({ showDialog: true, data: data });
  }
}
