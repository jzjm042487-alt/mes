
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工时配置表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_jobNumber',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_jobNumber_ad0e85d3_6wat}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momDispatcherOrderId_MomDispatcherOrderId_jobNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber_63d339cf_r0lr}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momDispatcherOrderId_MomDispatcherOrderId_partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_processName',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_processName_eed4238b_7ml4}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    momDispatcherOrderId_MomDispatcherOrderId_processName: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_processNo',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_processNo_549133d3_ttor}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_processNo',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
    })
    momDispatcherOrderId_MomDispatcherOrderId_processNo: FormControl;

    @NgFormControl({
        id: 'momOriginalWorkHours',
        name: "{{momOriginalWorkHours_f25fb2fb_cj3b}}",
        binding: 'momOriginalWorkHours',
        updateOn: 'blur',
        defaultI18nValue: '原始工时',
    })
    momOriginalWorkHours: FormControl;

    @NgFormControl({
        id: 'momActualHour',
        name: "{{momActualHour_d64dff96_gsh4}}",
        binding: 'momActualHour',
        updateOn: 'blur',
        defaultI18nValue: '调整工时',
    })
    momActualHour: FormControl;

    @NgFormControl({
        id: 'momAuditStatus',
        name: "{{momAuditStatus_6e16b968_twhv}}",
        binding: 'momAuditStatus',
        updateOn: 'change',
        defaultI18nValue: '审核状态',
    })
    momAuditStatus: FormControl;

    @NgFormControl({
        id: 'momAuditUser.momAuditUser_Name',
        name: "{{momAuditUser_MomAuditUser_Name_d3deeec7_5uie}}",
        binding: 'momAuditUser.momAuditUser_Name',
        updateOn: 'blur',
        defaultI18nValue: '审核人',
    })
    momAuditUser_MomAuditUser_Name: FormControl;

    @NgFormControl({
        id: 'momAdjuster.momAdjuster_Name',
        name: "{{momAdjuster_MomAdjuster_Name_100b6506_54yn}}",
        binding: 'momAdjuster.momAdjuster_Name',
        updateOn: 'blur',
        defaultI18nValue: '调整人',
    })
    momAdjuster_MomAdjuster_Name: FormControl;

    @NgFormControl({
        id: 'momAdjustTime',
        name: "{{momAdjustTime_7e6d52ae_cnue}}",
        binding: 'momAdjustTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '调整时间',
    })
    momAdjustTime: FormControl;

    @NgFormControl({
        id: 'momCodeNumber',
        name: "{{momCodeNumber_30939dac_sykf}}",
        binding: 'momCodeNumber',
        updateOn: 'blur',
        defaultI18nValue: '流程号',
    })
    momCodeNumber: FormControl;

    @NgFormControl({
        id: 'momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber',
        name: "{{momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber_128c886c_kptn}}",
        binding: 'momDispatcherOrderId.momDispatcherOrderId_componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momDispatcherOrderId_MomDispatcherOrderId_componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momAuditTime',
        name: "{{momAuditTime_ad5d78e3_cr21}}",
        binding: 'momAuditTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '审核时间',
    })
    momAuditTime: FormControl;

}