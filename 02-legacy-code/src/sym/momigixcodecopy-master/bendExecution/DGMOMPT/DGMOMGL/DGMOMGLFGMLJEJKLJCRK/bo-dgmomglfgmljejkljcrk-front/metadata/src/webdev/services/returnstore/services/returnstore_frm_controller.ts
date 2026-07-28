import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class ReturnstoreFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
    * 复制点击事件
    * @remarks 
    * @returns 
    */
  toolBarItemClickTK(): any {
    console.log("复制")
    //1.校验当前是否选中数据，假如未选中数据，则进行错误提示“当前未进行数据选中，请选中一条数据后进行编辑”

    // 2.校验当前是否选中多个单据编号数据，假如选中多个单据编号数据则进行错误提示“当前选中多条数据，请选择一条数据后进行修改”

    // 执行后：新增并复制单据所有数据，除去单据编号，时间需要更新//到弹窗页面调用构件eapi
    const repository = this.frameContext.repository as BefRepository<any>;
    const selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])
    if (selectdata.selections.length == 0) {
      this.messageService.warning("当前未进行数据选中，请选中一条数据后进行复制!")
    } else if (selectdata.selections.length > 1) {
      this.messageService.warning("当前选中多条数据，请选择一条数据后进行复制!")
    } else {
      this.commandService.execute("rootviewmodelopenDialog3", "root-component")

    }
  }


  /**
   * 选择单条数据
   * @remarks 
   * @returns 
   */
  mymethodTK(method): any {
    console.log("调用的方法")
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("当前未进行数据选中，请选中一条数据后进行操作!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("当前选中多条数据，请选择一条数据后进行操作!")
    } else {
      this.commandService.execute(method)
    }

  }


  /**
   * 是否能编辑
   * @remarks 
   * @returns 
   */
  isEdit(state) {
    console.log("单据状态",state)
    if (state == 0 || state ==2) {//已完成/已红冲只能查看
      this.commandService.execute("datagridcomponentviewmodelopenDialog1")
    }else{
      this.commandService.execute("datagridcomponentviewmodelopenDialog2")

    }

  }
}