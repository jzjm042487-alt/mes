import { BeActionService, BaseDataService, VoVariableService, NotifyService, CommandService } from '@farris/mobile-command-services';
import { ViewModelContext, HttpClient } from '@farris/mobile-devkit';
import { switchMap, map } from 'rxjs/operators';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';
import { BefRepository } from '@farris/mobile-bef';
export class FullContainerStorageMfrmControllerService extends BaseDataService {
    public beActionService: BeActionService;
    public notifyService: NotifyService;
    private httpClient: HttpClient;
    private voVariableService: VoVariableService;
    private commandService: CommandService;
    constructor(viewModelContext: ViewModelContext
    ) {
        super(viewModelContext);
        this.httpClient = new HttpClient();
        this.voVariableService = this.getService<VoVariableService>(VoVariableService);
        this.commandService = this.getService<CommandService>(CommandService);
        this.beActionService = this.getService<BeActionService>(BeActionService);
        this.notifyService = this.getService<NotifyService>(NotifyService);
    }
    /**
     * 获取数据
     * @remarks 
     * @returns 
     */
    takeData() {
        // //console.log(123)
        //获取路由参数
        let queryParams = this.viewModelContext.uiState.routerState.queryParams;
        const bindingData = this.viewModelContext.bindingData;
        //设置页面路由的值
        this.viewModelContext.viewModel.uiState['lineid'] = queryParams.lineid;
        //  this.voVariableService.setValue('lineid', queryParams.lineid);
        //页面赋值
        bindingData.setValue(['productionLineInfo'], queryParams.productionLineInfo, true, true)//产线信息
        bindingData.setValue(['productionLineName'], queryParams.productionLineName, true, true)//产线名称
        bindingData.setValue(['productionLineCode'], queryParams.productionLineCode, true, true)//产线编码
        bindingData.setValue(['reportingEquipment'], queryParams.reportingEquipment, true, true)//设备报工数量
        bindingData.setValue(['executeProcess'], queryParams.executeProcess, true, true)//执行工序
        bindingData.setValue(['momCompletedQuantNo'], queryParams.reportingEquipment, true, true)//实际报工赋默认值

        //////////////////////////////////派工单详情的内容进行赋值////////////////////////
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail'], queryParams.detailsid, true, true)//momDispatchOrderDetail主键
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_jobNumber'], queryParams.jobNumber, true, true)//工号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_projectName'], queryParams.projectName, true, true)//项目名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingName'], queryParams.partsDrawingName, true, true)//部件名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber'], queryParams.partsDrawingNumber, true, true)//部件图号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName'], queryParams.componentDrawingName, true, true)//零件名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber'], queryParams.componentDrawingNumber, true, true)//零件图号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_reportQty'], queryParams.reportQty, true, true)//已报数量
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_qty'], queryParams.dispatchNumber, true, true)//计划数量

    }
    /**
   * 报工
   * @remarks 
   * @returns 
   */
    reportFull() {
        let queryParams = this.viewModelContext.uiState.routerState.queryParams;
        const nowtime = format(new Date(), 'yyyy-MM-dd HH:mm:ss');//获取当前时间
        const planDate = queryParams.planDate;//获取计划开始时间
        const planEndDate = queryParams.planEndDate;//获取计划结束时间
        const momCompletedQuantNo1 = Number(this.viewModelContext.bindingData['momCompletedQuantNo']) //本次报工数量
        //console.log(nowtime, planDate, planEndDate, momCompletedQuantNo1);
        ////后端传递明细表字段
        const dispatchNumber = queryParams.dispatchNumber;
        const reportQty = queryParams.reportQty;
        // //console.log("后端传递明细表字段",dispatchNumber,reportQty)
        if (planDate > nowtime) {
            return this.notifyService.info("报工时间早于计划开始时间,不能报工");
        }
        if (planEndDate < nowtime) {
            return this.notifyService.info("报工时间超过要求报工时间,不能报工");
        }
        if (momCompletedQuantNo1 <= 0) {
            return this.notifyService.info("实际报工小于等于0,报工无效");
        }
        //验证当前派工单明细，需求数量计划数量-报工数量-完工数量≥0，如果为假，不允许报工，且给出页面提示信息“完工数量填写错误，请核对数量信息”；
        if (dispatchNumber - Number(reportQty) - momCompletedQuantNo1 < 0) {
            return this.notifyService.info("实际报工数量填写错误，核对数量信息");
        }
        const momCompletedQuantNo = this.viewModelContext.bindingData.momCompletedQuantNo;//实际报工
        const reportingEquipment = this.viewModelContext.bindingData.reportingEquipment;//设备报工数量
        // 校验页面
        //校验实际报工量是否为空，假如实际报工量为空则进行报错“未输入报工数量，请输入报工数量后再进行报工”
        if (momCompletedQuantNo == '') {
            this.notifyService.error("未输入报工数量，请输入报工数量后再进行报工")
        } else if (momCompletedQuantNo == 0) {
            this.notifyService.error("实际报工不可为0")
        }
        // ///////////////下一个判断取值范围
        if (momCompletedQuantNo !== '' && momCompletedQuantNo >= reportingEquipment * 0.95 && momCompletedQuantNo <= reportingEquipment * 1.05) {
            //调用弹窗跳转到入库预览
            this.commandService.execute("cardpageviewmodelNavigate1")
        }
        else if (momCompletedQuantNo !== '' && !(momCompletedQuantNo >= reportingEquipment * 0.95 && momCompletedQuantNo <= reportingEquipment * 1.05)) {
            this.notifyService.error("取值范围:设备报工上下5%")
        }
        // //跳转到入库预览
        // this.commandService.execute("cardpageviewmodelNavigate1");
    }
}

