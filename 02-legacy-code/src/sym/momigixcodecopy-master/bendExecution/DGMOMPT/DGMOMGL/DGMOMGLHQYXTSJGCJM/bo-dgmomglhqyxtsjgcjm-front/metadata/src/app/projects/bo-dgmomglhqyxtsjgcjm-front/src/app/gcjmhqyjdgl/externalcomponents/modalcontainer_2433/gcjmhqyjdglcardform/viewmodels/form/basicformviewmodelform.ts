
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '基地管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2433gcjmhqyjdglcardformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momBaseCode_50863fc9_jvoi',
        name: "{{modalcontainer_2433_gcjmhqyjdglcardform_momBaseCode_50863fc9_jvoi}}",
        binding: 'momBaseCode',
        updateOn: 'blur',
        defaultI18nValue: '基地编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBaseCode: FormControl;

    @NgFormControl({
        id: 'momBaseName_292f54d2_pf77',
        name: "{{modalcontainer_2433_gcjmhqyjdglcardform_momBaseName_292f54d2_pf77}}",
        binding: 'momBaseName',
        updateOn: 'blur',
        defaultI18nValue: '基地名称',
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
    momBaseName: FormControl;

    @NgFormControl({
        id: 'momBaseAddress_0bcbbc6f_1izs',
        name: "{{modalcontainer_2433_gcjmhqyjdglcardform_momBaseAddress_0bcbbc6f_1izs}}",
        binding: 'momBaseAddress',
        updateOn: 'blur',
        defaultI18nValue: '基地地址',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBaseAddress: FormControl;

    @NgFormControl({
        id: 'associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s',
        name: "{{modalcontainer_2433_gcjmhqyjdglcardform_associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s}}",
        binding: 'associatedCompony.associatedCompony_MomCompanyName',
        updateOn: 'blur',
        defaultI18nValue: '所属公司',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    associatedCompony_AssociatedCompony_MomCompanyName: FormControl;

    @NgFormControl({
        id: 'momBaseLeader_MomBaseLeader_Name_545c1091_r32m',
        name: "{{modalcontainer_2433_gcjmhqyjdglcardform_momBaseLeader_MomBaseLeader_Name_545c1091_r32m}}",
        binding: 'momBaseLeader.momBaseLeader_Name',
        updateOn: 'blur',
        defaultI18nValue: '基地负责人',
    })
    momBaseLeader_MomBaseLeader_Name: FormControl;

}