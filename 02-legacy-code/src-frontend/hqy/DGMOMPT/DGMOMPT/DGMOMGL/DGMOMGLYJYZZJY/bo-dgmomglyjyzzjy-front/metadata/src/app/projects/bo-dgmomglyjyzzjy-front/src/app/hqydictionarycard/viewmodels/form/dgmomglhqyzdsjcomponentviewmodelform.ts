
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '字典数据',
    enableValidate: true
})

@Injectable()
export class DgmomglhqyzdsjComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'dictionaryCode',
        name: "{{dictionaryCode_7cc6d833_h99k}}",
        binding: 'dictionaryCode',
        updateOn: 'blur',
        defaultI18nValue: '字典编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dictionaryCode: FormControl;

    @NgFormControl({
        id: 'dictionaryTip',
        name: "{{dictionaryTip_df09d429_zxiq}}",
        binding: 'dictionaryTip',
        updateOn: 'blur',
        defaultI18nValue: '字典标签',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dictionaryTip: FormControl;

    @NgFormControl({
        id: 'dictionaryKey',
        name: "{{dictionaryKey_83a55aae_8f3w}}",
        binding: 'dictionaryKey',
        updateOn: 'blur',
        defaultI18nValue: '字典键值',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dictionaryKey: FormControl;

    @NgFormControl({
        id: 'dictionarySort',
        name: "{{dictionarySort_64f10594_yvcj}}",
        binding: 'dictionarySort',
        updateOn: 'blur',
        defaultI18nValue: '字典排序',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dictionarySort: FormControl;

}