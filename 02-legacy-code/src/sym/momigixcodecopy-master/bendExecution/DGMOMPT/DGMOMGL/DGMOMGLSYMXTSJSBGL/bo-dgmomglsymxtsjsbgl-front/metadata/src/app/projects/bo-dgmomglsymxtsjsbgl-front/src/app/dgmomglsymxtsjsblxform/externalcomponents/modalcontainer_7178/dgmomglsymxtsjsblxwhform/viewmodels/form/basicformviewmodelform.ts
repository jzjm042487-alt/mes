
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备类型',
    enableValidate: true
})

@Injectable()
export class Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCategoryCode_149f1904_9x7b',
        name: "{{modalcontainer_7178_dgmomglsymxtsjsblxwhform_momCategoryCode_149f1904_9x7b}}",
        binding: 'momCategoryCode',
        updateOn: 'blur',
        defaultI18nValue: '类别编码',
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
    momCategoryCode: FormControl;

    @NgFormControl({
        id: 'momCategoryName_0c5cd30d_e8c5',
        name: "{{modalcontainer_7178_dgmomglsymxtsjsblxwhform_momCategoryName_0c5cd30d_e8c5}}",
        binding: 'momCategoryName',
        updateOn: 'blur',
        defaultI18nValue: '类别名称',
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
    momCategoryName: FormControl;

    @NgFormControl({
        id: 'momRemarks_72094f17_4m5c',
        name: "{{modalcontainer_7178_dgmomglsymxtsjsblxwhform_momRemarks_72094f17_4m5c}}",
        binding: 'momRemarks',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momRemarks: FormControl;

    @NgFormControl({
        id: 'momFactory_89588ad3_ntno',
        name: "{{modalcontainer_7178_dgmomglsymxtsjsblxwhform_momFactory_89588ad3_ntno}}",
        binding: 'momFactory',
        updateOn: 'blur',
        defaultI18nValue: '工厂',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFactory: FormControl;

}