import { BeActionService, BaseDataService, VoVariableService, NotifyService, CommandService } from '@farris/mobile-command-services';
import { ViewModelContext, HttpClient } from '@farris/mobile-devkit';
import { switchMap, map } from 'rxjs/operators';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';
import { BefRepository } from '@farris/mobile-bef';
export class WarehousingPreviewMfrmControllerService extends BaseDataService {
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
     * 获取full卡片数据
     * @remarks 
     * @returns 
     */
    takeData() {
        //console.log(12345)
        //当前页面变量的值为false
        this.viewModelContext.uiState['buttonview'] = false;//不禁用
        //获取路由参数
        let queryParams = this.viewModelContext.uiState.routerState.queryParams;
        const bindingData = this.viewModelContext.bindingData;
        //获取当前卡片页面的字段进行赋值
        bindingData.setValue(['productionLineInfo'], queryParams.productionLineInfo, true, true)//产线信息
        bindingData.setValue(['productionLineName'], queryParams.productionLineName, true, true)//产线名称
        bindingData.setValue(['productionLineCode'], queryParams.productionLineCode, true, true)//产线编码
        bindingData.setValue(['reportingEquipment'], queryParams.reportingEquipment, true, true)//设备报工数量
        bindingData.setValue(['executeProcess'], queryParams.executeProcess, true, true)//执行工序
        bindingData.setValue(['momBinBarCode'], queryParams.momBinBarCode, true, true)//料箱条码
        bindingData.setValue(['momCompletedQuantNo'], queryParams.momCompletedQuantNo, true, true)//实际报工


        //////////////////////////////////派工单详情的内容进行赋值////////////////////////
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail'], queryParams.momDispatchOrderDetail, true, true)//momDispatchOrderDetail主键
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_jobNumber'], queryParams.jobNumber, true, true)//工号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_projectName'], queryParams.projectName, true, true)//项目名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingName'], queryParams.partsDrawingName, true, true)//部件名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber'], queryParams.partsDrawingNumber, true, true)//部件图号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName'], queryParams.componentDrawingName, true, true)//零件名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber'], queryParams.componentDrawingNumber, true, true)//零件图号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_reportQty'], queryParams.reportQty, true, true)//已报数量
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_qty'], queryParams.dispatchOrderId_qty, true, true)//计划数量
    }
    /**
   * 确认报工
   * @remarks 
   * @returns 
   */
    reportWare(save, uuid, MomBinBarCode, MomCompletedQuantNo) {
         //当前页面变量的值为false
        this.viewModelContext.uiState['buttonview'] = true;//禁用
        //调用后端构件传递参数(4个)
        //搜索框的值
        let queryParams = this.viewModelContext.uiState.routerState.queryParams;
        var lineid = queryParams.lineid;

        //console.log("lineid", lineid, uuid)
        // 调用系统保存方法
        this.commandService.execute(save).subscribe(() => {
            //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
            const actionUri = 'equipmentworkreporting';
            const httpMethod = 'PUT';
            const body = {
                uuid: uuid,
                LineId: lineid,
                MomBinBarCode: MomBinBarCode,
                MomCompletedQuantNo: MomCompletedQuantNo,
            }
            this.beActionService.invokeAction(actionUri, httpMethod, null, null, body).subscribe(
                this.notifyService.info("报工成功!"),
                // this.commandService.execute("cardpageviewmodelNavigate1")
                
            );
        })
        // setTimeout(( this.commandService.execute("cardpageviewmodelNavigate1")),5000)
        // this.commandService.execute("cardpageviewmodelNavigate1")
    }
}
