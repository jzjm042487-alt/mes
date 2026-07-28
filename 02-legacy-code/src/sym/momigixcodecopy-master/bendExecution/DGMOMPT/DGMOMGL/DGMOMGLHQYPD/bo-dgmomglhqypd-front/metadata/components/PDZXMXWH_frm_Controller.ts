import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, ListDataService,CommandService, FormLoadingService, FormNotifyService } from '@farris/command-services';
import { Repository, FrameContext, BindingData,Change } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';
import { filter } from '@progress/kendo-data-query/dist/npm/transducers';

@Injectable()
export class PDZXMXWHFrmControllerService {
  constructor(private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private listDataService: ListDataService,
    private beActionService: BeActionService) { }
  /**自定义加载列表数据
* 
*/
  initload() {
    // console.log(9999999)
    // 独立加载为false//
    let uistate = this.frameContext.appContext.frameContextManager.getFrameContextById("PDZXMXWH-xae4-component_pdzxmxwh_root-component").uiState;
    let pandianstate = uistate['pandianstate'];//主表传过来的
    uistate['mainpandianstate'] = pandianstate == 2 ? false : true;
    //this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("mainpandianstate", pandianstate);
    // this.frameContext.viewModel.uiState['mainpandianstate'] = pandianstate;
    // console.log("pandianstate,", pandianstate)
    //调用当前页面刷新
    this.commandService.execute("rootInit21", "PDZXMXWH-xae4-component_pdzxmxwh_root-component").subscribe(() => {
      //所有的盘点数量的值都是库存数量
      let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("PDZXMXWH-xae4-component_pdzxmxwh_data-grid-component").bindingData.list)
      for (let i = 0; i < childData.length; i++) {
        //针对盘点数量本身没有值才赋值
        if (childData[i]['momInventoryNumber'] == 0) {
          //console.log('所有的盘点数量的值都是库存数量')
          childData[i]['momInventoryNumber'] = childData[i]['momInventoryTime'] ? childData[i]['momInventoryNumber'] : (childData[i]['momInventoryNumber'] > 0 ? childData[i]['momInventoryNumber'] : null);
          // childData[i]['momInventoryNumber'] = childData[i]['momInventoryTime']?childData[i]['momInventoryNumber']:childData[i]['momInventoryNumber'] > 0 ? childData[i]['momInventoryNumber'] : null;//盘点数量==库存数量  默认为null
          childData[i]['profitLossFigures'] = childData[i]['momInventoryNumber'] - childData[i]['momInventoryDetailsId']['momInventoryDetailsId_MomPhysicallnventory'];//盈亏数量=盘点数量-库存数量
        }
        // console.log("childData",childData)


      }
    })


  }
  /**
  * 自定义保存事件
  * @remarks 
  * @returns 
  */
  toolBarItemClick(mainId): any {
    //console.log("主表id========" + mainId)


    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    // const actionUri = 'updatestate';//更新主表状态
    const actionUri1 = 'savepddata';//保存
    const body = {
      mainId: mainId,
      requestInfo: requestInfo
    }
    let childDatas = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("PDZXMXWH-xae4-component_pdzxmxwh_data-grid-component").bindingData.list)
    console.log("childDatas", childDatas)
    const datas = childDatas.map(item => {
      // console.log(6666, item)
      return {
        childId: item['id'],//子表Id
        kcmxId: item['momInventoryDetailsId']['momInventoryDetailsId'],//库存明细Id
        momInventoryNumber: (item['momInventoryNumber'] != null) ? item['momInventoryNumber'].toFixed(2) : null,
        momInventoryTime: item['momInventoryTime']?item['momInventoryTime']:'',//盘点时间
        profitLossFigures: item['profitLossFigures'] ? item['profitLossFigures'].toFixed(2) : null,//盈亏数
        momPhysicalInventory: item['momInventoryDetailsId']['momInventoryDetailsId_MomPhysicallnventory'] ? item['momInventoryDetailsId']['momInventoryDetailsId_MomPhysicallnventory'].toFixed(2) : null, //实物库存//momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_3mvk
        momEmployeeId: item['momEmployeeId']['momEmployeeId'],//操作人
      }
    })

    const body2 = {
      mainId: mainId,
      datas: datas,
      requestInfo: requestInfo
    }
    console.log('body2', body2)
    const action$1 = this.beActionService.invokeAction(actionUri1, 'PUT', null, null, body2);
    action$1.subscribe(() => {
      this.frameContext.repository.updateById('').subscribe(() => {
        this.messageService.info("保存成功!");
        // const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        this.commandService.execute("Load1", "root-component")//调用主表刷新 组件通讯调用了的

      })
    })
  }
  /**
  *init2
  * @remarks 
  * @returns 
  */
  init2() {
    console.log("自定义查询",666888)
    let parentID = this.frameContext.appContext.frameContextManager.getFrameContextById("PDZXMXWH-xae4-component_pdzxmxwh_root-component").uiState['mainId']
    const uiState = this.frameContext.appContext.frameContextManager.getFrameContextById("PDZXMXWH-xae4-component_pdzxmxwh_root-component")['uiState'];
    var originalFilter = uiState['originalFilterConditionList'];
    let filter: any;
    var finalFilters = "";
    var sort = "";
    //根据上一个页面的部件图号自己组织过滤条件
    if (parentID !== "") {
      filter = { "filterField": "ParentID", "value": parentID, "lbracket": "", "rbracket": "", "expresstype": 0, "compare": 0, "relation": 0 };
    }
    //组织筛选方案过滤条件
    if (originalFilter !== "" && originalFilter !== "[]") {
      var queryString = JSON.parse(originalFilter);
      queryString.push(filter);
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

  /**
   * 盘点数量绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momInventoryNumberFieldValueChanged(): any {
    //更新当前行的盘点时间
 this.frameContext.appContext.frameContextManager.getFrameContextById("PDZXMXWH-xae4-component_pdzxmxwh_root-component").bindingData.setValue(['momInventoryTime'], this.formatISO8601ToYYYYMMDDHHMMSS(new Date()), true, true);
  }
   /**
   * 盘点时间格式化
   * @remarks 
   * @returns 
   */
  formatISO8601ToYYYYMMDDHHMMSS(isoString) {
      // 尝试创建一个 Date 对象
    const date = new Date(isoString);
 
    // 检查日期是否有效
    if (isNaN(date.getTime())) {
        // 如果日期无效，返回空字符串
        return "";
    }
 
    // 辅助函数，用于将数字转换为两位数字符串
    function padToTwoDigits(num) {
        const str = String(num);
        return str.length === 2 ? str : '0' + str;
    }
 
    // 提取年、月、日、小时、分钟和秒（使用本地时间）
    const year = date.getFullYear();
    const month = padToTwoDigits(date.getMonth() + 1); // 月份从0开始，需要+1
    const day = padToTwoDigits(date.getDate());
    const hours = padToTwoDigits(date.getHours());
    const minutes = padToTwoDigits(date.getMinutes());
    const seconds = padToTwoDigits(date.getSeconds());
 
    // 拼接成目标格式
    return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
}
}