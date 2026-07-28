
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组派工单报工',
    enableValidate: true
})

@Injectable()
export class Modalcontainer7725reportdeviceconBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_3b2h',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_3b2h}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_anuz',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_anuz}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_oe2q',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_oe2q}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_712v',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_712v}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber: FormControl;

    @NgFormControl({
        id: 'productionLineInfo_ecbc306f_cp03',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_productionLineInfo_ecbc306f_cp03}}",
        binding: 'productionLineInfo',
        updateOn: 'blur',
        defaultI18nValue: '产线信息',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    productionLineInfo: FormControl;

    @NgFormControl({
        id: 'productionLineName_375c4167_dp5h',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_productionLineName_375c4167_dp5h}}",
        binding: 'productionLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    productionLineName: FormControl;

    @NgFormControl({
        id: 'executeProcess_48bf4863_kz2t',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_executeProcess_48bf4863_kz2t}}",
        binding: 'executeProcess',
        updateOn: 'blur',
        defaultI18nValue: '执行工序',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    executeProcess: FormControl;

    @NgFormControl({
        id: 'reportingEquipment_d0639be3_524e',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_reportingEquipment_d0639be3_524e}}",
        binding: 'reportingEquipment',
        updateOn: 'blur',
        defaultI18nValue: '设备报工',
    })
    reportingEquipment: FormControl;

    @NgFormControl({
        id: 'productionLineId_fe15a0d6_jpn7',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_productionLineId_fe15a0d6_jpn7}}",
        binding: 'productionLineCode',
        updateOn: 'blur',
        defaultI18nValue: '产线编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    productionLineCode: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_79pm',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_79pm}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_finishedNum',
        updateOn: 'blur',
        defaultI18nValue: '已报数量',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_0ij7',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_0ij7}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_qty',
        updateOn: 'blur',
        defaultI18nValue: '计划数量',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_yscc',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_yscc}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_lfb6',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_lfb6}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_projectName',
        updateOn: 'blur',
        defaultI18nValue: '项目名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName: FormControl;

    @NgFormControl({
        id: 'momCompletedQuantNo_142ffdd9_8v1c',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momCompletedQuantNo_142ffdd9_8v1c}}",
        binding: 'momCompletedQuantNo',
        updateOn: 'blur',
        defaultI18nValue: '实际报工',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCompletedQuantNo: FormControl;

    @NgFormControl({
        id: 'momBinBarCode_f49fab7f_w4wn',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_momBinBarCode_f49fab7f_w4wn}}",
        binding: 'momBinBarCode',
        updateOn: 'blur',
        defaultI18nValue: '料箱条码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBinBarCode: FormControl;

    @NgFormControl({
        id: 'uuid_15839eb7_pmk6',
        name: "{{modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_uuid_15839eb7_pmk6}}",
        binding: 'uuid',
        updateOn: 'blur',
        defaultI18nValue: '数据标识',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    uuid: FormControl;

}