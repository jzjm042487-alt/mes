import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class LJCKWHFrmControllerService {
  constructor(

    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
    新增单据类型默认值
    * @remarks 
    * @returns 
    */
  initadd() {
    //先调用默认的新增

    //给这个字段赋默认值
    this.frameContext.bindingData.setValue(['momDocumentType'], 2, true, true);//正常出库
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
        this.frameContext.appContext.frameContextManager.getFrameContextById("LJCKWH-0uzv-component_ljckwh_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId'], res.returnValue[0].id, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("LJCKWH-0uzv-component_ljckwh_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_ID'], res.returnValue[0].id, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("LJCKWH-0uzv-component_ljckwh_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_MomWarehouseName'], res.returnValue[0].momWarehouseName, true, true);
      })
    });
  }

  /**
        复制
        * @remarks 
        * @returns 
        */
  copyck() {
    //获取主表页面选中的数据
    const id = this.frameContext.viewModel.uiState['id'];//主表id
    const copyid = this.frameContext.bindingData['id'];//页面生成的id
    // //console.log("主表id和页面生成的id", id, copyid)
    //调用后端复制的eapi接口
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'copydatack';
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

    let sonsum = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["data"].reduce((sum, obj) => Number(sum) + Number(obj.momNumber), 0);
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
  /**自定义保存关闭
 * @remarks 
  * @returns 
  */
  mysave(mainId) {
          const sonarr = this.frameContext.appContext.componentManager.get(['LJCKWH-0uzv-component_ljckwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).data;
    //console.log("sonarr",sonarr)
    /* 使用示例 */
    const resultflag = this.hasDuplicateEntries(sonarr);
    if (resultflag) {
      return this.messageService.error("存在重复数据请检查!")
    } else {
    //调用计算库存总数
    this.sumtotal();
    //调用保存修改主表的单据状态为已完成:0
    this.frameContext.bindingData.setValue(['momDocumentState'], 0, true, true);//存草稿
    //console.log(999)
    //封装数组['行id,零件id','行id,零件id'];
    let sendarr = [];
    //子表选中的数组
    let selectarr = this.frameContext.appContext.componentManager.get(['LJCKWH-0uzv-component_ljckwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym'])["data"];
    //遍历数组生成新数组
    sendarr = selectarr.map(item => item.id + ',' + item.momCopyId);
    //console.log("传递后端的数组", sendarr);
    //调用构件
    if (sendarr.length < 1) {
      return this.messageService.error("子表数据不能为空!")
    } else if (sendarr.length > 0) {
      //调用系统保存方法
      this.commandService.execute("Save1").subscribe(() => {
        const repository = this.frameContext.repository as BefRepository<any>;
        const requestInfo = repository.restService.buildRequestInfo();
        //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
        const actionUri = 'updateinventory';
        const body = {
          mainId:mainId,
          ids: sendarr,
          requestInfo: requestInfo
        }
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        action$.subscribe(() => {
          this.frameContext.repository.updateById('').subscribe(() => {
            this.commandService.execute("rootviewmodelClose1", "LJCKWH-0uzv-component_ljckwh_root-component")//当前页面的关闭
            this.commandService.execute("Load1", "root-component")//调用主表的加载
          })
        })
      });

    }}

  }
  /**
   * 存草稿点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //console.log(666)
      const sonarr = this.frameContext.appContext.componentManager.get(['LJCKWH-0uzv-component_ljckwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).data;
    //console.log("sonarr",sonarr)
    /* 使用示例 */
    const resultflag = this.hasDuplicateEntries(sonarr);
    if (resultflag) {
      return this.messageService.error("存在重复数据请检查!")
    } else {
    //调用保存修改主表的单据状态为草稿:1
    this.frameContext.bindingData.setValue(['momDocumentState'], 1, true, true);//存草稿
    this.commandService.execute("Save1", "LJCKWH-0uzv-component_ljckwh_root-component").subscribe(() => {
      this.commandService.execute("rootviewmodelClose1", "LJCKWH-0uzv-component_ljckwh_root-component")//当前页面的关闭
      this.commandService.execute("Load1", "root-component")//调用主表的加载
    })
    }
  }

  /**
   * 零件名称面板显示前事件
   * @remarks 
   * @returns 
   */
  momPartListMomPartListCompNameBeforeShow(val, momstoreidck): any {
    // //console.log(val, momstoreidck)//主表生产计划id//仓库id
    if (val == null || val == '') {
      return //this.messageService.info("请先在主表选择工号进行关联查询!")
    } else if (momstoreidck == null || momstoreidck == '') {
      return
    } else if (val && momstoreidck) {
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momjobnumberplanidck", val);
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreidck", momstoreidck);//仓库id
    }
  }

  /**
   * 出库货位面板显示前事件
   * @remarks 
   * @returns 
   */
  momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(val, reservoirareaidck): any {
    // //console.log(val, reservoirareaidck)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreidck", val);//仓库id
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("reservoirareaidck", reservoirareaidck);//库区
  }

  /**
   * 出库库区面板显示前事件
   * @remarks 
   * @returns 
   */
  momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow(val): any {
    // //console.log(val)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreidck", val);
  }

  /**
   * 出库仓库清除值变化事件
   * @remarks 
   * @returns 
   */
  momWarehouseIdMomWarehouseIdMomWarehouseNameClear(): any {
    // //console.log("清除了数据")
    //工号赋值成空
    this.frameContext.bindingData.setValue(['momProductionPlan', 'momProductionPlan_momJobNumber'], "", true, true);
    const repository = this.frameContext.repository as BefRepository<any>;
 
//批量删除子级
//* @param fPath 路径
//* @param ids 子集id集合

    // 清空子表
    let id = this.frameContext.bindingData['id'];
    let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("LJCKWH-0uzv-component_ljckwh_basic-form-component").bindingData['dgmomljcrkmxsyms']);
    let childIds = childData.map(item => {
      return item['id']
    });
    // //console.log("55555",childData,childIds)

    //如果子表有数据再删除
    if (childIds.length > 0) {
      repository.batchRemoveByPath('/' + id + '/dgmomljcrkmxsyms', childIds.toString()).subscribe()
    }
  }

  /**
   * 工号面板显示前事件
   * @remarks 
   * @returns 
   */
  momProductionPlanMomProductionPlanmomJobNumberBeforeShow(momstoreidck): any {
    //console.log(momstoreidck);
    // const repository = this.frameContext.repository as BefRepository<any>;
    // // 清空子表
    // let id = this.frameContext.bindingData['id'];
    // let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("LJCKWH-0uzv-component_ljckwh_basic-form-component").bindingData['dgmomljcrkmxsyms']);
    // let childIds = childData.map(item => {
    //   return item['id']
    // });
    // //console.log("55555",childData,childIds)

    // //如果子表有数据再删除
    // if (childIds.length > 0) {
    //   repository.batchRemoveByPath('/' + id + '/dgmomljcrkmxsyms', childIds.toString()).subscribe()
    // }

    //设置仓库id变量
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreidck", momstoreidck);

  }

  /**
   * 出库库区绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged(): any {
    //清空货位momGoodsAllocation_MomGoodsAllocation
     this.frameContext.bindingData.setValue(['dgmomljcrkmxsyms','momGoodsAllocation', 'momGoodsAllocation_MomGoodsAllocation'], "", true, true);
  }

  /**
   * 按钮点击事件
   * @remarks 
   * @returns 
   */
  tabToolbarItemClick(): any {
    //console.log(6666666)
  }


  /**
   * 零件名称绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momPartListMomPartListCompNameFieldValueChanged(): any {
    console.log("666",)
  }
}