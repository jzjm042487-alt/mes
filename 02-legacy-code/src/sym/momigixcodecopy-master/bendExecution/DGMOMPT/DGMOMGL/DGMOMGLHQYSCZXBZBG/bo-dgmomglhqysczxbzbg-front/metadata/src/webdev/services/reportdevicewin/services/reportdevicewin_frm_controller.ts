import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { tap, switchMap } from 'rxjs/operators';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { of } from 'rxjs/observable/of';
import { format } from 'date-fns';
@Injectable()
export class ReportDevicewinFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService) { }

  /**
   * 测试数据
   * @remarks 
   * @returns 
   */
  buttonClick(): any {
    // console.log(131313)
    //获取主表选择行的值
    var currentItemDadas = this.frameContext.root.bindingData.list.currentItem;
    var productionLineInfo = currentItemDadas['productionLineInfo'];//产线信息
    var productionLineName = currentItemDadas['productionLineName'];//产线名称
    var productionLineCode = currentItemDadas['productionLineCode'];//产线编号
    var reportingEquipment = currentItemDadas['reportingEquipment'];//设备报工
    var reportQty = currentItemDadas['reportQty'];//已报工数量
    var momCompletedQuantNo = currentItemDadas['momCompletedQuantNo'];//设备实际报工
    var executeProcess = currentItemDadas['executeProcess'];//执行工序
    var dispatchNumber = currentItemDadas['dispatchNumber'];//计划数量11
    var dispatchOrderId = currentItemDadas['dispatchOrderId'];//派工单详情的内容======================
    var dispatchOrderId_finishedNum = dispatchOrderId.dispatchOrderId_finishedNum;//派工单已报数量
    var dispatchOrderId_jobNumber = dispatchOrderId.dispatchOrderId_jobNumber;//工号
    var dispatchOrderId_projectName = dispatchOrderId.dispatchOrderId_projectName;//项目名称
    var dispatchOrderId_componentDrawingNumber = dispatchOrderId.dispatchOrderId_componentDrawingNumber;//零件图号
    var dispatchOrderId_componentDrawingName = dispatchOrderId.dispatchOrderId_componentDrawingName;//零件名称
    var dispatchOrderId_partsDrawingName = dispatchOrderId.dispatchOrderId_partsDrawingName;//部件名称
    var dispatchOrderId_partsDrawingNumber = dispatchOrderId.dispatchOrderId_partsDrawingNumber;//部件图号
    var dispatchOrderId_batchNo = dispatchOrderId.dispatchOrderId_batchNo;//批次号



    //获取当前卡片的字段值
    var bindingData = this.frameContext.appContext.frameContextManager.getFrameContextById("ReportDevicewin-0qsy-component_reportdevicewin_basic-form-component").bindingData;
    //赋值当前卡片的字段值
    bindingData.setValue(['productionLineInfo'], productionLineInfo, true, true)//产线信息
    bindingData.setValue(['productionLineName'], productionLineName, true, true)//产线名称
    bindingData.setValue(['productionLineCode'], productionLineCode, true, true)//产线编号
    bindingData.setValue(['reportingEquipment'], reportingEquipment, true, true)//设备报工数量
    bindingData.setValue(['executeProcess'], executeProcess, true, true)//执行工序
    //////////////////////////////////派工单详情的内容进行赋值////////////////////////
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_finishedNum'], dispatchOrderId_finishedNum, true, true)//已报数量
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_qty'], dispatchNumber, true, true)//计划数量
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_jobNumber'], dispatchOrderId_jobNumber, true, true)//工号
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_projectName'], dispatchOrderId_projectName, true, true)//项目名称
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber'], dispatchOrderId_componentDrawingNumber, true, true)//零件图号
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName'], dispatchOrderId_componentDrawingName, true, true)//零件名称
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingName'], dispatchOrderId_partsDrawingName, true, true)//部件名称
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber'], dispatchOrderId_partsDrawingNumber, true, true)//部件图号
    bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_batchNo'], dispatchOrderId_batchNo, true, true)//批次号

    ////其他字段(实际报工和料箱条码)是手填自己维护无需赋值///////////
    //实际报工赋默认值
    bindingData.setValue(['momCompletedQuantNo'], reportingEquipment, true, true)


  }

  /**
   * 报工校验并弹窗
   * @remarks 
   * @returns 
   */
  buttonClick2(momCompletedQuantNo, reportingEquipment, dispatchOrderId_qty, finishedNum): any {
    const nowtime = format(new Date(), 'yyyy-MM-dd HH:mm:ss')//获取当前时间
    const planDate = this.frameContext.root.bindingData['planDate']//获取计划开始时间
    const planEndDate = this.frameContext.root.bindingData['planEndDate']//获取计划结束时间
    const momCompletedQuantNo1 = Number(this.frameContext.bindingData['momCompletedQuantNo']) //本次报工数量
    // console.log(nowtime, planDate, planEndDate, momCompletedQuantNo1);
    ////后端传递明细表字段
    const dispatchNumber=this.frameContext.root.bindingData['dispatchNumber'];
    const reportQty=this.frameContext.root.bindingData['reportQty'];
    // console.log("后端传递明细表字段",dispatchNumber,reportQty)
    if (planDate > nowtime) {
      return this.messageService.info("报工时间早于计划开始时间,不能报工");
    }
    if (planEndDate < nowtime) {
      return this.messageService.info("报工时间超过要求报工时间,不能报工");
    }
    if (momCompletedQuantNo1 <= 0) {
      return this.messageService.info("实际报工小于等于0,报工无效");
    }
    //验证当前派工单明细，需求数量-报工数量-完工数量≥0，如果为假，不允许报工，且给出页面提示信息“完工数量填写错误，请核对数量信息”；
    // if (dispatchOrderId_qty - Number(finishedNum) - momCompletedQuantNo < 0) {
    //   return this.messageService.info("实际报工数量填写错误，核对数量信息");
    // }
    //dispatchNumber///reportOty是明细表数据
     if (dispatchNumber - Number(reportQty) - momCompletedQuantNo < 0) {
      return this.messageService.info("实际报工数量填写错误，核对数量信息");
    }
    //校验实际报工量是否为空，假如实际报工量为空则进行报错“未输入报工数量，请输入报工数量后再进行报工”
    if (momCompletedQuantNo == '') {
      this.messageService.error("未输入报工数量，请输入报工数量后再进行报工")
    }else if(momCompletedQuantNo == 0){
      this.messageService.error("实际报工不可为0")
    }
    // ///////////////下一个判断取值范围
    if (momCompletedQuantNo !== '' && momCompletedQuantNo >= reportingEquipment * 0.95 && momCompletedQuantNo <= reportingEquipment * 1.05) {
      //调用弹窗
      this.commandService.execute("rootviewmodelopenDialog1")
    }
    else if (momCompletedQuantNo !== '' && !(momCompletedQuantNo >= reportingEquipment * 0.95 && momCompletedQuantNo <= reportingEquipment * 1.05)) {
      this.messageService.error("取值范围:设备报工上下5%")
    }
  }
}
