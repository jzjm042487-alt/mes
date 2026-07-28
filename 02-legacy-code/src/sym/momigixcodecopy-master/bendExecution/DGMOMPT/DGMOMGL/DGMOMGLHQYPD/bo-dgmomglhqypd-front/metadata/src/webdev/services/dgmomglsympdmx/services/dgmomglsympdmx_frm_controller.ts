import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';

@Injectable()
export class DGMOMGLSYMPDMXFrmControllerService {
  // public voVariableService:VoVariableService;
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService,
  ) { }
  /**
      * 自定义调用弹窗
      * @remarks 
      * @returns 
      */
  mymethod(method): any {
    // console.log(123)
    // console.log("调用的方法")
    // 没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid'])["checkedRows"].length;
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
   * 报溢报损点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //获取选中的ids
    let checkedRows = this['context'].frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"];
    let ids = checkedRows.map(val => {
      return val.id
    })
    // console.log(ids)
    if (checkedRows.length < 1) {
      return this.messageService.warning("请选择数据进行操作!")
    } else {
       const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'generatelossoverflowdata';//报损报溢
      const body = {
        ids: ids,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("已盘点!");
          this.commandService.execute("Load1","root-component")//调用主表刷新 组件通讯调用了的
        })
      })
  
    }

  }

 
}
