
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工时配置表',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_jobNumber',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_jobNumber_2679efc7_76pk}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatcherOrderId_MomDispatcherOrderId_jobNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_5940f75f_5x7t}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_processName',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_processName_249b50fd_qpcw}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatcherOrderId_MomDispatcherOrderId_processName: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_processNo',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_processNo_795fc190_xfu0}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_processNo',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatcherOrderId_MomDispatcherOrderId_processNo: FormControl;

    @NgFormControl({
        id: 'momCodeNumber',
        name: "{{momCodeNumber_8fcf7df8_szyp}}",
        binding: 'momCodeNumber',
        updateOn: 'blur',
        defaultI18nValue: '流程号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCodeNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_2c5a006e_mshz}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momOriginalWorkHours',
        name: "{{momOriginalWorkHours_1f768632_02ml}}",
        binding: 'momOriginalWorkHours',
        updateOn: 'blur',
        defaultI18nValue: '原始工时',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momOriginalWorkHours: FormControl;

    @NgFormControl({
        id: 'momActualHour',
        name: "{{momActualHour_64228e68_uc47}}",
        binding: 'momActualHour',
        updateOn: 'blur',
        defaultI18nValue: '调整工时',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momActualHour: FormControl;

    @NgFormControl({
        id: 'momAuditStatus',
        name: "{{momAuditStatus_ada282aa_srkg}}",
        binding: 'momAuditStatus',
        updateOn: 'change',
        defaultI18nValue: '审核状态',
    })
    momAuditStatus: FormControl;

    @NgFormControl({
        id: 'momAdjuster.momAdjuster_Name',
        name: "{{momAdjuster_MomAdjuster_Name_907624cd_x8il}}",
        binding: 'momAdjuster.momAdjuster_Name',
        updateOn: 'blur',
        defaultI18nValue: '调整人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momAdjuster_MomAdjuster_Name: FormControl;

    @NgFormControl({
        id: 'momAdjustTime',
        name: "{{momAdjustTime_61592c71_6x6o}}",
        binding: 'momAdjustTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '调整时间',
    })
    momAdjustTime: FormControl;

    @NgFormControl({
        id: 'momAuditUser.momAuditUser_Name',
        name: "{{momAuditUser_MomAuditUser_Name_faea4135_fevw}}",
        binding: 'momAuditUser.momAuditUser_Name',
        updateOn: 'blur',
        defaultI18nValue: '审核人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momAuditUser_MomAuditUser_Name: FormControl;

    @NgFormControl({
        id: 'momAuditTime',
        name: "{{momAuditTime_0934551c_hzzd}}",
        binding: 'momAuditTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '审核时间',
    })
    momAuditTime: FormControl;

}