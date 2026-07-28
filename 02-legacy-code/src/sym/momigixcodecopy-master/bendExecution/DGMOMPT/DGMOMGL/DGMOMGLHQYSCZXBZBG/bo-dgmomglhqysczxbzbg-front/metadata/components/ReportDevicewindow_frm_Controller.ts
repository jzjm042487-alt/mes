import { Injectable } from '@angular/core';
import { CommandContext, BindingData, FrameContext, Context } from '@farris/devkit';
import { FormMessageService, CommandService } from '@farris/command-services';
@Injectable()
export class ReportDevicewindowFrmControllerService {
  constructor(
    private context: Context,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private msg: FormMessageService
  ) { }
  
  /**
   * 实际报工绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  actualReportFieldValueChanged(): any {
    //设备报工上下5%（需要配置基础数据）不可为空
    console.log("实际报工绑定字段值变化后事件")
    //1:实际报工不能为空
    var actualReport = this.frameContext.bindingData['actualReport'];//实际报工数量
    if (actualReport == '' || Number(actualReport) < 1) {
      this.msg.error("未输入报工数量，请输入报工数量后再进行报工")
    }
    var actualReport = this.frameContext.bindingData['actualReport'];//实际数量
    var reportingEquipment = this.frameContext.bindingData['reportingEquipment'];//设备报工
    console.log(43, actualReport, reportingEquipment)
    if (Number(actualReport)<(reportingEquipment*Math.random()*5+5)){
      this.msg.error("实际报工数量的值范围泊位为设备报工的上下5%")
    }

  }

  /**
   * 返回设备报工bacK
   * @remarks 
   * @returns 
   */
  buttonClick(): any {
    history.go()
  }

  /**
   * 报工
   * @remarks 
   * @returns 
   */
  buttonClick2(): any {
    //先校验条件
    //料箱条码是否为空，假如料箱条码为空，表示此次入库类型为非常规入库，不请求集控系统接口叫AGV
    var lxCode=this.frameContext.bindingData['productionLineId'].productionLineId_MomLineCode;
    if (lxCode==''){
      return
    }
    //调用弹窗命令
    return this.commandService.execute("rootviewmodelopenDialog1").subscribe()
  }

}
