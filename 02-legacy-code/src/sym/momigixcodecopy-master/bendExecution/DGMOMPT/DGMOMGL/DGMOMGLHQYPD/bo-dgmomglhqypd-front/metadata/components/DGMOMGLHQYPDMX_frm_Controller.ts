import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';

@Injectable()
export class DGMOMGLHQYPDMXFrmControllerService {
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService,
  ) { }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //console.log(666)
    //调用自己的保存关闭
    this.commandService.execute("rootviewmodelSaveAndClose1", "DGMOMGLHQYPDMX-k7sx-component_dgmomglhqypdmx_root-component")//调用当前页面的关闭
    //调用父组件的刷新
    this.commandService.execute("Load1", "root-component")//调用主页面的刷新
  }
  /**
   * 报溢报损点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //获取主表这条选中数据的盘点状态
    let mainstatus = this['context'].frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selectedRow.data.momInventoryState;
    //获取选中的ids
    let datas = this['context'].frameContext.appContext.componentManager.get(['DGMOMGLHQYPDMX-k7sx-component_dgmomglhqypdmx_dgmomglsympdmx-component', 'dataGrid_dgmomglsympdmx']).data;
    let ids = datas.map(val => {
      return val.id
    });

    //console.log(ids)
    if (mainstatus == 2) {
      return this.messageService.error("主表数据已经盘点完成,不可重复报损报溢!")
    }
    //调用系统保存方法
    else if (datas.length < 1) {
      return this.messageService.warning("请选择数据进行操作!")
    } else {
      this.commandService.execute("Save1").subscribe(() => {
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
            this.commandService.execute("rootviewmodelClose1")
            this.commandService.execute("Load1", "root-component")//调用主表刷新
          })
        })
      });
    }
  }
}
