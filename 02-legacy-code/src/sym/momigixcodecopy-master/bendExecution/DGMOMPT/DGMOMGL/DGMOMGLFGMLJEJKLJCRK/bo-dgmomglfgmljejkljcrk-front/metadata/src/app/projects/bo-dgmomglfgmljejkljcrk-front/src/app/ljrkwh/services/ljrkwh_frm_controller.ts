import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { Observable, EMPTY } from 'rxjs';
import { tap, switchMap, map } from 'rxjs/operators';
import { of } from 'rxjs';
// 引用路径 由主实体元数据名称 + proxy 组成 , 引入的类名称由 实体元数据名称首字母大写 + Proxy 组成
// 如实体元数据 定义为 abc , 则引入proxy 为：
// import { AbcProxy } from '../models/abcproxy';
// import { DGMOMLJCRKSYMProxy } from '../models/dgmomljcrksymproxy';
@Injectable()
export class LJRKWHFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    // private proxy: DGMOMLJCRKSYMProxy,
    private appContext: AppContext) { }
  /**
    新增单据类型默认值
    * @remarks 
    * @returns 
    */
  initadd() {
    //先调用默认的新增
    //给这个字段赋默认值
    this.frameContext.bindingData.setValue(['momDocumentType'], 0, true, true);//正常入库
  }
  /**
     复制
     * @remarks 
     * @returns 
     */
  copy() {
    //获取主表页面选中的数据
    const id = this.frameContext.viewModel.uiState['id'];//主表id
    const copyid = this.frameContext.bindingData['id'];//页面生成的id
    //console.log("主表id和页面生成的id", id, copyid)
    //调用后端复制的eapi接口
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'copydata';
    const body = {
      id: id,
      copyid: copyid,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe((res) => {
    })

  }

  /**计算库存总数 */
  sumtotal() {
    const bindingData = this.frameContext.bindingData;

    let sonsum = this['context'].frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["data"].reduce((sum, obj) => Number(sum) + Number(obj.momNumber), 0);
    //调用保存修改主表的单据状态为草稿:1
    this.frameContext.bindingData.setValue(['momTotalNumber'], sonsum.toFixed(2), true, true);
    const momTotalNumber = bindingData.list.currentItem['momTotalNumber'];
    //console.log("子表库存总数", sonsum, "主表库存数量", momTotalNumber);

  }
  /**
  * 判断是否重复
  * @remarks 
  * @returns 
  */
  hasDuplicateEntries(data: any[]): boolean {
    const seen = new Set();

    for (const item of data) {
      // 提取嵌套字段并处理可能的null/undefined
      const partListId = item.momPartList.momPartList;
      const goodsAlloc = item.momGoodsAllocation.momGoodsAllocation;
      const reservoirArea = item.momReservoirArea.momReservoirArea;

      // 构建唯一性校验键（包含所有指定字段）
      const uniqueKey = [
        item.parentID,
        partListId,
        item.momCurrentInventory,
        goodsAlloc,
        reservoirArea,
        item.momBoxNo
      ].join('|');

      // 检测重复
      if (seen.has(uniqueKey)) {
        return true; // 发现重复
      }
      seen.add(uniqueKey);
    }
    return false; // 无重复
  }

  /**
   * 存草稿点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    // //console.log("6666")
    const sonarr = this.frameContext.appContext.componentManager.get(['LJRKWH-z71z-component_ljrkwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).data;
    //console.log("sonarr",sonarr)
    /* 使用示例 */
    const resultflag = this.hasDuplicateEntries(sonarr);
    if (resultflag) {
      return this.messageService.error("存在重复数据请检查!")
    } else {
      //校验parentID momPartList.momPartList  momCurrentInventory momGoodsAllocation.momGoodsAllocation momReservoirArea.momReservoirArea momBoxNo

      //调用计算库存总数
      this.sumtotal();
      //获取当前卡片对应的值
      const bindingData = this.frameContext.bindingData;
      // 获取当前FrameComponent的UI层绑定的BindingList的当前行对象（一个BindingObject对象）
      const mominfoCode = bindingData.list.currentItem['momDocumentState'];
      // //console.log("修改前的数据状态", mominfoCode);
      //调用保存修改主表的单据状态为草稿:1
      this.frameContext.bindingData.setValue(['momDocumentState'], 1, true, true);//存草稿
      const mominfoCode1 = bindingData.list.currentItem['momDocumentState'];
      // //console.log("修改后的数据状态", mominfoCode1);
      this.commandService.execute("rootviewmodelSaveAndClose1", "LJRKWH-z71z-component_ljrkwh_root-component")//当前页面的保存关闭
      // this.commandService.execute("Load1", "root-component")//调用主表的加载
      this.commandService.execute("Filter1", "root-component")//调用主表的加载
    }

  }

  /**自定义保存关闭
  * @remarks 
   * @returns 
   */
  mysave(mainid) {
    //console.log(mainid)
       let sonarr = this.frameContext.appContext.componentManager.get(['LJRKWH-z71z-component_ljrkwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).data

    /* 使用示例 */
    const resultflag = this.hasDuplicateEntries(sonarr);
    if (resultflag) {
      return this.messageService.error("存在重复数据请检查!")
    } else {
    //调用计算库存总数
    this.sumtotal();
    //调用保存修改主表的单据状态为已完成:0
    this.frameContext.bindingData.setValue(['momDocumentState'], 0, true, true);//已完成
    // this.commandService.execute("rootviewmodelSaveAndClose1", "LJRKWH-z71z-component_ljrkwh_root-component")//当前页面的保存关闭
    // this.commandService.execute("Load1", "root-component")//调用主表的加载
    // //唯一性做校验 
    // let flag=
    // if(flag){
    //   return  this.messageService.error("请勿添加重复数据！")
    // }
    //调用后端构件 updatereportdata
    //调用系统保存方法
    this.commandService.execute("rootviewmodelSaveAndClose1", "LJRKWH-z71z-component_ljrkwh_root-component").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'updatereportdata';//更新报表数据
      const body = {
        mainid: mainid,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.commandService.execute("Load1", "root-component")//调用主表的加载
        //   this.frameContext.repository.updateById('').subscribe(() => {
        //     this.commandService.execute("Load1", "root-component")//调用主表的加载
        //   }
        //   )
      })
    });
    }
  }

  /**
   * 入库货位面板显示前事件
   * @remarks 
   * @returns 
   */
  momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(val, reservoirareaid): any {
    //console.log(val, reservoirareaid)
    //把主表的仓库id给后端,货位库区用一个变量
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreid", val);//仓库id
    // this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("reservoirareaid", reservoirareaid);//库区
  }

  /**
   * 入库库区面板显示前事件
   * @remarks 
   * @returns 
   */
  momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow(val): any {
    //把主表的仓库id给后端,货位库区用一个变量
    //console.log(val)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreid", val);
  }

  /**
   * 零件名称面板显示前事件
   * @remarks 
   * @returns 
   */
  momPartListMomPartListCompNameBeforeShow(val, momstoreid, componentdrawing): any {
    //console.log(val, momstoreid, componentdrawing)//主表工号id//仓库id//部件图号
    if (val == null || val == '') {
      return //this.messageService.info("请先在主表选择工号进行关联查询!")
    } else if (momstoreid == null || momstoreid == '') {
      return
    } else {
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momjobnumberplanid", val);//生产计划id
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreid", momstoreid);//仓库id
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("drawing", componentdrawing);//部件图号
    }

  }

  /**
   * jkdHelp帮助前事件
   * @remarks 
   * @returns 
   */
  lookupEditLookupPicking(componentdrawing): any {
    //console.log("componentdrawing", componentdrawing)
    if (componentdrawing) {
      //this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_root-component").uiState.setPropertyValue("drawing", componentdrawing);//部件图号
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("drawing", componentdrawing);//部件图号
    }
  }
  /**初始化默认仓库
 * 
*/
  myload1() {
    // return this.commandService.execute("Load1").pipe(
    //   // switchMap((res: any) => {
    //   //   // 注意：这里我们假设 this.proxy.GetDefaultCkInfo() 返回一个 Observable  
    //   //   return this.proxy.GetDefaultCkInfo().pipe(
    //   //     map((response: any) => {
    //   //       // 在这里执行您的操作，但不需要返回任何内容  
    //   //       //console.log("mm438", response);
    //   //       this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-compomomWarehouseIdnent").bindingData.setValue(['momWarehouseId', 'momWarehouseId'], response[0].id, true, true);
    //   //       this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_ID'], response[0].id, true, true);
    //   //       this.frameContext.appContext.frameContextManager.getFrameContextById("basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_MomWarehouseName'], response[0].momWarehouseName, true, true);
    //   //       // 通常，我们不需要在这里返回任何内容，除非我们需要传递结果到链的下一个操作符  
    //   //       // 但是，为了保持类型安全并避免潜在的问题，我们可以返回 of(response) 或 EMPTY  
    //   //       return of(response); // 如果后续的操作符需要这个结果，否则可以返回 EMPTY  
    //   //     })
    //   //   );
    //   // })

    // );
    this.commandService.execute("Load1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'getdefaultckinfo';
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        // //console.log(res)
        this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId'], res.returnValue[0].id, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_ID'], res.returnValue[0].id, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_MomWarehouseName'], res.returnValue[0].momWarehouseName, true, true);
      })
    });
  }

  /**
      * 明细批量新增数据
      * @remarks 
      * @returns 
      */
  tableAdd() {
    //弹窗通过组件通讯赋值数组给了本页面的变量
    var tableInfo = this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_root-component").uiState['addlisttableinfo'];
    var mainid = this.frameContext.bindingData["id"];//主表根id 卡片
    // var mainid = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData['id'];//主表根id 卡片
    // //console.log("tableInfo", tableInfo)
    let selids = tableInfo.map(item => {
      return item.id
    });
    //如果selids选中的id只要有一个在子表里就不可以添加
    let nowarr = this.frameContext.appContext.componentManager.get(['LJRKWH-z71z-component_ljrkwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).data;
    let flag = nowarr.some((val, i) => {
      return val.momPartList.momPartList == selids[i]
    })
    // //console.log("flag",flag)
    var defaultValues = [];
    const repository = this.frameContext.repository as BefRepository<any>;
    //遍历赋值子表
    tableInfo.forEach(item => {
      //console.log(269, item)
      // let userName = item.momUserName;
      var list = {
        "momPartList": {
          "momPartList": item.data.id,
          "momPartList_CompName": item.data.partDrawingName,//momPartList_MomPartList_CompName
          "momPartList_CompCode": item.data.partDrawingCode,
          "momPartList_Drawing": item.data.partDrawingNumber,
          "momPartList_Mrl": item.data.momMaterial,
          "momPartList_PlmGuige": item.data.partSpecifications,
          "momPartList_RouteLine": item.data.processRouteLine,
          "momPartList_SsbjGuid": item.data.momBJGUID,
          "momPartList_SingleWeight": item.data.momWeight
        },
        "momNumber": item.data.partNumber,
        "momBJGUID": item.data.momBJGUID,//所属部件GUID
        "momMaterialCode": item.data.partDrawingCode//存零件编码
      }
      defaultValues.push(list);
    })
    if (flag) {
      this.messageService.error("不可添加相同零件数据!")
    } else {
      return repository.batchAppendByPath("/" + mainid + "/dgmomljcrkmxsyms", defaultValues);//dgmomljcrkmxsym+s

    }
  }

  /**
   * 按钮点击事件
   * @remarks 
   * @returns 
   */
  tabToolbarItemClick(): any {
    //console.log(222)
  }

  /**
   * 批量选择货位点击事件2
   * @remarks 
   * @returns 
   */
  tabToolbarItemClick2(val, reservoirareaid): any {
    //console.log(6666, val)
    //  this.commandService.execute("dgmomljcrkmxsymcomponentviewmodelmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow1").subscribe(()=>{
    //    this.commandService.execute("rootviewmodelopenBatchEditDialog1")subscribe
    //  })
    //先执行仓库
    this.momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(val, reservoirareaid);
    //再批量编辑
    this.commandService.execute("rootviewmodelopenBatchEditDialog1", "LJRKWH-z71z-component_ljrkwh_dgmomljcrkmxsym-component")//,

  }

  /**
   * 厂商帮助前事件
   * @remarks 
   * @returns 
   */
  momManufacturersLookupPicking(ckId): any {
    // //console.log("orgId",orgId)

    const data = { ckId: ckId ? ckId : "" };
    return of({ showDialog: true, data: data });
  }
}