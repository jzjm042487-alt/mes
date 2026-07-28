import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { tap, switchMap } from 'rxjs/operators';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { of } from 'rxjs/observable/of';
@Injectable()
export class ReportDeviceConFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService) { }

  /**
   * 确认报工
   * @remarks 
   * @returns 
   */
  buttonClick(uuid, LineId, MomBinBarCode, MomCompletedQuantNo): any {
    //获取报工弹窗传递过来的值
    var bindingDatas = this.frameContext.appContext.frameContextManager.getFrameContextById("ReportDevicewin-0qsy-component_reportdevicewin_basic-form-component").bindingData;
    // console.log("报工弹窗的数据bindingData", bindingDatas)
    var productionLineInfo = bindingDatas['productionLineInfo'];//产线信息
    var productionLineName = bindingDatas['productionLineName'];//产线名称
    var productionLineCode = bindingDatas['productionLineCode'];//产线编号
    var reportingEquipment = bindingDatas['reportingEquipment'];//设备报工数量
    var executeProcess = bindingDatas['executeProcess'];//执行工序
    var momCompletedQuantNo = bindingDatas['momCompletedQuantNo'];//实际报工
    var momBinBarCode = bindingDatas['momBinBarCode'];//料箱条码
    var momDispatchOrderDetail = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData['id']; //明细表id筛选返回的数据
    var dispatchOrderId = bindingDatas['momDispatchOrderDetail'];//派工单详情的内容======================
    var dispatchOrderId_qty = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_qty;//计划数量
    var dispatchOrderId_finishedNum = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_finishedNum;//已报数量
    var dispatchOrderId_jobNumber = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_jobNumber;//工号
    var dispatchOrderId_projectName = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_projectName;//项目名称
    var dispatchOrderId_componentDrawingNumber = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber;//零件图号
    var dispatchOrderId_componentDrawingName = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_componentDrawingName;//零件名称
    var dispatchOrderId_partsDrawingName = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_partsDrawingName;//部件名称
    var dispatchOrderId_partsDrawingNumber = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber;//部件图号
    var dispatchOrderId_batchNo = dispatchOrderId.momDispatchOrderDetail_dispatchOrderId_batchNo;//批次号

    //当前弹窗的数据
    var mybindingData = this.frameContext.appContext.frameContextManager.getFrameContextById("ReportDeviceCon-3khl-component_reportdevicecon_basic-form-component").bindingData;
    // console.log("确认弹窗的数据mybindingData",mybindingData)
    //放到自己的卡片上
    //赋值当前卡片的字段值
    mybindingData.setValue(['productionLineInfo'], productionLineInfo, true, true)//产线信息
    mybindingData.setValue(['productionLineName'], productionLineName, true, true)//产线名称
    mybindingData.setValue(['productionLineCode'], productionLineCode, true, true)//产线编号
    mybindingData.setValue(['reportingEquipment'], reportingEquipment, true, true)//设备报工数量
    mybindingData.setValue(['executeProcess'], executeProcess, true, true)//执行工序
    mybindingData.setValue(['momCompletedQuantNo'], momCompletedQuantNo, true, true)//实际报工
    mybindingData.setValue(['momBinBarCode'], momBinBarCode, true, true)//料箱条码

    //////////////////////////////////派工单详情的内容进行赋值////////////////////////
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail'], momDispatchOrderDetail, true, true)//明细表id
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_finishedNum'], dispatchOrderId_finishedNum, true, true)//已报数量
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_qty'], dispatchOrderId_qty, true, true)//计划数量
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_jobNumber'], dispatchOrderId_jobNumber, true, true)//工号
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_projectName'], dispatchOrderId_projectName, true, true)//项目名称
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber'], dispatchOrderId_componentDrawingNumber, true, true)//零件图号
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName'], dispatchOrderId_componentDrawingName, true, true)//零件名称
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingName'], dispatchOrderId_partsDrawingName, true, true)//部件名称
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber'], dispatchOrderId_partsDrawingNumber, true, true)//部件图号
    mybindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_batchNo'], dispatchOrderId_batchNo, true, true)//批次号
  }


  /**
   * 确认请求后端
   * @remarks 
   * @returns 
   */
  buttonClick2(uuid, MomBinBarCode, MomCompletedQuantNo): any {
    //调用后端构件传递参数(4个)
    //搜索框的值
    var lineid = this.frameContext.root.uiState['lineid'];
    // console.log("lineid", lineid, uuid)
    //调用系统保存方法
    this.commandService.execute("Save1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'equipmentworkreporting';
      const body = {
        uuid: uuid,
        LineId: lineid,
        MomBinBarCode: MomBinBarCode,
        MomCompletedQuantNo: MomCompletedQuantNo,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById(uuid).subscribe(() => {
          this.messageService.info("报工成功!");
          //关闭当前弹窗
          this.commandService.execute("rootviewmodelClose1");
          //关闭上一个弹窗
          this.commandService.execute("rootviewmodelClose1", "ReportDevicewin-0qsy-component_reportdevicewin_root-component");
          this.commandService.execute("rootviewmodelrefresh1", "root-component");

        })
      })
    });
  }
}
