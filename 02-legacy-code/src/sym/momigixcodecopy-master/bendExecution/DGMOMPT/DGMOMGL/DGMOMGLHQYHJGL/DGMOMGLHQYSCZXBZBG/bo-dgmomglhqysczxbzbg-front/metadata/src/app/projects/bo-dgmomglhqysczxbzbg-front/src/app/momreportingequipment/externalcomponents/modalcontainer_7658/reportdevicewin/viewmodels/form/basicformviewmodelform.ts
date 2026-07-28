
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
export class Modalcontainer7658reportdevicewinBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'productionLineInfo_ecbc306f_evym',
        name: "{{modalcontainer_7658_reportdevicewin_productionLineInfo_ecbc306f_evym}}",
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
        id: 'productionLineName_375c4167_hwiq',
        name: "{{modalcontainer_7658_reportdevicewin_productionLineName_375c4167_hwiq}}",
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
        id: 'executeProcess_48bf4863_9c5r',
        name: "{{modalcontainer_7658_reportdevicewin_executeProcess_48bf4863_9c5r}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_34ek',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_34ek}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_cmh4',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_cmh4}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_k3kf',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_k3kf}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_68hm',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_68hm}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_ufnq',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_ufnq}}",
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
        id: 'reportingEquipment_d0639be3_74zf',
        name: "{{modalcontainer_7658_reportdevicewin_reportingEquipment_d0639be3_74zf}}",
        binding: 'reportingEquipment',
        updateOn: 'blur',
        defaultI18nValue: '设备报工',
    })
    reportingEquipment: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_37sw',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_37sw}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_qty',
        updateOn: 'blur',
        defaultI18nValue: '计划数量',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_szny',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_szny}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_finishedNum',
        updateOn: 'blur',
        defaultI18nValue: '已报数量',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum: FormControl;

    @NgFormControl({
        id: 'productionLineId_fe15a0d6_m3n1',
        name: "{{modalcontainer_7658_reportdevicewin_productionLineId_fe15a0d6_m3n1}}",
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
        id: 'momCompletedQuantNo_142ffdd9_fzhb',
        name: "{{modalcontainer_7658_reportdevicewin_momCompletedQuantNo_142ffdd9_fzhb}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_viix',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_viix}}",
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
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_9b22c5b3_hqvo',
        name: "{{modalcontainer_7658_reportdevicewin_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_9b22c5b3_hqvo}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo',
        updateOn: 'blur',
        defaultI18nValue: '批次号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo: FormControl;

    @NgFormControl({
        id: 'momBinBarCode_f49fab7f_sybo',
        name: "{{modalcontainer_7658_reportdevicewin_momBinBarCode_f49fab7f_sybo}}",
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

}