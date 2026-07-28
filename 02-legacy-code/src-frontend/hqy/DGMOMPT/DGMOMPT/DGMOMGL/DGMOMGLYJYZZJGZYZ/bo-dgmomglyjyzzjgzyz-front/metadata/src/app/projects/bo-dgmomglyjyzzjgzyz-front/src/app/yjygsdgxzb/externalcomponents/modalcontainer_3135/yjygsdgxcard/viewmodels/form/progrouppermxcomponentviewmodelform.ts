
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '大工序班组分配比例表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'teamGroup.teamGroup_MomTeamName',
        name: "{{modalcontainer_3135_yjygsdgxcard_teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh}}",
        binding: 'teamGroup.teamGroup_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    teamGroup_TeamGroup_MomTeamName: FormControl;

    @NgFormControl({
        id: 'distributionRatio',
        name: "{{modalcontainer_3135_yjygsdgxcard_distributionRatio_ce0c1fd1_ulni}}",
        binding: 'distributionRatio',
        updateOn: 'blur',
        defaultI18nValue: '分配比例',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    distributionRatio: FormControl;

}