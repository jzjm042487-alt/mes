
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组小组管理',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momGroupName',
        name: "{{momGroupName_47b969f7_g3ns}}",
        binding: 'momGroupName',
        updateOn: 'blur',
        defaultI18nValue: '小组名称',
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
    momGroupName: FormControl;

    @NgFormControl({
        id: 'momTeamGroupId.momTeamGroupId_MomTeamName',
        name: "{{momTeamGroupId_MomTeamGroupId_MomTeamName_783f721d_mufp}}",
        binding: 'momTeamGroupId.momTeamGroupId_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momTeamGroupId_MomTeamGroupId_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_bd7d990d_x1zz}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_bd7d990d_4etj}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_bd7d990d_c7vk}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_bd7d990d_mlok}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momIsDefaultTeam',
        name: "{{momIsDefaultTeam_53efe74c_3vvd}}",
        binding: 'momIsDefaultTeam',
        updateOn: 'change',
        defaultI18nValue: '是否为默认小组',
    })
    momIsDefaultTeam: FormControl;

}