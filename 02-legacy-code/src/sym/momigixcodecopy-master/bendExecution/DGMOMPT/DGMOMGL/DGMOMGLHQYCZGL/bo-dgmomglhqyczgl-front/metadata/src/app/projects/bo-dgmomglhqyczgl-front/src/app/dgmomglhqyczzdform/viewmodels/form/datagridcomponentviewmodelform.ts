
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '材质管理字典',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialPage',
        name: "{{momMaterialPage_87648769_lsc6}}",
        binding: 'momMaterialPage',
        updateOn: 'blur',
        defaultI18nValue: '材质分类',
    })
    momMaterialPage: FormControl;

}