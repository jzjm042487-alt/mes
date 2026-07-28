import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DgYjyChangeFactorsFromTFrmControllerService {
   constructor(private frameContext: FrameContext, private beActionService: BeActionService,
      private commandService: CommandService,
      private messageService: FormMessageService,
      private appContext: AppContext) { }

   /**
   * beforeEmp
   * @remarks 
   * @returns 
   */
   beforeEmp(): any {
      const uiState = this.frameContext.appContext.frameContextManager.getFrameContextById('root-component').uiState;
      //const uiState = this.frameContext.root.uiState;
      const momAffFactoryid = this.frameContext.bindingData['momFactoryName']['momFactoryName'];
      uiState.setPropertyValue('momAffFactoryid', momAffFactoryid);
   }

   /**
    * 保存点击事件
    * @remarks 
    * @returns 
    */
   toolBarItemClick(): any {
      // console.log("保存", 123)
      const action = this.frameContext.uiState['action'];

      if (action == 'LoadAndAdd1') {
         this.frameContext.bindingData.setValue(['momBy1'], '1', true, true)//新增
      } else if (action == 'LoadAndEdit1') {
         this.frameContext.bindingData.setValue(['momBy1'], '2', true, true)//编辑
      };
      this.commandService.execute("rootviewmodelSaveAndClose1")
   }
}
