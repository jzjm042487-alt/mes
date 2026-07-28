
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组报工单明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCompletedQuantNo',
        name: "{{modalcontainer_6964_hqyreportwindow_momCompletedQuantNo_d5c0b292_4h9a}}",
        binding: 'momCompletedQuantNo',
        updateOn: 'blur',
        valueChanged: 'dgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1',
        defaultI18nValue: '完工数量',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCompletedQuantNo: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Name',
        name: "{{modalcontainer_6964_hqyreportwindow_momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v}}",
        binding: 'momEmployeeId.momEmployeeId_Name',
        updateOn: 'blur',
        defaultI18nValue: '报工人',
    })
    momEmployeeId_MomEmployeeId_Name: FormControl;

    @NgFormControl({
        id: 'momTeamGroup.momTeamGroup_MomTeamName',
        name: "{{modalcontainer_6964_hqyreportwindow_momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2}}",
        binding: 'momTeamGroup.momTeamGroup_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    momTeamGroup_MomTeamGroup_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momUserName',
        name: "{{modalcontainer_6964_hqyreportwindow_momUserName_a8653d76_0gmf}}",
        binding: 'momUserName',
        updateOn: 'blur',
        defaultI18nValue: '报工人',
    })
    momUserName: FormControl;

}