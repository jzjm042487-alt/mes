
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '刷题记录表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'taskNumber',
        name: "{{taskNumber_555edfe7_pbie}}",
        binding: 'taskNumber',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    taskNumber: FormControl;

    @NgFormControl({
        id: 'taskStatus',
        name: "{{taskStatus_d5fde77f_y45t}}",
        binding: 'taskStatus',
        updateOn: 'change',
        defaultI18nValue: '任务状态',
    })
    taskStatus: FormControl;

    @NgFormControl({
        id: 'stUser',
        name: "{{stUser_ecb49a81_99u8}}",
        binding: 'stUser',
        updateOn: 'blur',
        defaultI18nValue: '刷题人',
    })
    stUser: FormControl;

    @NgFormControl({
        id: 'startTime',
        name: "{{startTime_0b8751d1_9iha}}",
        binding: 'startTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '开始时间',
    })
    startTime: FormControl;

    @NgFormControl({
        id: 'endTime',
        name: "{{endTime_8bfa4710_sisv}}",
        binding: 'endTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '结束时间',
    })
    endTime: FormControl;

}