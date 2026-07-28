
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '基地管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momBaseCode',
        name: "{{momBaseCode_61a36607_8h0k}}",
        binding: 'momBaseCode',
        updateOn: 'blur',
        defaultI18nValue: '基地编码',
    })
    momBaseCode: FormControl;

    @NgFormControl({
        id: 'momBaseName',
        name: "{{momBaseName_8e4cbad6_q2cs}}",
        binding: 'momBaseName',
        updateOn: 'blur',
        defaultI18nValue: '基地名称',
    })
    momBaseName: FormControl;

    @NgFormControl({
        id: 'momBaseAddress',
        name: "{{momBaseAddress_1043e673_hxae}}",
        binding: 'momBaseAddress',
        updateOn: 'blur',
        defaultI18nValue: '基地地址',
    })
    momBaseAddress: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_a1aa2a1c_sam8}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_a1aa2a1c_g8b0}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_a1aa2a1c_yaz9}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_a1aa2a1c_0dx5}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'associatedCompony.associatedCompony_MomCompanyName',
        name: "{{associatedCompony_AssociatedCompony_MomCompanyName_16996d97_xyr7}}",
        binding: 'associatedCompony.associatedCompony_MomCompanyName',
        updateOn: 'blur',
        defaultI18nValue: '所属公司',
    })
    associatedCompony_AssociatedCompony_MomCompanyName: FormControl;

    @NgFormControl({
        id: 'momBaseLeader.momBaseLeader_Name',
        name: "{{momBaseLeader_MomBaseLeader_Name_39a7222e_b3h6}}",
        binding: 'momBaseLeader.momBaseLeader_Name',
        updateOn: 'blur',
        defaultI18nValue: '基地负责人',
    })
    momBaseLeader_MomBaseLeader_Name: FormControl;

}