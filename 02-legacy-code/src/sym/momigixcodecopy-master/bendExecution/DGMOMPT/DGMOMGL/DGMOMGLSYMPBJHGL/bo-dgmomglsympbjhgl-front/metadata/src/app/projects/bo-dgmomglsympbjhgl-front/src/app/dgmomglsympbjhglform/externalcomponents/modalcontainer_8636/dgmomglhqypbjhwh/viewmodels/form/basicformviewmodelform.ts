
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '排班计划',
    enableValidate: true
})

@Injectable()
export class Modalcontainer8636dgmomglhqypbjhwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momRosterName_e8180919_wi52',
        name: "{{modalcontainer_8636_dgmomglhqypbjhwh_momRosterName_e8180919_wi52}}",
        binding: 'momRosterName',
        updateOn: 'blur',
        defaultI18nValue: '排班名称',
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
    momRosterName: FormControl;

    @NgFormControl({
        id: 'momAffiliatedFactory_68912123_f5lz',
        name: "{{modalcontainer_8636_dgmomglhqypbjhwh_momAffiliatedFactory_68912123_f5lz}}",
        binding: 'momAffiliatedFactory',
        updateOn: 'blur',
        defaultI18nValue: '所属工厂',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAffiliatedFactory: FormControl;

    @NgFormControl({
        id: 'momNameSchedulingTeam_afbaa411_rjid',
        name: "{{modalcontainer_8636_dgmomglhqypbjhwh_momNameSchedulingTeam_afbaa411_rjid}}",
        binding: 'momNameSchedulingTeam',
        updateOn: 'blur',
        defaultI18nValue: '排班班组名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momNameSchedulingTeam: FormControl;

    @NgFormControl({
        id: 'momShiftScheduling_4356e077_wiy7',
        name: "{{modalcontainer_8636_dgmomglhqypbjhwh_momShiftScheduling_4356e077_wiy7}}",
        binding: 'momShiftScheduling',
        updateOn: 'blur',
        defaultI18nValue: '排班班次',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momShiftScheduling: FormControl;

}