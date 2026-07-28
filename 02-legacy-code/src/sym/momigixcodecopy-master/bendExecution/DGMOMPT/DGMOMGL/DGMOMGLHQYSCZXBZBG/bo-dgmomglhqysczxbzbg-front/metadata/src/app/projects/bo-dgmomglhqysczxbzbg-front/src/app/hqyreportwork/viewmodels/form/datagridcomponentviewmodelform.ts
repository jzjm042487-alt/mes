
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组派工单派工单详情',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_batchNo',
        name: "{{dispatchOrderId_dispatchOrderId_batchNo_3e4f7b56_wi2d}}",
        binding: 'dispatchOrderId.dispatchOrderId_batchNo',
        updateOn: 'blur',
        defaultI18nValue: '批次号',
    })
    dispatchOrderId_dispatchOrderId_batchNo: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_jobNumber',
        name: "{{dispatchOrderId_dispatchOrderId_jobNumber_b210b48a_3g3d}}",
        binding: 'dispatchOrderId.dispatchOrderId_jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    dispatchOrderId_dispatchOrderId_jobNumber: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',
        name: "{{dispatchOrderId_dispatchOrderId_partsDrawingNumber_e53da0be_8m9w}}",
        binding: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    dispatchOrderId_dispatchOrderId_partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',
        name: "{{dispatchOrderId_dispatchOrderId_componentDrawingNumber_14440eb6_fl3h}}",
        binding: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    dispatchOrderId_dispatchOrderId_componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_processName',
        name: "{{dispatchOrderId_dispatchOrderId_processName_25ae6020_fsoa}}",
        binding: 'dispatchOrderId.dispatchOrderId_processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    dispatchOrderId_dispatchOrderId_processName: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_processContent',
        name: "{{dispatchOrderId_dispatchOrderId_processContent_d51e185c_ki88}}",
        binding: 'dispatchOrderId.dispatchOrderId_processContent',
        updateOn: 'blur',
        defaultI18nValue: '工序内容',
    })
    dispatchOrderId_dispatchOrderId_processContent: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_processSerialNumber',
        name: "{{dispatchOrderId_dispatchOrderId_processSerialNumber_ad5042b2_eqhd}}",
        binding: 'dispatchOrderId.dispatchOrderId_processSerialNumber',
        updateOn: 'blur',
        defaultI18nValue: '工序序号',
    })
    dispatchOrderId_dispatchOrderId_processSerialNumber: FormControl;

    @NgFormControl({
        id: 'reportStatus',
        name: "{{reportStatus_97f6a857_r1hb}}",
        binding: 'reportStatus',
        updateOn: 'change',
        defaultI18nValue: '生产状态',
    })
    reportStatus: FormControl;

    @NgFormControl({
        id: 'wasteQty',
        name: "{{wasteQty_4415e37b_8l9o}}",
        binding: 'wasteQty',
        updateOn: 'blur',
        defaultI18nValue: '报废数量',
    })
    wasteQty: FormControl;

    @NgFormControl({
        id: 'materialSpecification.materialSpecification_MomSpecification',
        name: "{{materialSpecification_materialSpecification_MomSpecification_574f1226_8c3u}}",
        binding: 'materialSpecification.materialSpecification_MomSpecification',
        updateOn: 'blur',
        defaultI18nValue: '材质规格',
    })
    materialSpecification_materialSpecification_MomSpecification: FormControl;

    @NgFormControl({
        id: 'repairQuantity',
        name: "{{repairQuantity_ed66083e_xgii}}",
        binding: 'repairQuantity',
        updateOn: 'blur',
        defaultI18nValue: '返修数量',
    })
    repairQuantity: FormControl;

    @NgFormControl({
        id: 'planEndDate',
        name: "{{planEndDate_f62853e9_mjed}}",
        binding: 'planEndDate',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '计划完成时间',
    })
    planEndDate: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_projectName',
        name: "{{dispatchOrderId_dispatchOrderId_projectName_ac8cf42c_fab3}}",
        binding: 'dispatchOrderId.dispatchOrderId_projectName',
        updateOn: 'blur',
        defaultI18nValue: '项目名称',
    })
    dispatchOrderId_dispatchOrderId_projectName: FormControl;

    @NgFormControl({
        id: 'dispatchNumber',
        name: "{{dispatchNumber_7295982e_mck6}}",
        binding: 'dispatchNumber',
        updateOn: 'blur',
        defaultI18nValue: '计划数量',
    })
    dispatchNumber: FormControl;

    @NgFormControl({
        id: 'planDate',
        name: "{{planDate_4fd0d549_u6vq}}",
        binding: 'planDate',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '计划开始时间',
    })
    planDate: FormControl;

    @NgFormControl({
        id: 'teamId.teamId_MomTeamName',
        name: "{{teamId_teamId_MomTeamName_6ca7ee15_npm3}}",
        binding: 'teamId.teamId_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    teamId_teamId_MomTeamName: FormControl;

    @NgFormControl({
        id: 'reportQty',
        name: "{{reportQty_5b3a62dd_995h}}",
        binding: 'reportQty',
        updateOn: 'blur',
        defaultI18nValue: '报工数量',
    })
    reportQty: FormControl;

}