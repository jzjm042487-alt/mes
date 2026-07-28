import { BeActionService, BaseDataService, VoVariableService, NotifyService, CommandService } from '@farris/mobile-command-services';
import { ViewModelContext, HttpClient, HttpMethod, HttpHeaders, HttpParams, HttpRequestConfig } from '@farris/mobile-devkit';
import { switchMap, map } from 'rxjs/operators';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';
import { BefRepository } from '@farris/mobile-bef';
export class PlanToDispatchWorkMfrmControllerService extends BaseDataService {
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
    applyDatas() {
        //console.log(123)
        //获取路由参数
        let queryParams = this.viewModelContext.uiState.routerState.queryParams;
        //获取当前卡片页面的字段进行赋值
        this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber = queryParams.jobNumber;
        var pid = this.viewModelContext.uiState.routerState.queryParams['pid'];
        const url1 = '/api/dgmompt/dgmomgl/v1.0/momreporttasklist_mfrm/' + pid;
        let _this = this;

        this.httpClient.get(url1, {}).pipe(
            map((res) => {
                //1.构造自定义的过滤条件，过滤出当前用户提交的的报销单。(过滤条件的参数说明在该步骤结尾有详细说明)
                // _this.viewModelContext.b
                //console.log(41, res, _this);
                //进行卡片赋值
                // MomDispatchOrderDetail
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail = res['id'];//momDispatchOrderDetail
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber = res['dispatchOrderId'].dispatchOrderId_jobNumber;//工号
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber = res['dispatchOrderId'].dispatchOrderId_partsDrawingNumber;//部件图号
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber = res['dispatchOrderId'].dispatchOrderId_componentDrawingNumber;//零件图号
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName = res['dispatchOrderId'].dispatchOrderId_componentDrawingName;//零件名称
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification_MomSpecification = res['materialSpecification'].materialSpecification_MomSpecification;//材质规格
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_singleManHour = res['dispatchOrderId'].dispatchOrderId_singleManHour;//单件工时
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_quasiManHour = res['dispatchOrderId'].dispatchOrderId_quasiManHour;//准结工时
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_baseTotalManHour = res['dispatchOrderId'].dispatchOrderId_baseTotalManHour;//合计工时
                // _this.viewModelContext.bindingData.momTotalHours = res['dispatchOrderId'].dispatchOrderId_componentDrawingName;//总工时
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processName = res['dispatchOrderId'].dispatchOrderId_processName;//工序名称
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processSerialNumber = res['dispatchOrderId'].dispatchOrderId_processSerialNumber;//工序序号
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processContent = res['dispatchOrderId'].dispatchOrderId_processContent;//工序内容
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_planDate = res['planDate'];//计划日期
                _this.viewModelContext.bindingData.momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo = res['dispatchOrderId'].dispatchOrderId_batchNo;//批次号

                //完工数量//班次自己填写的

            })
        ).subscribe()
    }
    /**
     * 输入值更新后
     * @remarks 
     * @returns 
     */
    public changeReportFieldValue() {
        const listViewModelContetext = this.viewModelContext.appContext.viewModelContextManager.getContextById('child-list-dgmomhqybzbgdmx-component');
        const workOrderId = listViewModelContetext.bindingData.list.currentId;
        const eventParams = this.context.eventParams;
        const reportId = eventParams.id;
        const fieldName = eventParams.field;
        const fieldValue = eventParams.value;
        //console.log("eventParams", eventParams, fieldName, fieldValue)

        // 获取报工子实体集合
        const entityCollection = listViewModelContetext.repository.entityCollection;
        const workOrderEntity = entityCollection.getEntityById(workOrderId);
        //console.log(71, workOrderEntity);//null
        const reportEntities = workOrderEntity.dgmomhqybzbgdmxs.toArray();

        // 查找当前实体并修改字段值
        const reportEntity = reportEntities.find((reportEntity: any) => {
            return reportEntity.id === reportId;
        });
        if (reportEntity) {
            //同步更新主表
            //更新子表
            //console.log(reportEntity)
            reportEntity[fieldName] = fieldValue;

        }
    }
    /**
     * 帮助后事件---新增子表数据
     * @remarks 
     * @returns 
     */
    public onUserHelpChange() {
        const { eventParams } = this.context;
        const { uiState } = this.viewModelContext;
        let addData = eventParams.items.map((item) => {
            //console.log(101, item)
            return {
                momUserName: item.momUserName,
                momCompletedQuantNo: 0
            }
        })
        // 批量新增子表并添加到bindingData
        this.batchChild(addData);
    }

