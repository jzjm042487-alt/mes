import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';

@Injectable()
export class DGMOMGLHQySBCNFrmControllerService {
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService,
  ) { }
  /**结束盘点
   * 
   */
  inventoryover(id, status,val) {
     let parts = val.split("/");
    let result = parts[1];
    if (result == 0) {
      return this.messageService.info("无数据不可以结束盘点！")
    } else if (status == 2) {
      return this.messageService.info("已盘点完成！")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'endinventory';//结束盘点
      const body = {
        id: id,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("Load1", "root-component")//调用自己页面的加载
        })
      })
    }

  }
  /**表格自定义弹窗 */
  tableopen(val) {
    let parts = val.split("/");
    let result = parts[1];
    if (result == 0) {
      return this.messageService.info("无可查看数据！")
    } else {
      this.commandService.execute("datagridcomponentviewmodelopenDialog1", "data-grid-component");

    }
  }

    /**审核通过
   * 
   */
  passthrough(id,status,val){
     let parts = val.split("/");
    let result = parts[1];
    if (result == 0) {
      return this.messageService.info("无数据不可以结束盘点！")
    } else if (status != 3) {
      return this.messageService.info("非审核中不可以进行审核操作！")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'endinventory';//结束盘点
      const body = {
        id: id,
        flag:"1",//pc
        status:"0",//审核通过
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("Load1", "root-component")//调用自己页面的加载
        })
      })
    }
  }
   /**驳回（审核不通过）
   * 
   */
  reject(id,status,val){
     let parts = val.split("/");
    let result = parts[1];
    if (result == 0) {
      return this.messageService.info("无数据不可以结束盘点！")
    } else if (status != 3) {
      return this.messageService.info("非审核中不可以进行驳回操作！")
    } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'endinventory';//结束盘点
      const body = {
        id: id,
        flag:"1",//pc
        status:"1",//审核不通过
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.commandService.execute("Load1", "root-component")//调用自己页面的加载
        })
      })
    }
  }

}
