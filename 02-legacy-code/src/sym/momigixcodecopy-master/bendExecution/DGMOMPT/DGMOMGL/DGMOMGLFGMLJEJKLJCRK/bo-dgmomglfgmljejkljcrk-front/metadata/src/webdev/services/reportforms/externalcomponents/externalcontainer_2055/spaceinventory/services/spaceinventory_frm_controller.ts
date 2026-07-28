import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class SpaceInventoryFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 选择单条数据
   * @remarks 
   * @returns 
   */
  mymethod(method): any {
    console.log(123)
    //没有选择数据进行提示
    let selectdata = this.frameContext.appContext.componentManager.get(['SpaceInventory-w2am-component_spaceinventory_data-grid-component', 'dataGrid'])["checkedRows"].length;
    if (selectdata == 0) {
      return this.messageService.warning("当前未进行数据选中，请选中一条数据后进行编辑!")
    }
    //获取当前选中的多行数据,只能选择一条进行操作
    //判断条件进行跳转
    else if (selectdata > 1) {
      return this.messageService.warning("当前选中多条数据，请选择一条数据后进行修改!")
    } else {
      this.commandService.execute(method)
    }

  }
  }