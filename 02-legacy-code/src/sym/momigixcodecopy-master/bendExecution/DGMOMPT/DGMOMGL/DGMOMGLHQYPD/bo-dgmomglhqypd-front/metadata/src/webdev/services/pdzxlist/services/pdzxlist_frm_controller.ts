import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';

@Injectable()
export class PDZXListFrmControllerService {
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService,
  ) { }
  /**表格自定义弹窗 */
  tableopen(val) {
    let parts = val.split("/");
    let result = parts[1];
    if (result == 0) {
      return this.messageService.info("无可查看数据！")
    } else {
      this.commandService.execute("datagridOpenDialog1", "data-grid-component");

    }
  }
  /**
   * 提交审核
   */
  endinventory(mainId,momInventoryState) {

    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    const body = {
      id: mainId,//主表id
      flag: '2',//
      // status:momInventoryState,//审核通过 0 审核不通过 1 //直接传盘点状态
      requestInfo: requestInfo
    }
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri1 = 'endinventory';
    const action$1 = this.beActionService.invokeAction(actionUri1, 'PUT', null, null, body);
    action$1.subscribe(() => {
      this.frameContext.repository.updateById('').subscribe(() => {
        this.messageService.info("提交审核成功!");
        this.commandService.execute("Load1", "root-component")//调用主表刷新 组件通讯调用了的

      })
    })
  }
}
