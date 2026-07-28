import { Injectable } from '@angular/core';
import { of } from 'rxjs';
import { tap, switchMap } from 'rxjs/operators';
import { AppContext, BindingList, FrameContext } from '@farris/devkit';
import { CommandService, FormLoadingService,FormMessageService } from '@farris/command-services';

@Injectable()
export class DGMOMGLHQYWGJTFrmControllerService {
  constructor(private appContext: AppContext,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private messageService: FormMessageService) { }


  /**
   * 自定义方法
   * @remarks 
   * @returns 
   */
  mymethod(method): any {
    // console.log(82)
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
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

  /**
   * 自定义逻辑删除
   * @remarks 
   * @returns 
   */
  mydelete(method): any {
     //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("请选择数据后进行删除!")
    } else {
      this.commandService.execute(method)
    }
  }
}