    /**
     * 帮助打开前事件
     * @remarks 
     * @returns 
     */
    public beforeOpenHelp() {
        const { uiState } = this.viewModelContext;
        const id = this.viewModelContext.bindingData.id;
        const dgmomhqybzbgdmxs = this.befRepository.entityCollection.getEntityById(id).dgmomhqybzbgdmxs.items;
        let selectedUser = [];
        selectedUser = dgmomhqybzbgdmxs
            .map(item => item.momUserName.momUserName);

        this.voVariableService.setValue('filterUserCode', selectedUser.toString());

    }

    /**
     * 批量新增子表
     * @remarks 
     * @param data 
     * @returns 
     */
    private batchChild(data) {
        //卡片-1
        const cardNo1 = Number(this.viewModelContext.bindingData['momCompletedQuantNo']);
        this.viewModelContext.bindingData.setValue(['momCompletedQuantNo'], cardNo1 - 1, true, true)//产线信息
        const apiProxy = this.befRepository.apiProxy;
        const baseUrl = apiProxy.baseUrl;
        //主表id
        const rootId = this.viewModelContext.bindingData.id;
        // 构造url
        const fullActionUrl = `${baseUrl}/${rootId}/dgmomhqybzbgdmx/batch`;
        debugger
        const requestConfig: HttpRequestConfig = {
            headers: undefined,
            params: undefined,
            body: {
                retrieveDefaultParam: {
                    ids: [],
                    defaultValues: data,
                    isBatch: true
                }
            }
        };

        return apiProxy.request('POST', fullActionUrl, requestConfig).subscribe(res => {
            //console.log(res)
            if (res && res.length >= 1) {
                res.forEach(item => {
                    const entityPath = this.convertBindingPathToEntityPath('/dgmomhqybzbgdmxs', this.viewModelContext);
                    this.befRepository.entityManager.appendEntityByPath(entityPath, item, item);
                })
                this.viewModelContext.bindingData.getList().setCurrentId(res[0].id, true, true);

            }

            this.viewModelContext.bindingData.setValue(['momCompletedQuantNo'], cardNo1, true, true)//产线信息
        });
    }



    private convertBindingPathToEntityPath(bindingPath: string, viewModelContext: ViewModelContext): string {
        const rid = viewModelContext.bindingData.list.currentId; // root表数据id
        let path = '/' + rid;

        const subPaths = bindingPath.split('/');
        if (subPaths.length > 0) {
            for (let index = 1; index < subPaths.length - 1; index++) {
                const subPath = subPaths[index];
                const subData = viewModelContext.bindingData[subPath];
                if (!subData || !subData.currentId) {
                    throw Error(`获取子表完整路径出错，找不到${subData}对应的子表，或对应子表没有当前行。`);
                }
                path += `/${subPath}/${subData.currentId}`;
            }
        }
        path += '/' + subPaths[subPaths.length - 1];

        return path;
    }
    /**
     * 卡片完工数量绑定字段值变化后事件
     * @remarks 
     * @returns 
     */
    momCompletedQuantNoFieldValueChanged2(): any {

        //console.log("卡片字段值变化后事件")

        //如果卡片的值变化了,子表前面的完工数量按照取整,最后一个余数取值
        //获取卡片完工数量的值
        var cardNo = Number(this.viewModelContext.bindingData['momCompletedQuantNo']);
        //先获取行数
        var lineNo = this.viewModelContext.bindingData['dgmomhqybzbgdmxs'].innerList.length;
        //子表的完工数量数组
        var lineNoarr = this.viewModelContext.bindingData['dgmomhqybzbgdmxs'].innerList
        var lineNoarr2 = this.viewModelContext.bindingData['dgmomhqybzbgdmxs'].innerList
        //如果子表没有数组就return
        if(lineNo<1)return
        //如果没有余数就平分
        if (cardNo % lineNo == 0) {
            lineNoarr.forEach(item => { item['momCompletedQuantNo'] = cardNo / lineNo })
            //调用值变化的方法输入值更新后
            // this.changeReportFieldValue()
        } else {
            //如果有余数就前面元素向下取整,最后一个元素用余数
            // lineNoarr.forEach(item => { return item['momCompletedQuantNo'] = Math.floor(cardNo / lineNo) });
            lineNoarr.forEach(item => { item['momCompletedQuantNo'] = Math.floor(cardNo / lineNo) });
            lineNoarr2[lineNoarr2.length - 1]['momCompletedQuantNo'] = cardNo - Math.floor(cardNo / lineNo) * (lineNo - 1);
            //console.log(lineNoarr.forEach(item => { item['momCompletedQuantNo'] = Math.floor(cardNo / lineNo) }), "====>", lineNoarr2[lineNoarr2.length - 1]['momCompletedQuantNo'] = cardNo - Math.floor(cardNo / lineNo) * (lineNo - 1))
            //调用值变化的方法输入值更新后
            // this.changeReportFieldValue()
        }
    }

