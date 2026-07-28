
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '弯管简图维护',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1469dgmomglhqywgjtcardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'mombendCode_d847f02b_lvfp',
        name: "{{modalcontainer_1469_dgmomglhqywgjtcard_mombendCode_d847f02b_lvfp}}",
        binding: 'mombendCode',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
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
    mombendCode: FormControl;

    @NgFormControl({
        id: 'mombendName_fc3e0b33_asok',
        name: "{{modalcontainer_1469_dgmomglhqywgjtcard_mombendName_fc3e0b33_asok}}",
        binding: 'mombendName',
        updateOn: 'blur',
        defaultI18nValue: '简图名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    mombendName: FormControl;

    @NgFormControl({
        id: 'momTemplateValue_2d4bfc71_kknd',
        name: "{{modalcontainer_1469_dgmomglhqywgjtcard_momTemplateValue_2d4bfc71_kknd}}",
        binding: 'momTemplateValue',
        updateOn: 'change',
        defaultI18nValue: '模板取值',
    })
    momTemplateValue: FormControl;

}