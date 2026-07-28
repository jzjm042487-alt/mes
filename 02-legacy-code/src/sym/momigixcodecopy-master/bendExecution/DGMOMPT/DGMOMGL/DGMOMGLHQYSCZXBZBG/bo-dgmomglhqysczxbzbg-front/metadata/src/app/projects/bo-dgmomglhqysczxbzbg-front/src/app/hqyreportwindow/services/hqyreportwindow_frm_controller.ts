import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { tap, switchMap } from 'rxjs/operators';
import { format } from 'date-fns';

import { of } from 'rxjs/observable/of';
@Injectable()
export class HqyReportWindowFrmControllerService {
    constructor(
        private frameContext: FrameContext,
        private beActionService: BeActionService,
        private commandService: CommandService,
        private messageService: FormMessageService) { }
    /**
    * 测试传递的变量
    * @remarks 
    * @returns 
    */
    initData() {
        //选中行的id
        var selectId = this.frameContext.uiState['selectId'];
        //详情表id给这个字段后端取值
        var detailsid = this.frameContext.uiState['detailsid'];
        //console.log("Number(this.frameContext.uiState['dispatchNumber'])", Number(this.frameContext.uiState['dispatchNumber']))//
        // //console.log("详情表行id", detailsid)//
        //派工明细表当前行选中的数据信息
        var selectInfo = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])._selectedRow.data
        //console.log("当前行选中的全部数据信息", selectInfo)
        //取出派工明细表各个字段的值
        var jobNumber = selectInfo.dispatchOrderId.dispatchOrderId_jobNumber;//工号
        var componentDrawingNumber = selectInfo.dispatchOrderId.dispatchOrderId_componentDrawingNumber;//零件图号
        var partsDrawingNumber = selectInfo.dispatchOrderId.dispatchOrderId_partsDrawingNumber;//部件图号
        var componentDrawingName = selectInfo.dispatchOrderId.dispatchOrderId_componentDrawingName;//零件名称
        var momSpecification = selectInfo.materialSpecification.materialSpecification_MomSpecification;//规格材质
        var quasiManHour = selectInfo.dispatchOrderId.dispatchOrderId_quasiManHour;//准结工时
        var singleManHour = selectInfo.dispatchOrderId.dispatchOrderId_singleManHour;//单件工时
        var baseTotalManHour = selectInfo.dispatchOrderId.dispatchOrderId_baseTotalManHour;//总工时
        var teamId = selectInfo.teamId.teamId_MomTeamName;//班组id name:teamId_MomTeamName
        var batchNo = selectInfo.dispatchOrderId.dispatchOrderId_batchNo;//批次
        var planDate = selectInfo.planDate;//计划时间
        var processSerialNumber = selectInfo.dispatchOrderId.dispatchOrderId_processSerialNumber;//工序序号
        var processName = selectInfo.dispatchOrderId.dispatchOrderId_processName;//工序名称
        var processContent = selectInfo.dispatchOrderId.dispatchOrderId_processContent;//工序内容
        var teamid = selectInfo.teamId.teamId



        //获取当前卡片对应的值
        var bindingData = this.frameContext.appContext.frameContextManager.getFrameContextById("HqyReportWindow-cjw8-component_hqyreportwindow_basic-form-component").bindingData;
        //设置当前卡片的值
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_jobNumber'], jobNumber, true, true);//工号 
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber'], partsDrawingNumber, true, true);//部件号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber'], componentDrawingNumber, true, true);//零件号   
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName'], componentDrawingName, true, true);//零件名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_momSpecification'], momSpecification, true, true);//规格材质
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_quasiManHour'], quasiManHour, true, true);//准结工时
        //班次自己写
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_singleManHour'], singleManHour, true, true);//单件工时
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_baseTotalManHour'], baseTotalManHour, true, true);//总工时
       
        // bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_teamId'], teamId, true, true);//班组
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_teamId_MomTeamName'], teamId, true, true);//班组
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_batchNo'], batchNo, true, true);//批次
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_planDate'], planDate, true, true);//计划时间
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_processSerialNumber'], processSerialNumber, true, true);//工序序号
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_processName'], processName, true, true);//工序名称
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail_dispatchOrderId_processContent'], processContent, true, true);//工序内容
        // bindingData.setValue(['momDetailID'], detailsid, true, true);//详情表id
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail'], detailsid, true, true);
        //完工时间自己写  
        bindingData.setValue(['momDispatchOrderDetail', 'momDispatchOrderDetail'], selectId, true, true);//行id

        //设置变量的值teamid2
        this.frameContext.uiState.setPropertyValue('teamid2', teamid);
         //完工数量自己写
        // bindingData.setValue(['momCompletedQuantNo'],Number(this.frameContext.uiState['dispatchNumber'])-Number(this.frameContext.uiState['reportQty']) , true, true);

    }

    /**
     * 明细表详情
     * @remarks 
     * @returns 
     */
    toolBarItemClick(): any {
        //获取人员选择穿梭框人员的值
        var usersdataids = this.frameContext.root.appContext.frameContextManager.getFrameContextById("HqyReportWindow-cjw8-component_hqyreportwindow_root-component").uiState['userids']
        //console.log("获取人员选择穿梭框人员的值", usersdataids)

        // //获取人员传过来的数据
        // var modalRootFrameContext = this.frameContext.root.appContext.frameContextManager.getFrameContextById("HqyReportWindow-cjw8-component_hqyreportwindow_root-component").uiState['userdatahqy'];
        // var selsectUserids = this.frameContext.root.appContext.frameContextManager.getFrameContextById("selectReportUser-ud7o-component_selectreportuser_root-component")
        // //console.log(modalRootFrameContext)
        // //console.log("selsectUserids", selsectUserids)


    }

    /**
     * 返回点击事件
     * @remarks 
     * @returns 
     */
    tabToolbarItemClick(): any {
        history.go(-1)
    }


    /**
     * 子表完工数量绑定字段值变化后事件
     * @remarks 
     * @returns 
     */
    momCompletedQuantNoFieldValueChanged(): any {
        //将子表的班组和人员关联的id赋值给be自己写的字段没否则数据库字段没有值
        // this.frameContext.bindingData['dgmomhqybzbgdmxs'].innerList._tail.array.forEach(item => {
        //     item.momEmployeeId.momEmployeeId = item.momEmployeeId.momEmployeeId_ID;
        //     item.momTeamGroup.momTeamGroup = item.momTeamGroup.momTeamGroup_ID;
        //     //console.log(215, item.momEmployeeId.momEmployeeId, item.momTeamGroup.momTeamGroup)
        // })
        //如果行数变化或者行内的完工数量变化,就改变卡片完工数量的值
        // //console.log("字段值变化后事件")

        //浮点数相加精度问题
        function add(arg1, arg2) {

            var r1, r2, m;

            try { r1 = arg1.toString().split(".")[1].length } catch (e) { r1 = 0 }

            try { r2 = arg2.toString().split(".")[1].length } catch (e) { r2 = 0 }

            m = Math.pow(10, Math.max(r1, r2))

            return (arg1 * m + arg2 * m) / m

        };
        //子表行的完工数量和
        var tablearrsum = this.frameContext.bindingData['dgmomhqybzbgdmxs'].innerList._tail.array.map
            (a => {
                if (a.momCompletedQuantNo != Number(a.momCompletedQuantNo)) {
                    return this.messageService.error("完工数量为数值类型!")
                } else {
                    return Number(a.momCompletedQuantNo)
                }
            }).reduce(function (prev, cur) {
                return add(prev, cur)
            }, 0)
        //赋值给卡片的完工数量
        this.frameContext.bindingData['momCompletedQuantNo'] = tablearrsum
        //console.log("子表行的完工数量和", tablearrsum)

    }

    /**
     * 卡片完工数量绑定字段值变化后事件
     * @remarks 
     * @returns 
     */
    momCompletedQuantNoFieldValueChanged2(val): any {
        //console.log("卡片字段值变化后事件", val)
        let nowval = val;
        //将这里的值变成数值类型
        // this.frameContext.bindingData.setValue(['momCompletedQuantNo'], Number(nowval), true, true);//行id
        if (nowval != Number(nowval)) {
            return this.messageService.error("完工数量为数值类型!")
        }
        //如果卡片的值变化了,子表前面的完工数量按照取整,最后一个余数取值
        //获取卡片完工数量的值
        var cardNo = Number(this.frameContext.bindingData['momCompletedQuantNo']);

        //先获取行数
        var lineNo = Number(this.frameContext.bindingData['dgmomhqybzbgdmxs'].innerList._tail.array.length);
        //子表的完工数量数组
        var lineNoarr = this.frameContext.bindingData['dgmomhqybzbgdmxs'].innerList._tail.array;
        //如果没有余数就平分
        if (cardNo % lineNo == 0) {
            lineNoarr.forEach(item => { return item['momCompletedQuantNo'] = Number(cardNo / lineNo) })
        } else {
            //如果有余数就前面元素向下取整,最后一个元素用余数
            lineNoarr.forEach(item => { return item['momCompletedQuantNo'] = Math.floor(cardNo / lineNo) });
            lineNoarr[lineNoarr.length - 1]['momCompletedQuantNo'] = cardNo - Math.floor(cardNo / lineNo) * (lineNo - 1);

        }
    }

    /**
     * 报工点击事件2
     * @remarks 
     * @returns 
     */
    toolBarItemClick2(save, uuid): any {
        const nowtime = format(new Date(), 'yyyy-MM-dd HH:mm:ss')//获取当前时间
        const planDate = this.frameContext.bindingData['momDispatchOrderDetail']['momDispatchOrderDetail_planDate']//获取计划开始时间
        const planEndDate = this.frameContext.bindingData['momDispatchOrderDetail']['momDispatchOrderDetail_planEndDate']//获取计划结束时间
        const planState = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).selectedRow.data.reportStatus//派工单明细数据状态 2：已完工
        const momCompletedQuantNo = Number(this.frameContext.bindingData['momCompletedQuantNo']) //完工数量也就是本次报工数量

        if (planDate > nowtime) {
            return this.messageService.info("报工时间早于计划开始时间,不能报工!");
        }
        if (planEndDate < nowtime) {
            return this.messageService.info("报工时间超过要求报工时间,不能报工!");
        }
        if (momCompletedQuantNo <= 0) {
            return this.messageService.info("完工数量小于等于0,报工无效!");
        }
        //派工明细表当前行选中的数据信息
        var selectInfo = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])._selectedRow.data
        // //console.log("当前行选中的全部数据信息", selectInfo)
        const dispatchNumber = Number(selectInfo.dispatchNumber)//计划数量(需求数量)
        const reportQty = Number(selectInfo.reportQty)//已报工数量
        // //console.log("计划数量//已报工数量//卡片本次完工数量", dispatchNumber, reportQty, momCompletedQuantNo)
        //验证当前派工单明细，需求数量-报工数量-完工数量≥0，如果为假，不允许报工，且给出页面提示信息“完工数量填写错误，请核对数量信息”；
        // //console.log(planState + "planState==================================================================")
        if (planState === 'YWG') {
            return this.messageService.info("已完工，不可再次报工!");
        }
        if (dispatchNumber - reportQty - momCompletedQuantNo < 0) {
            return this.messageService.info(`本次可报完工数量为：计划数量-报工数量=${Number(this.frameContext.uiState['dispatchNumber'])-Number(this.frameContext.uiState['reportQty'])},请核对完工数量信息!`);
        }

        const dgmomhqybzbgdmxs = this['context'].frameContext.bindingData.list.toJSON()[0].dgmomhqybzbgdmxs//获取子表数据
        //console.log(216, dgmomhqybzbgdmxs)
        //如果删除了子表的所有数据就把卡片的完工数量清空
        if (dgmomhqybzbgdmxs.length < 1) {
            this.frameContext.bindingData['momCompletedQuantNo'] = 0;
            return this.messageService.info("请检查完工数量!");
        }

        //子表的完工数量和小于等于卡片完工数量

        //浮点数相加精度问题
        function add(arg1, arg2) {

            var r1, r2, m;

            try { r1 = arg1.toString().split(".")[1].length } catch (e) { r1 = 0 }

            try { r2 = arg2.toString().split(".")[1].length } catch (e) { r2 = 0 }

            m = Math.pow(10, Math.max(r1, r2))

            return (arg1 * m + arg2 * m) / m

        };
        //子表行的完工数量和
        var tablearrsum = this.frameContext.bindingData['dgmomhqybzbgdmxs'].innerList._tail.array.map
            (a => {
                if (a.momCompletedQuantNo != Number(a.momCompletedQuantNo)) {
                    return this.messageService.error("完工数量为数值类型!")
                } else {
                    return Number(a.momCompletedQuantNo)
                }
            }).reduce(function (prev, cur) {
                return add(prev, cur)
            }, 0)

        if (tablearrsum > momCompletedQuantNo) {
            return this.messageService.info("子表完工数量和大于总完工数量!");
        }

        var arr = this.frameContext.bindingData['dgmomhqybzbgdmxs'].innerList._tail.array;
        var momUserNameitem = arr.some(val => { return val.momUserName == '' })
        // //console.log("momUserNameitem", momUserNameitem)
        if (dgmomhqybzbgdmxs.length == 0 || momUserNameitem == true) {//判断子表和报工人是否为空
            return this.messageService.info("子表数据或者报工人不能为空!");
        }

        //调用系统保存方法
        this.commandService.execute(save).subscribe(() => {
            const repository = this.frameContext.repository as BefRepository<any>;
            const requestInfo = repository.restService.buildRequestInfo();
            //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
            const actionUri = 'updatatabledata';
            const body = {
                uuid: uuid,
                requestInfo: requestInfo
            }
            const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
            action$.subscribe(() => {
                this.frameContext.repository.updateById(uuid).subscribe(() => {
                    this.messageService.info("报工成功!");
                    this.commandService.execute("rootviewmodelClose1");
                    //刷新列表
                    this.commandService.execute("rootviewmodelrefresh1", "root-component")
                })
            })
        });

    }
    /**
      * 子表批量新增数据
      * @remarks 
      * @returns 
      */
    userAdd() {
        //弹窗通过组件通讯赋值数组给了本页面的变量
        var userInfo = this.frameContext.appContext.frameContextManager.getFrameContextById("HqyReportWindow-cjw8-component_hqyreportwindow_root-component").uiState['userdatahqy'];
        var employeeID = this.frameContext.bindingData["id"];//主表根id 卡片
        // //console.log("userInfo", userInfo)
        const _this = this;
        var defaultValues = [];
        const repository = this.frameContext.repository as BefRepository<any>;
        //遍历赋值子表
        userInfo.forEach(item => {
            // //console.log(269, item)
            let userName = item.momUserName;
            var user = {
                "momUserName": userName,
                "momEmployeeId": {
                    "momEmployeeId": item.momEmployeeID.momEmployeeID
                },
                "momTeamGroup": {
                    "momTeamGroup": item.parentID
                }
            }
            defaultValues.push(user);
        })
        return repository.batchAppendByPath("/" + employeeID + "/dgmomhqybzbgdmxs", defaultValues);
    }
}
