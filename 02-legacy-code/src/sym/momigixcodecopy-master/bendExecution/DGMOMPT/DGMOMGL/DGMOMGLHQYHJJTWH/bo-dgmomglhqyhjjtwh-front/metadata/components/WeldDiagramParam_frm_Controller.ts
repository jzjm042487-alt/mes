import { Injectable } from '@angular/core';
import { CommandService, FormMessageService } from '@farris/command-services';
import { FrameContext } from '@farris/devkit';
@Injectable()
export class WeldDiagramParamFrmControllerService {
  constructor(private frameContext: FrameContext,
    private commandService: CommandService,
    private mesg: FormMessageService) { }


  /**
   * 自定义弹窗点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(methods): any {
    //方法名
    // console.log(methods)
    //判断如果没有选中数据就不许点击编辑
    if (this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections.length < 1) {
      return this.mesg.error("未选中数据,请检查!")
    } else if (this['context'].frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections.length > 1) {
      return this.mesg.error("一次只能编辑一条!")
    } else if (this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selections.length == 1) {
      //调用方法
      this.commandService.execute(methods)
    }

  }
  /**
  * 自定义弹窗预览事件
  * @remarks 
  * @returns 
  */
  myview(): any {
    //调用方法
    this.commandService.execute("rootviewmodelopenDialog3")

  }
}
