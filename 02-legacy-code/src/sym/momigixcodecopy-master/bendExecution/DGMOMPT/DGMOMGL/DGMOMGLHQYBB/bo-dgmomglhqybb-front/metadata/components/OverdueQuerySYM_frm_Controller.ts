import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class OverdueQuerySYMFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(mainid): any {
    // //console.log("this",mainid)
    let arrobjdata = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).data;
    let sendarr = arrobjdata.map(val => {
      return {
        ckid: val.momWarehouseId.momWarehouseId,
        kqid: val.momReservoirAreaId.momReservoirAreaId,
        hwid: val.momGoodsAllocationId.momGoodsAllocationId,
        wlid: val.momMaterialId.momMaterialId,
        verificationCode: val.momInspectionCode,
        ValidityPeriod: val.momPeriodValidity,
        mainId: mainid
      }
    })
    // //console.log("sendarr",sendarr)

    this.commandService.execute("Save1").subscribe(() => {
      //调用系统保存方法
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'updatevalidityperiod';
      const body = {
        datas: sendarr,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        // this.frameContext.repository.updateById(mainid).subscribe(() => {
        this.messageService.info("超期检修成功!");
        // this.commandService.execute("rootviewmodelrefresh1")
        // })
      })
    })
  }

  /**
   * 超期标识点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //获取选中的数据
    let checkedRowsarr = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    //console.log(checkedRowsarr)
    if (checkedRowsarr.length < 1) {
      this.messageService.error("请选择要操作的数据!")
    } else {
        let sendarr = checkedRowsarr.map(val => {
      return {
        ckid: val.data.momWarehouseId.momWarehouseId,
        kqid: val.data.momReservoirAreaId.momReservoirAreaId,
        hwid: val.data.momGoodsAllocationId.momGoodsAllocationId,
        wlid: val.data.momMaterialId.momMaterialId,
        verificationCode: val.data.momInspectionCode
      }
    })
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'updateflag';
      const body = {
        datas: sendarr,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        // this.frameContext.repository.updateById(mainid).subscribe(() => {
        this.messageService.info("更新超期标识成功!");
        // this.commandService.execute("rootviewmodelrefresh1")
        // })
      })
    }
  }
}
