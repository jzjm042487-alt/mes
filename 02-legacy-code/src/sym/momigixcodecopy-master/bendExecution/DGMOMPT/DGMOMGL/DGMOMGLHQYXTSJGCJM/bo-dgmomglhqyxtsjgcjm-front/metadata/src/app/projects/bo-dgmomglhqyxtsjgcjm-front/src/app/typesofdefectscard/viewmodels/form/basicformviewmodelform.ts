
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '缺陷种类维护',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'defectCode_a07b8ff9_zj9j',
        name: "{{defectCode_a07b8ff9_zj9j}}",
        binding: 'defectCode',
        updateOn: 'blur',
        defaultI18nValue: '缺陷代号',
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
    defectCode: FormControl;

    @NgFormControl({
        id: 'defectType_9dd91486_0lje',
        name: "{{defectType_9dd91486_0lje}}",
        binding: 'defectType',
        updateOn: 'blur',
        defaultI18nValue: '缺陷种类',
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
    defectType: FormControl;

}