
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '车间工序维护',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3991workprocessmaincardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'processCode_cde951ed_1jp8',
        name: "{{modalcontainer_3991_workprocessmaincard_processCode_cde951ed_1jp8}}",
        binding: 'processCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    processCode: FormControl;

    @NgFormControl({
        id: 'processName_a0cf206c_ikpx',
        name: "{{modalcontainer_3991_workprocessmaincard_processName_a0cf206c_ikpx}}",
        binding: 'processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    processName: FormControl;

    @NgFormControl({
        id: 'workHourMin_c4dea0da_ihz9',
        name: "{{modalcontainer_3991_workprocessmaincard_workHourMin_c4dea0da_ihz9}}",
        binding: 'workHourMin',
        updateOn: 'blur',
        defaultI18nValue: '工时公分',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    workHourMin: FormControl;

    @NgFormControl({
        id: 'workHourMincoefficient_02f8d6b1_qn3s',
        name: "{{modalcontainer_3991_workprocessmaincard_workHourMincoefficient_02f8d6b1_qn3s}}",
        binding: 'workHourMincoefficient',
        updateOn: 'blur',
        defaultI18nValue: '工时公分系数',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    workHourMincoefficient: FormControl;

}