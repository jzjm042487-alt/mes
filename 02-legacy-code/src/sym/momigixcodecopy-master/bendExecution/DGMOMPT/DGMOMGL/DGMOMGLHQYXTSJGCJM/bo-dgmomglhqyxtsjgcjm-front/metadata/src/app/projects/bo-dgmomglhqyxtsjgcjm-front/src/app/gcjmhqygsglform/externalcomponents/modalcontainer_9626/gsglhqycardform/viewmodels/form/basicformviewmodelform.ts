
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '公司管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer9626gsglhqycardformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCompanyCode_1cfa60d8_0tcy',
        name: "{{modalcontainer_9626_gsglhqycardform_momCompanyCode_1cfa60d8_0tcy}}",
        binding: 'momCompanyCode',
        updateOn: 'blur',
        defaultI18nValue: '公司编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCompanyCode: FormControl;

    @NgFormControl({
        id: 'momCompanyName_c6c6d820_j6h7',
        name: "{{modalcontainer_9626_gsglhqycardform_momCompanyName_c6c6d820_j6h7}}",
        binding: 'momCompanyName',
        updateOn: 'blur',
        defaultI18nValue: '公司名称',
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
    momCompanyName: FormControl;

    @NgFormControl({
        id: 'momCompanyAddress_4ae0799e_hvdm',
        name: "{{modalcontainer_9626_gsglhqycardform_momCompanyAddress_4ae0799e_hvdm}}",
        binding: 'momCompanyAddress',
        updateOn: 'blur',
        defaultI18nValue: '公司地址',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCompanyAddress: FormControl;

    @NgFormControl({
        id: 'momCompanyTel_7165b056_c1sa',
        name: "{{modalcontainer_9626_gsglhqycardform_momCompanyTel_7165b056_c1sa}}",
        binding: 'momCompanyTel',
        updateOn: 'blur',
        defaultI18nValue: '公司电话',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCompanyTel: FormControl;

    @NgFormControl({
        id: 'momCompanyType_d4fd1f51_tphx',
        name: "{{modalcontainer_9626_gsglhqycardform_momCompanyType_d4fd1f51_tphx}}",
        binding: 'momCompanyType',
        updateOn: 'change',
        defaultI18nValue: '公司类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momCompanyType: FormControl;

}