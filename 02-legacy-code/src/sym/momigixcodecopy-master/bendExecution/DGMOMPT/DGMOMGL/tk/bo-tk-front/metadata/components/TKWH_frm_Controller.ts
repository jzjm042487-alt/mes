import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class TKWHFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(topicType): any {
    //校验题型
    // console.log("题型", topicType)
    //除多选以外的答案是否正确只能有一个是正确的
    //

    let tablearr = this.frameContext.appContext.componentManager.get(['TKWH-oq2v-component_tkwh_dgmomglsymtkmxb-component', 'dataGrid_dgmomglsymtkmxb']).data;
    let isradioanserflag = tablearr.filter(item => item.correctAnswer == '1');
    if (isradioanserflag.length > 1 && topicType != 1) {
      return this.messageService.error("题库明细表除多选以外的【正确答案】只能有一个是正确的,请检查!")
    } else {
      this.commandService.execute("rootSaveAndClose1", "TKWH-oq2v-component_tkwh_root-component")
    }

  }
}