    /**
     * 报工点击事件2
     * @remarks 
     * @returns 
     */
    toolBarItemClick2(save, uuid): any {

        const nowtime = format(new Date(), 'yyyy-MM-dd HH:mm:ss')//获取当前时间
        const planDate = this.viewModelContext.bindingData['momDispatchOrderDetail']['momDispatchOrderDetail_planDate']//获取计划开始时间
        const planEndDate = this.viewModelContext.bindingData['momDispatchOrderDetail']['momDispatchOrderDetail_planEndDate']//获取计划结束时间
        const momCompletedQuantNo = Number(this.viewModelContext.bindingData['momCompletedQuantNo']) //本次报工数量
        //console.log(243, nowtime, planDate, planEndDate, momCompletedQuantNo)
        if (planDate > nowtime) {
            return this.notifyService.info("报工时间早于计划开始时间,不能报工");
        }
        if (planEndDate < nowtime) {
            return this.notifyService.info("报工时间超过要求报工时间,不能报工");
        }
        if (momCompletedQuantNo <= 0) {
            return this.notifyService.info("完工数量小于等于0,报工无效");
        }

        //通过eapi发送请求进行主表数据获取
        //获取路由参数
        let queryParams = this.viewModelContext.uiState.routerState.queryParams;
        //获取当前卡片页面的字段进行赋值
        var pid = this.viewModelContext.uiState.routerState.queryParams['pid'];
        const url1 = '/api/dgmompt/dgmomgl/v1.0/momreporttasklist_mfrm/' + pid;
        let _this = this;
        this.httpClient.get(url1, {}).pipe(
            map((res) => {
                //console.log(264, res, _this);
                const dispatchNumber = Number(res['dispatchNumber'])//计划数量(需求数量)
                const reportQty = Number(res['reportQty'])//已报工数量
                //console.log("计划数量//已报工数量//卡片本次完工数量", dispatchNumber, reportQty, momCompletedQuantNo)
                //验证当前派工单明细，需求数量-报工数量-完工数量≥0，如果为假，不允许报工，且给出页面提示信息“完工数量填写错误，请核对数量信息”；
                if (dispatchNumber - reportQty - momCompletedQuantNo < 0) {
                    return this.notifyService.info("完工数量填写错误，核对数量信息");
                }

                const dgmomhqybzbgdmxs = _this.viewModelContext.bindingData.list.dgmomhqybzbgdmxs//获取子表数据
                var arr = this.viewModelContext.bindingData['dgmomhqybzbgdmxs'].innerList;
                var momUserNameitem = arr.some(val => { return val.momUserName == '' })
                //console.log("momUserNameitem", momUserNameitem)
                if (dgmomhqybzbgdmxs.length == 0 || momUserNameitem == true) {//判断子表和报工人是否为空
                    return _this.notifyService.info("子表数据或者报工人不能为空");
                }
                if (arr.every(val => { return val.momCompletedQuantNo == '0' })) {
                    return _this.notifyService.info("子表完工数量不能为空");
                }
                //主表完工数量
                const mainmomCompletedQuantNo = _this.viewModelContext.bindingData['momCompletedQuantNo'];
                const sonmomCompletedQuantNo = arr.map(val => {
                    return val.momCompletedQuantNo
                })
                //console.log("sonmomCompletedQuantNo", sonmomCompletedQuantNo)
                //遍历子表的完工数量求和函数
                function sum(arr) {

                    var s = 0;

                    arr.forEach(function (val, idx, arr) {

                        s += val;

                    }, 0);



                    return s;

                };
                if (sum(sonmomCompletedQuantNo) > mainmomCompletedQuantNo) {
                    return _this.notifyService.info("人员完工数量和大于主表完工数量总数,请检查");
                }

                //如果删除了子表的所有数据就把卡片的完工数量清空
                if (dgmomhqybzbgdmxs.length < 1) {
                    _this.viewModelContext.bindingData['momCompletedQuantNo'] = 0;
                    return _this.notifyService.info("子表无数据,请检查完工数量!");
                }

                // 调用系统保存方法
                return this.commandService.execute(save).subscribe(() => {
                    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
                    const actionUri = 'updatatabledata';
                    const httpMethod = 'PUT';
                    const body = {
                        uuid: uuid,
                    }
                    this.beActionService.invokeAction(actionUri, httpMethod, null, null, body).subscribe(
                        this.notifyService.info("报工成功!")
                    );
                })
            })
        ).subscribe();

    }
}
