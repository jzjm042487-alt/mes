import { Injectable } from '@angular/core';
import { FrameContext, CommandContext, BindingData, } from '@farris/devkit';
import { UIState, NgParam } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, CommandService, FormMessageService, NavigationService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class WeldMateSubstitutFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private navigationService: NavigationService,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService) { }



  /**
* 自定义删除
* @remarks 
* @returns 
*/
  myDelete() {
    // console.log("主表")
    //先校验
    //当前未进行数据选中，请选中至少一条数据后进行删除
    const selectionsdata = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid']).selections;
    if (selectionsdata < 1) {
      return this.messageService.error("当前未进行数据选中，请选中至少一条数据后进行删除!");
    } else {
      //执行删除多行
      this.commandService.execute("rootviewmodelRemoveRows1")
    }
  }

  /**
  * 自定义调用弹窗
  * @remarks 
  * @returns 
  */
  mymethod(method,component,dataGrid): any {
    // console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get([component,dataGrid])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择一条数据进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("只能选择一条数据进行操作!")
    } else {
      this.commandService.execute(method)
    }
  }
}