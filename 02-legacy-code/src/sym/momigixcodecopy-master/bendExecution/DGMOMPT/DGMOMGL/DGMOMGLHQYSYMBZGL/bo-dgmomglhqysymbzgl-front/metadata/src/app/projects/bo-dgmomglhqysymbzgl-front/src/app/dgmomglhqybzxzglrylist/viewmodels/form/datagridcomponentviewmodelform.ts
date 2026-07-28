
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组小组管理人员',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Name',
        name: "{{momEmployeeId_MomEmployeeId_Name_3c2bbf30_of4f}}",
        binding: 'momEmployeeId.momEmployeeId_Name',
        updateOn: 'blur',
        defaultI18nValue: '用户名称',
    })
    momEmployeeId_MomEmployeeId_Name: FormControl;

    @NgFormControl({
        id: 'momPosition',
        name: "{{momPosition_0d645295_7nx8}}",
        binding: 'momPosition',
        updateOn: 'blur',
        defaultI18nValue: '用户岗位',
    })
    momPosition: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Code',
        name: "{{momEmployeeId_MomEmployeeId_Code_45cbe0d0_3bk5}}",
        binding: 'momEmployeeId.momEmployeeId_Code',
        updateOn: 'blur',
        defaultI18nValue: '用户编号',
    })
    momEmployeeId_MomEmployeeId_Code: FormControl;

}