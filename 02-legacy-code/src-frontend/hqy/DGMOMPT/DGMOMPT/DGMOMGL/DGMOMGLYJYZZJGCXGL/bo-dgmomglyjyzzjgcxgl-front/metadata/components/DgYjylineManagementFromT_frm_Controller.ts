import { Injectable } from '@angular/core';
import {  BeActionService, FormMessageService,CommandService } from '@farris/command-services';
import { FrameContext} from '@farris/devkit';



@Injectable()
export class DgYjylineManagementFromTFrmControllerService {
  constructor(
     private commandService: CommandService,
     private frameContext: FrameContext
  ) {}

  /**
   * 保存前赋值状态
   * @remarks 
   * @returns 
   */
  beforeSave(): any {
  this['context'].frameContext.bindingData.setValue(['momBy1'],this['context'].frameContext.uiState.momBy1,true,true)
  this['context'].frameContext.bindingData.setValue(['momBy2'],this['context'].frameContext.uiState.momBy1,true,true)
  this['context'].frameContext.bindingData.setValue(['momBy5'],this['context'].frameContext.uiState.momBy1,true,true)

     this.commandService.execute('rootviewmodelSaveAndClose1');
    
  }
}
