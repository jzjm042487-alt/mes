
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工厂管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momFactoryCode_3c4fce08_1n42',
        name: "{{modalcontainer_9345_gcjmsymgcglwhform_momFactoryCode_3c4fce08_1n42}}",
        binding: 'momFactoryCode',
        updateOn: 'blur',
        defaultI18nValue: '工厂编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFactoryCode: FormControl;

    @NgFormControl({
        id: 'momFactoryName_c306b650_y533',
        name: "{{modalcontainer_9345_gcjmsymgcglwhform_momFactoryName_c306b650_y533}}",
        binding: 'momFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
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
    momFactoryName: FormControl;

    @NgFormControl({
        id: 'momFactoryShortName_2d4f190b_eshj',
        name: "{{modalcontainer_9345_gcjmsymgcglwhform_momFactoryShortName_2d4f190b_eshj}}",
        binding: 'momFactoryShortName',
        updateOn: 'blur',
        defaultI18nValue: '工厂短名',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFactoryShortName: FormControl;

    @NgFormControl({
        id: 'momFactoryType_53fc1b37_pvfm',
        name: "{{modalcontainer_9345_gcjmsymgcglwhform_momFactoryType_53fc1b37_pvfm}}",
        binding: 'momFactoryType',
        updateOn: 'blur',
        defaultI18nValue: '工厂类型',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFactoryType: FormControl;

    @NgFormControl({
        id: 'momFactoryAddress_ea7ef11e_zesm',
        name: "{{modalcontainer_9345_gcjmsymgcglwhform_momFactoryAddress_ea7ef11e_zesm}}",
        binding: 'momFactoryAddress',
        updateOn: 'blur',
        defaultI18nValue: '工厂地址',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFactoryAddress: FormControl;

    @NgFormControl({
        id: 'associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9',
        name: "{{modalcontainer_9345_gcjmsymgcglwhform_associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9}}",
        binding: 'associatedArea.associatedArea_MomBaseName',
        updateOn: 'blur',
        defaultI18nValue: '所属基地',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    associatedArea_AssociatedArea_MomBaseName: FormControl;

}