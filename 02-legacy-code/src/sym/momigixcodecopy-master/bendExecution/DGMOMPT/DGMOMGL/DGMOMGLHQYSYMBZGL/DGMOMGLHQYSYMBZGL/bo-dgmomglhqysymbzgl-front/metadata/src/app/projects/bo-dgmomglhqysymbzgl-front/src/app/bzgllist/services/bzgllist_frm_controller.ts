import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';

@Injectable()
export class BZGLListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService
  ) { }


  /**
  * 自定义调用弹窗
  * @remarks 
  * @returns 
  */
  mymethod(method): any {
    // //console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(["data-grid-component", "dataGrid"])["checkedRows"].length;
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
