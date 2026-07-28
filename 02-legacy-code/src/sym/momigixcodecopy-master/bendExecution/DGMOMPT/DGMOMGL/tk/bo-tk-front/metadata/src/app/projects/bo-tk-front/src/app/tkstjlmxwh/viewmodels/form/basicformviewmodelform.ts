
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '刷题记录表',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'taskNumber_c901f2db_l7gc',
        name: "{{taskNumber_c901f2db_l7gc}}",
        binding: 'taskNumber',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    taskNumber: FormControl;

    @NgFormControl({
        id: 'taskStatus_ab95b8d2_wybw',
        name: "{{taskStatus_ab95b8d2_wybw}}",
        binding: 'taskStatus',
        updateOn: 'change',
        defaultI18nValue: '任务状态',
    })
    taskStatus: FormControl;

    @NgFormControl({
        id: 'stUser_51268be6_zwhs',
        name: "{{stUser_51268be6_zwhs}}",
        binding: 'stUser',
        updateOn: 'blur',
        defaultI18nValue: '刷题人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    stUser: FormControl;

    @NgFormControl({
        id: 'startTime_b7585700_n9ae',
        name: "{{startTime_b7585700_n9ae}}",
        binding: 'startTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '开始时间',
    })
    startTime: FormControl;

    @NgFormControl({
        id: 'endTime_5f2ef118_zwbl',
        name: "{{endTime_5f2ef118_zwbl}}",
        binding: 'endTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '结束时间',
    })
    endTime: FormControl;

}