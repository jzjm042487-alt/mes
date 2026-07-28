import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';

@Injectable()
export class DGMOMGLSYMPDWHFrmControllerService {
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService

  ) { }


  /**
   * 确定点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(id, wuliao, cangku, kuqu, inventoryMxId): any {
    // console.log(25, id, wuliao, cangku, kuqu)
    //调用自带的保存传递后端当前行信息
    //调用系统保存方法
    //仓库+库区+物料都有值才直接走平台保存
    // if (wuliao && cangku && kuqu) {
    //   this.commandService.execute("Save1", "DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component");
    //   this.commandService.execute("Load1", "root-component")//调用主表刷新 组件通讯调用了的
    // } else {
    // this.commandService.execute("Save1", "DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component").subscribe(() => {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'generateinventorytask';//生成盘点任务
    const body = {
      id: id,
      // materialId: wuliao,
      inventoryMxId: inventoryMxId,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe(() => {
      this.frameContext.repository.updateById('').subscribe(() => {
        this.messageService.info("已生成盘点!");
        this.commandService.execute("Load1", "root-component")//调用主表刷新 组件通讯调用了的
        this.commandService.execute("rootviewmodelClose1", "DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component")//调用当前页面的关闭
      })
    })
    // });
    // }
  }

  /**
   * 物料名称帮助前事件
   * @remarks 
   * @returns 
   */
  momInventoryDetailsIdMomInventoryDetailsIdMomMaterialIdMomMaterialNameLookupPicking(momWareHouseId, MomDesignatedPeopleId): any {
    //区分情况
    let storeid = momWareHouseId;//仓库
    let storeareaid = MomDesignatedPeopleId;//库区
    //  console.log(storeid,storeid.length, storeareaid,storeareaid.length)//仓库//库区
    //如果只选择了仓库就只传仓库
    if (storeid.length > 0 && storeareaid.length < 1) {
      // console.log("只选择了仓库就只传仓库", momWareHouseId)
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momWareHouseId", storeid);
    } else if (storeid.length > 0 && storeareaid.length > 1) {
      //如果又选择了库区那么也要传库区
      // console.log("如果又选择了库区那么也要传库区", storeid, storeareaid)//仓库//库区
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momWareHouseId", storeid);
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momReservoirAreaId", storeareaid);


    }


  }
  /**
   * 库区名称帮助前事件
   * @remarks 
   * @returns 
   */
  momReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking(momWareHouseId): any {
    //获取选择的仓库id传递给VO变量
    console.log("momWareHouseId", momWareHouseId)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momWareHouseId", momWareHouseId);


  }
  /**自定义初始化 */
  myload() {
    //调用自带的初始化命令
    this.commandService.execute("Load1", "DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component")
    let action = this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component").viewModel.uiState['action'];
    console.log(action)
    if (action == 'LoadAndAdd1') {
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("addshow", true);
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("editshow", false);
    } else if (action == 'LoadAndEdit1') {
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("addshow", false);
      this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("editshow", true);
    }
  }
  /**
   * 编辑确定点击事件
   * @remarks 
   * @returns 
   */
  editsave() {
    this.commandService.execute("rootviewmodelClose1", "DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_root-component")//调用当前页面的关闭
    // this.commandService.execute("Load1", "root-component")//调用当前页面的加载

  }
}