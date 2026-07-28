import { Injectable } from '@angular/core';
import { ListDataService, FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class QTCKLISTFrmControllerService {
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
    var finalFilters: any = "";
    var sort = "";
    var filter: any = '';
    var filter2: any = '';

    filter = { "FilterField": "MomDocumentType", "Value": "8", "Lbracket": "", "Rbracket": "", "Expresstype": 0, "Compare": 0, "Relation": 0 }
    filter2 = { "FilterField": "MomDocumentType", "Value": "9", "Lbracket": "", "Rbracket": "", "Expresstype": 0, "Compare": 0, "Relation": 0 }
    //组织筛选方案过滤条件
    if (originalFilter !== "" && originalFilter !== "[]") {
      if (originalFilter.length < 20) {
        let queryString = [];
        queryString.push(filter, filter2);
        finalFilters = JSON.stringify(queryString);
        // console.log('finalFilters1', finalFilters)

      } else {
        let queryString = JSON.parse(originalFilter);
        queryString.push(filter, filter2);
        finalFilters = JSON.stringify(queryString);
        // console.log('finalFilters2', finalFilters)

      }
    }
    else {
      finalFilters = '[' + JSON.stringify(filter) + ',' + JSON.stringify(filter2) + ']';
      // console.log('finalFilters3', finalFilters)

    }
    // return this.listDataService.filter(finalFilters, sort);
    // #将分页参数加上
    let pagesize = this.frameContext.bindingData.pagingInfo.pageSize;
    let pageIndex = this.frameContext.bindingData.pagingInfo.pageIndex;
    let flag = this.hasDuplicateMomDocumentTypes(JSON.parse(finalFilters));
    let cfarr = JSON.stringify(this.filterArray(JSON.parse(finalFilters)))//重复
    let bcfarr = JSON.stringify(this.filterAndDeduplicate(JSON.parse(finalFilters)))//不重复
      console.log('是否重复flag', flag)
    if (flag) {
      console.log('重复', cfarr)
    } else {
      console.log('不重复', bcfarr)

    }
    // return this.listDataService.query(finalFilters, sort, pagesize, pageIndex);
    return this.listDataService.query(flag ? cfarr : bcfarr, sort, pagesize, pageIndex);
  }



  /**
* 判断重复
* @remarks 
* @returns 
*/
  hasDuplicateMomDocumentTypes(arr) {
    const seenValues = new Set();

    for (const item of arr) {
      if (item.FilterField === "MomDocumentType") {
        if (seenValues.has(item.Value)) {
          // 如果Value已经存在于集合中，则返回true  
          return true;
        }
        // 如果Value不存在于集合中，则添加到集合中  
        seenValues.add(item.Value);
      }
    }

    // 如果没有发现重复，则返回false  
    return false;
  }

  /**
* 重复
* @remarks 
* @returns 
*/
  filterArray(arr) {
    // //        // 用于存储已经处理过的MomDocumentType的Values及其出现的标记（这里不需要记录次数）  
    // const momDocumentTypeSeen = {};  
    // // 用于存储结果的数组  
    // const result = [];  

    // arr.forEach(item => {  
    //     if (item.FilterField !== 'MomDocumentType') {  
    //         // 如果FilterField不是MomDocumentType，直接添加到结果中  
    //         result.push(item);  
    //     } else {  
    //         // 如果FilterField是MomDocumentType  
    //         if (momDocumentTypeSeen[item.Value]) {  
    //             // 如果这个Value已经出现过，则添加到结果中  
    //             result.push(item);  
    //         } else {  
    //             // 如果这个Value是第一次出现，则先不添加到结果中，但标记为已见  
    //             momDocumentTypeSeen[item.Value] = true;  
    //         }  
    //     }  
    // });  


    // // 返回结果  
    // return result;  
    // 用于存储已经处理过的MomDocumentType的Values及其出现的次数  
    const momDocumentTypeCounts = {};
    // 用于存储结果的数组  
    const result = [];

    arr.forEach(item => {
      if (item.FilterField !== 'MomDocumentType') {
        // 如果FilterField不是MomDocumentType，直接添加到结果中  
        result.push(item);
      } else {
        // 如果FilterField是MomDocumentType  
        if (momDocumentTypeCounts[item.Value] || momDocumentTypeCounts[item.Value] == 1) {
          // 如果这个Value已经出现过，则添加到结果中  
          result.push(item);
          // 更新出现次数（这一步在这个逻辑下其实不是必要的，因为我们只关心是否出现过）  
          momDocumentTypeCounts[item.Value]++;
          // console.log(88,momDocumentTypeCounts,momDocumentTypeCounts[item.Value])
        } else {
          // 如果这个Value是第一次出现，则先不添加到结果中  
          // 但我们仍然需要记录它，以便后续检查是否有重复的Value出现  
          momDocumentTypeCounts[item.Value] = 1;
          // console.log(1111,momDocumentTypeCounts,momDocumentTypeCounts[item.Value])

        }
      }
    });
    // 返回结果  
    return result;
  }
  /**
* 不重复
* @remarks 
* @returns 
*/
  filterAndDeduplicate(arr) {
    // 用于跟踪已经遇到的MomDocumentType的Value值  
    const seenMomDocumentTypes = new Set();

    // 用于存储结果的数组  
    const result = [];

    arr.forEach(item => {
      // 检查FilterField是否为MomDocumentType且Value是否已存在  
      if (item.FilterField === "MomDocumentType") {
        if (!seenMomDocumentTypes.has(item.Value)) {
          // 如果未见过这个Value，则添加到结果数组和seen集合中  
          result.push(item);
          seenMomDocumentTypes.add(item.Value);
        }
        // 如果已经见过，则跳过这个对象  
      } else {
        // 如果FilterField不是MomDocumentType，则直接添加到结果数组中  
        result.push(item);
      }
    });

    return result;
  }
  /**判断筛选函数
   * 
   */
  filterAndKeepPreferred(arr) {
    // let momDocumentTypeWithNonEightValue = null; // 存储value不是8的MomDocumentType对象  
    // let momDocumentTypeWithEightValue = null; // 存储value是8的MomDocumentType对象（如果需要保留）  
    // let nonMomDocumentTypeObjects = []; // 存储filterField不是MomDocumentType的对象  

    // // 遍历数组  
    // arr.forEach(obj => {
    //   if (obj['FilterField'] == 'MomDocumentType') {
    //     // console.log(1)
    //     if (obj['Value'] != '8') {
    //       // console.log(2)

    //       // 如果Value不是8，则更新momDocumentTypeWithNonEightValue  
    //       momDocumentTypeWithNonEightValue = obj;
    //       // 同时清除momDocumentTypeWithEightValue，找到了一个更优的（Value不是8的）  
    //       momDocumentTypeWithEightValue = null;
    //     } else if (!momDocumentTypeWithEightValue) {
    //       // 如果value是8，并且还没有存储过value为8的MomDocumentType对象，则存储它  
    //       momDocumentTypeWithEightValue = obj;
    //     }
    //     //！！！！不更新momDocumentTypeWithEightValue如果它已经存在，因为想保留第一条Value为8的
    //   } else {
    //     // 对于其他FilterField，直接添加到nonMomDocumentTypeObjects数组中  
    //     nonMomDocumentTypeObjects.push(obj);
    //   }
    // });

    // // 创建一个新数组来保存结果  
    // let result = [];

    // // 将MomDocumentType对象（如果有的话）添加到结果中  
    // // 优先添加value不是8的MomDocumentType对象，如果没有，则添加value是8的  
    // if (momDocumentTypeWithNonEightValue) {
    //   result.push(momDocumentTypeWithNonEightValue);
    // } else if (momDocumentTypeWithEightValue) {
    //   result.push(momDocumentTypeWithEightValue);
    // }

    // // 将其他非MomDocumentType对象添加到结果末尾  
    // result.push(...nonMomDocumentTypeObjects);

    // return result;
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
    console.log(666666, selectdata)
    let flag = selectdata.selections.some(val => { return val.data.momDocumentStatus != 0 })
    if (selectdata.selections.length == 0) {
      this.messageService.warning("请选择要删除的数据!")
    } else if (flag) {
      this.messageService.warning("只能删除单据类型为存草稿的数据!")
    } else {
      let data = selectdata.selections.map(val => {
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

          this.commandService.execute("Filter1", "root-component")//调用主表得刷新
        })
      })

    }

  }
}
