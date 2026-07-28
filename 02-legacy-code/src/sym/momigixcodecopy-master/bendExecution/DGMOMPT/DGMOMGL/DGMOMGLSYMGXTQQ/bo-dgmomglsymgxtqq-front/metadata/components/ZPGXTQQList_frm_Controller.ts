import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';

@Injectable()
export class ZPGXTQQListFrmControllerService {
  constructor(
    private commandService: CommandService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private frameContext: FrameContext
  ) { }
  /**
   * 自定义编辑
   * @remarks 
   * @returns 
   */
  openEdit() {
    let data = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    if (data.length < 1) {
      this.messageService.info("请选择数据后进行编辑!")
    } else {
      let ids = this.frameContext.appContext.frameContextManager.getFrameContextById("data-grid-component").viewModel.uiState['ids']//默认选中的ids
      this.frameContext.viewModel.uiState['selectids'] = ids.join("','");
      this.commandService.execute("rootviewmodelopenDialog2")
    }
  }


}
