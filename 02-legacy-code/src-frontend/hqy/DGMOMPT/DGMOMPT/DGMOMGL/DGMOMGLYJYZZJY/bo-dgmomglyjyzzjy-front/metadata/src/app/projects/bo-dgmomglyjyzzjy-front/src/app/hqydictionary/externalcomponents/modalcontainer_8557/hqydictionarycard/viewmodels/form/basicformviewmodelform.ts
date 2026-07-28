
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '字典管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer8557hqydictionarycardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'dictionaryNumber_67e7a6b5_hysr',
        name: "{{modalcontainer_8557_hqydictionarycard_dictionaryNumber_67e7a6b5_hysr}}",
        binding: 'dictionaryNumber',
        updateOn: 'blur',
        defaultI18nValue: '字典编号',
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
    dictionaryNumber: FormControl;

    @NgFormControl({
        id: 'dictionaryName_220c5fe1_ha5j',
        name: "{{modalcontainer_8557_hqydictionarycard_dictionaryName_220c5fe1_ha5j}}",
        binding: 'dictionaryName',
        updateOn: 'blur',
        defaultI18nValue: '字典名称',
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
    dictionaryName: FormControl;

    @NgFormControl({
        id: 'dictionaryType_e112e81c_y485',
        name: "{{modalcontainer_8557_hqydictionarycard_dictionaryType_e112e81c_y485}}",
        binding: 'dictionaryType',
        updateOn: 'blur',
        defaultI18nValue: '字典类型',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dictionaryType: FormControl;

    @NgFormControl({
        id: 'dictionaryRemark_377d3b17_g36m',
        name: "{{modalcontainer_8557_hqydictionarycard_dictionaryRemark_377d3b17_g36m}}",
        binding: 'dictionaryRemark',
        updateOn: 'blur',
        defaultI18nValue: '备注',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    dictionaryRemark: FormControl;

    @NgFormControl({
        id: 'dictionaryStatus_2a3e6372_10cw',
        name: "{{modalcontainer_8557_hqydictionarycard_dictionaryStatus_2a3e6372_10cw}}",
        binding: 'dictionaryStatus',
        updateOn: 'change',
        defaultI18nValue: '字典状态',
    })
    dictionaryStatus: FormControl;

}