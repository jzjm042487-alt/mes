import { Injectable } from '@angular/core';
import { of } from 'rxjs';
import { tap, switchMap } from 'rxjs/operators';
import { AppContext, BindingList, FrameContext } from '@farris/devkit';
import { CommandService, AttachmentService, FormLoadingService, FormErrorService } from '@farris/command-services';

@Injectable()
export class PerformanceAllocationWHFrmControllerService {
  constructor(  private appContext: AppContext,
        private frameContext: FrameContext,
        private commandService: CommandService,
        private attachmentService: AttachmentService,
        private loadingService: FormLoadingService,
        private errorService: FormErrorService) { }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  buttonClick(externalDiameter,wallThickness): any {
    // console.log(externalDiameter,wallThickness)
    //赋值规格字段
    this.frameContext.appContext.getContextById("PerformanceAllocationWH-a87r-component_performanceallocationwh_root-component")
    .bindingData.setValue(['specifications'], `φ${externalDiameter}X${wallThickness}`, true, true)//规格
    this.commandService.execute("rootviewmodelSaveAndClose1","PerformanceAllocationWH-a87r-component_performanceallocationwh_root-component")
  }
}
