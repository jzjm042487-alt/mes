
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '问题清单反馈表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momProblemNumber',
        name: "{{momProblemNumber_7a9969ff_ah24}}",
        binding: 'momProblemNumber',
        updateOn: 'blur',
        defaultI18nValue: '问题清单号',
    })
    momProblemNumber: FormControl;

    @NgFormControl({
        id: 'momPartNumber',
        name: "{{momPartNumber_ca0d805d_ak6g}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'momQuestion',
        name: "{{momQuestion_76eb9b6d_sfda}}",
        binding: 'momQuestion',
        updateOn: 'blur',
        defaultI18nValue: '问题',
    })
    momQuestion: FormControl;

    @NgFormControl({
        id: 'momDescription',
        name: "{{momDescription_b1ff3411_g5vy}}",
        binding: 'momDescription',
        updateOn: 'blur',
        defaultI18nValue: '问题描述',
    })
    momDescription: FormControl;

    @NgFormControl({
        id: 'suggestedHandMethod',
        name: "{{suggestedHandMethod_130a651f_hu5f}}",
        binding: 'suggestedHandMethod',
        updateOn: 'blur',
        defaultI18nValue: '建议处理方式',
    })
    suggestedHandMethod: FormControl;

    @NgFormControl({
        id: 'proposeWorkshop',
        name: "{{proposeWorkshop_f0a6b19c_3m3t}}",
        binding: 'proposeWorkshop',
        updateOn: 'blur',
        defaultI18nValue: '提出车间',
    })
    proposeWorkshop: FormControl;

    @NgFormControl({
        id: 'proposer',
        name: "{{proposer_4558557d_gfg6}}",
        binding: 'proposer',
        updateOn: 'blur',
        defaultI18nValue: '提出人',
    })
    proposer: FormControl;

    @NgFormControl({
        id: 'proposeTime',
        name: "{{proposeTime_5efa5cc6_lf5t}}",
        binding: 'proposeTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '提出时间',
    })
    proposeTime: FormControl;

    @NgFormControl({
        id: 'processingStatus',
        name: "{{processingStatus_1a7ff187_q2vv}}",
        binding: 'processingStatus',
        updateOn: 'change',
        defaultI18nValue: '处理状态',
    })
    processingStatus: FormControl;

    @NgFormControl({
        id: 'synStatus',
        name: "{{synStatus_54a02a61_hg9a}}",
        binding: 'synStatus',
        updateOn: 'change',
        defaultI18nValue: '同步状态',
    })
    synStatus: FormControl;

    @NgFormControl({
        id: 'designers',
        name: "{{designers_5c3a7abb_jckm}}",
        binding: 'designers',
        updateOn: 'blur',
        defaultI18nValue: '设计人员',
    })
    designers: FormControl;

    @NgFormControl({
        id: 'designDate',
        name: "{{designDate_da539a2d_fkje}}",
        binding: 'designDate',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '设计日期',
    })
    designDate: FormControl;

    @NgFormControl({
        id: 'processingTime',
        name: "{{processingTime_170fbc77_3tps}}",
        binding: 'processingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '处理时间',
    })
    processingTime: FormControl;

    @NgFormControl({
        id: 'handlingSuggestions',
        name: "{{handlingSuggestions_d8ebc745_461b}}",
        binding: 'handlingSuggestions',
        updateOn: 'change',
        defaultI18nValue: '处理意见',
    })
    handlingSuggestions: FormControl;

    @NgFormControl({
        id: 'handlingNotes',
        name: "{{handlingNotes_de7fa815_jl48}}",
        binding: 'handlingNotes',
        updateOn: 'blur',
        defaultI18nValue: '处理备注',
    })
    handlingNotes: FormControl;

    @NgFormControl({
        id: 'failureReason',
        name: "{{failureReason_be1dba6e_fnal}}",
        binding: 'failureReason',
        updateOn: 'blur',
        defaultI18nValue: '同步失败原因',
    })
    failureReason: FormControl;

    @NgFormControl({
        id: 'processingResults',
        name: "{{processingResults_a45e27f0_rtgm}}",
        binding: 'processingResults',
        updateOn: 'blur',
        defaultI18nValue: '处理结果',
    })
    processingResults: FormControl;

    @NgFormControl({
        id: 'changeOrderNumber',
        name: "{{changeOrderNumber_9ebfe09e_9kye}}",
        binding: 'changeOrderNumber',
        updateOn: 'blur',
        defaultI18nValue: '更改单号',
    })
    changeOrderNumber: FormControl;

    @NgFormControl({
        id: 'partName',
        name: "{{partName_f25e4959_ubdt}}",
        binding: 'partName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    partName: FormControl;

    @NgFormControl({
        id: 'department',
        name: "{{department_665c75cb_cmgw}}",
        binding: 'department',
        updateOn: 'blur',
        defaultI18nValue: '责任部门',
    })
    department: FormControl;

    @NgFormControl({
        id: 'personResponsible',
        name: "{{personResponsible_4f9d00bd_u668}}",
        binding: 'personResponsible',
        updateOn: 'blur',
        defaultI18nValue: '责任人',
    })
    personResponsible: FormControl;

}