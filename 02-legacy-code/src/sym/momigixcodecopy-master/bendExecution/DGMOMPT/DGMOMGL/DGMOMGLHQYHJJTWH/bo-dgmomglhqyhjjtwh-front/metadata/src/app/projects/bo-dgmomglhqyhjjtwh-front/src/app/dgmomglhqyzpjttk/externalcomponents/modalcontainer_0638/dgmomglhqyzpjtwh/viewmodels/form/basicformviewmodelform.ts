
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '装配简图',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'diagramName_34a38957_2wmj',
        name: "{{modalcontainer_0638_dgmomglhqyzpjtwh_diagramName_34a38957_2wmj}}",
        binding: 'diagramName',
        updateOn: 'blur',
        defaultI18nValue: '简图名称',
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
    diagramName: FormControl;

    @NgFormControl({
        id: 'diagramCode_34040576_nsbs',
        name: "{{modalcontainer_0638_dgmomglhqyzpjtwh_diagramCode_34040576_nsbs}}",
        binding: 'diagramCode',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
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
    diagramCode: FormControl;

}