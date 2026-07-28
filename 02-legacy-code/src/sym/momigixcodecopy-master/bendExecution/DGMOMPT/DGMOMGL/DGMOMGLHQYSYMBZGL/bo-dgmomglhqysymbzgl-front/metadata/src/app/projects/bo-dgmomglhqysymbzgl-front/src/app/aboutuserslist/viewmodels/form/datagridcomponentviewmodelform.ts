
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '关联用户',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEmployeeID.momEmployeeID_Name',
        name: "{{momEmployeeID_MomEmployeeID_Name_4b068195_ean5}}",
        binding: 'momEmployeeID.momEmployeeID_Name',
        updateOn: 'blur',
        defaultI18nValue: '用户名称',
    })
    momEmployeeID_MomEmployeeID_Name: FormControl;

    @NgFormControl({
        id: 'momEmployeeID.momEmployeeID_Code',
        name: "{{momEmployeeID_MomEmployeeID_Code_5367c6de_q9vs}}",
        binding: 'momEmployeeID.momEmployeeID_Code',
        updateOn: 'blur',
        defaultI18nValue: '用户编号',
    })
    momEmployeeID_MomEmployeeID_Code: FormControl;

    @NgFormControl({
        id: 'momIsTeamLeader',
        name: "{{momIsTeamLeader_1f6a24ae_9yzc}}",
        binding: 'momIsTeamLeader',
        updateOn: 'change',
        defaultI18nValue: '是否班组长',
    })
    momIsTeamLeader: FormControl;

    @NgFormControl({
        id: 'momIsForman',
        name: "{{momIsForman_6699c903_t9gd}}",
        binding: 'momIsForman',
        updateOn: 'change',
        defaultI18nValue: '是否作业长',
    })
    momIsForman: FormControl;

}