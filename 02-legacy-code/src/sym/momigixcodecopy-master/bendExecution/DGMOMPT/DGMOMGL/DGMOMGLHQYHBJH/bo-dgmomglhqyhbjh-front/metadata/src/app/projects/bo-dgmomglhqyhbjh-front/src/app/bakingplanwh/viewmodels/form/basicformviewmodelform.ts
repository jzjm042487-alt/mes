
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode_aeab7bcc_ild5',
        name: "{{momCode_aeab7bcc_ild5}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz',
        name: "{{momTeamGroup_MomTeamGroup_MomTeamName_1e0cd6f0_2gkz}}",
        binding: 'momTeamGroup.momTeamGroup_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    momTeamGroup_MomTeamGroup_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momTime_762361fe_dmg6',
        name: "{{momTime_762361fe_dmg6}}",
        binding: 'momTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momTime: FormControl;

    @NgFormControl({
        id: 'momNotes_0d03ab8c_g18s',
        name: "{{momNotes_0d03ab8c_g18s}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '单据备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momEmployeeID_MomEmployeeID_Name_55c2e024_fbva',
        name: "{{momEmployeeID_MomEmployeeID_Name_55c2e024_fbva}}",
        binding: 'momEmployeeID.momEmployeeID_Name',
        updateOn: 'blur',
        defaultI18nValue: '提报人',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momEmployeeID_MomEmployeeID_Name: FormControl;

    @NgFormControl({
        id: 'momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4',
        name: "{{momWareHouse_MomWareHouse_MomWarehouseName_4669f41f_2wx4}}",
        binding: 'momWareHouse.momWareHouse_MomWarehouseName',
        updateOn: 'blur',
        valueChanged: 'momWareHouseMomWareHouseMomWarehouseNameFieldValueChanged',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWareHouse_MomWareHouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momBakingStatus_75b1c2ea_qpbo',
        name: "{{momBakingStatus_75b1c2ea_qpbo}}",
        binding: 'momBakingStatus',
        updateOn: 'change',
        defaultI18nValue: '烘焙状态',
    })
    momBakingStatus: FormControl;

    @NgFormControl({
        id: 'momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo',
        name: "{{momClassesId_MomClassesId_MomClassesName_7311d3b0_03zo}}",
        binding: 'momClassesId.momClassesId_MomClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momClassesId_MomClassesId_MomClassesName: FormControl;

    @NgFormControl({
        id: 'momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm',
        name: "{{momTemplateId_MomTemplateId_MomTemplateName_c1fb29f9_k9rm}}",
        binding: 'momTemplateId.momTemplateId_MomTemplateName',
        updateOn: 'blur',
        valueChanged: 'momTemplateIdMomTemplateIdMomTemplateNameFieldValueChanged',
        defaultI18nValue: '模板名称',
    })
    momTemplateId_MomTemplateId_MomTemplateName: FormControl;

}