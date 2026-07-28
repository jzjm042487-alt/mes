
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
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEmployeeID.momEmployeeID_Name',
        name: "{{momEmployeeID_MomEmployeeID_Name_195bb48a_w7ew}}",
        binding: 'momEmployeeID.momEmployeeID_Name',
        updateOn: 'blur',
        defaultI18nValue: '用户名称',
    })
    momEmployeeID_MomEmployeeID_Name: FormControl;

    @NgFormControl({
        id: 'momEmployeeID.momEmployeeID_Code',
        name: "{{momEmployeeID_MomEmployeeID_Code_9504f2f6_1x7l}}",
        binding: 'momEmployeeID.momEmployeeID_Code',
        updateOn: 'blur',
        defaultI18nValue: '用户编号',
    })
    momEmployeeID_MomEmployeeID_Code: FormControl;

    @NgFormControl({
        id: 'momPostName',
        name: "{{momPostName_8164136d_8klv}}",
        binding: 'momPostName',
        updateOn: 'blur',
        defaultI18nValue: '岗位名称',
    })
    momPostName: FormControl;

}