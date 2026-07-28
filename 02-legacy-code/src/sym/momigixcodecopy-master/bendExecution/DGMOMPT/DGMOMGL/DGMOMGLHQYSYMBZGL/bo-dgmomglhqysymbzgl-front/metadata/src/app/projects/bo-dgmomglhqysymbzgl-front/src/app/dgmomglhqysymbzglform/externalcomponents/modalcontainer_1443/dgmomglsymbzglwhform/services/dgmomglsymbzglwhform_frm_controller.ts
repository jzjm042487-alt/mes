import { Injectable } from '@angular/core';
import { of, Observable } from 'rxjs';
import { Repository, FrameContext } from '@farris/devkit';

@Injectable()
export class DGMOMGLSYMBZGLWHFormFrmControllerService {
  constructor(
    private frameContext: FrameContext
  ) {}

  /**
   * momAffFactoryBeforeHelp
   * @remarks 
   * @returns 
   */
  momAffFactoryBeforeHelp(): any {
     const uiState =  this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMBZGLWHForm-cop7-component_dgmomglsymbzglwhform_root-component").uiState
     const momAffFactory = this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMBZGLWHForm-cop7-component_dgmomglsymbzglwhform_root-component").bindingData.getValue(['momAssociatedFactory','momAssociatedFactory']);
     //console.log("momAffFactory==============================================="+momAffFactory)
     uiState.setPropertyValue('momAffFactory',momAffFactory);
     return of(true)
  }

  /**
   * 所属工厂清除事件
   * @remarks 
   * @returns 
   */
  momAffFactoryClear(): any {
    //清除了本字段,工作中心也要更改
    //console.log("清除了本字段,工作中心也要更改")
    this.frameContext.bindingData['momAffWorkCenter']=""
  }

  /**
   * 产线名称帮助前事件
   * @remarks 
   * @returns 
   */
  momProductionLineMomProductionLineMomLineNameLookupPicking(id): any {
    //获取工作中心帮助的id
    //console.log(id)
    //赋值给vo变量
 this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momWorkCenterId", id);
  }

}
