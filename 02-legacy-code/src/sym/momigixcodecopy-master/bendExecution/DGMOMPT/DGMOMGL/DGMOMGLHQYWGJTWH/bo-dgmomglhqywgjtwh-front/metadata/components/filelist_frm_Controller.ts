import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { of } from 'rxjs';
@Injectable()
export class FilelistFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }



  /**
   * 编辑查看点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(methods): any {
    //选择一条数据
    let arr = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']).selections;
    // console.log(arr)
    if (arr.length < 1) {
      this.messageService.error("未选择数据,请先选择数据!")
    } else if (arr.length > 1) {
      this.messageService.error("请选择一条数据!")
    } else {
      this.commandService.execute(methods)
      }
  }
}
