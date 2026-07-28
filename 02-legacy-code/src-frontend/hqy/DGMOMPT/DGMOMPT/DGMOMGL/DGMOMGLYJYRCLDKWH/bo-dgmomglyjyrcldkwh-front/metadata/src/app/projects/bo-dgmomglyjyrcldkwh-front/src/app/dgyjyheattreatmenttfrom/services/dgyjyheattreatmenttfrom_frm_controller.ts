import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
@Injectable()
export class DgYjyheatTreatmentTFromFrmControllerService {
  constructor(
     private frameContext:FrameContext,
      private commandService: CommandService,
     ) {
   
  }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //保存前赋值然后保存
    const bindingData=  this.frameContext.bindingData;
    let a=this.frameContext.bindingData['momHeatNumber']+this.frameContext.bindingData['momPage']
    bindingData.setValue(['momNumberPage'],a,true,true) 
     this.commandService.execute('rootviewmodelSaveAndClose1');
  }
}
