import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DGMOMGLSYMHJGLWHFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
     * LoadAndAdd1之后默认仓库
     * @remarks 
     * @returns 
     */
  loadAndAdd1afterck(): any {
    //调用接口获取默认的仓库信息
    //调用默认的新增加载事件
    let this_ = this
    this.commandService.execute("LoadAndAdd1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为Eapi中稽核动作URI尾部字段
      const actionUri = 'getdefaultckinfo';
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        // console.log("res", res, "this_", this_)
        if (res.returnValue.length > 0) {
           this_.frameContext.bindingData.setValue(['momWarehouseId', 'momWarehouseId'], res.returnValue[0].id, true, true)
           this_.frameContext.bindingData.setValue(['momWarehouseId', 'momWarehouseId_MomWarehouseName'], res.returnValue[0].momWarehouseName, true, true)
        }
        
      })
    });


  }
  /**
   * 库区名称帮助前事件
   * @remarks 
   * @returns 
   */
  momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking(id): any {
    // console.log(id)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momWarehouseId", id);

  }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    // console.log(123)
    this.commandService.execute("rootviewmodelSaveAndClose1");

    // //调用本页面的保存关闭,调用刷新命令
    // // this['context'].frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']);
    // this['context'].frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMHJGLWH-ubyz-component_dgmomglsymhjglwh_root-component").execute("rootviewmodelSaveAndClose1")
    // // this.commandService.execute("rootviewmodelSaveAndClose1","DGMOMGLSYMHJGLWH-ubyz-component-DGMOMGLSYMHJGLWH-root-component")
    // //调用主表刷新命令
    // this['context'].frameContext.appContext.frameContextManager.getFrameContextById("root-component").execute("Load1")
    // // this.commandService.execute("Load1","root-component")

  }
}
