import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class DGMOMGLYKRWFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
    * 自定义调用弹窗
    * @remarks 
    * @returns 
    */
  mymethod(method): any {
    console.log(123)
    console.log("调用的方法")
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
    * 自定义删除
    * @remarks 
    * @returns 
    */
    mydel(){
      let selectdata = this.frameContext.appContext.componentManager.get(['left-data-grid-component', 'left-data-grid'])["checkedRows"];
   console.log(selectdata)
    // if (selectdata == 0) {
    //   return this.messageService.warning("请选择一条数据进行操作!")
    // }
let flag=  selectdata.some(item=>{
return item.data.momExecutionStatus==2
    })
    if(flag){
      return this.messageService.warning("只能删除空闲中的数据!")
    }else{
      this.commandService.execute("rightdatagridcomponentviewmodelRemoveRows1")
    }
    }
  }
