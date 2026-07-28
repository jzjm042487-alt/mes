
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '车间维护子表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'standArdWH.standArdWH_MomProcessCode',
        name: "{{modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci}}",
        binding: 'standArdWH.standArdWH_MomProcessCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    standArdWH_StandArdWH_MomProcessCode: FormControl;

    @NgFormControl({
        id: 'standArdWH.standArdWH_MomProcessName',
        name: "{{modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03}}",
        binding: 'standArdWH.standArdWH_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    standArdWH_StandArdWH_MomProcessName: FormControl;

}