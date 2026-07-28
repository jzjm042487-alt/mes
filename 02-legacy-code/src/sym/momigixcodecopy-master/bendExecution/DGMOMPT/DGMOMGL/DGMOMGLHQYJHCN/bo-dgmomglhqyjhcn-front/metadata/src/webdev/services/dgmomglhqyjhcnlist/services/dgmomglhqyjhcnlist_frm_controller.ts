import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';

@Injectable()
export class DGMOMGLHQYJHCNListFrmControllerService {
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
      this.frameContext.viewModel.uiState['dgids'] = ids.join("','");
      this.commandService.execute("rootviewmodelopenDialog2")
    }
  }

  /**
*自定义删除
* @remarks 
* @returns 
*/
  mydel() {
    // console.log(66)
    //调用系统删除方法
    this.commandService.execute("RemoveRows1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'pushingdata';//推送数据
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
            // this.commandService.execute("Load1")
        })
      })
    });
  }

}
