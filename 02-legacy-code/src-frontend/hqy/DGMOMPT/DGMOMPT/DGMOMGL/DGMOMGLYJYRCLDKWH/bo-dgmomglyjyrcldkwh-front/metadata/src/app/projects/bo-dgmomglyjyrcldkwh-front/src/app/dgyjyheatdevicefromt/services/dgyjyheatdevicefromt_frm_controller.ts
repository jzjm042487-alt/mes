import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BindingData } from '@farris/devkit';

@Injectable()
export class DgYjyheatDeviceFromTFrmControllerService {
  constructor(
         private frameContext:FrameContext,
      private bindingData: BindingData,
  ) {}

  /**
   * 工作中心绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged(): any {
     this.bindingData.setValue(['momInstallationSitePlace', 'momInstallationSitePlace'], "", true, true);
     this.bindingData.setValue(['momInstallationSitePlace', 'momInstallationSitePlace_ID'], "", true, true);
     this.bindingData.setValue(['momInstallationSitePlace', 'momInstallationSitePlace_MomTeamName'], "", true, true);
  }
}
