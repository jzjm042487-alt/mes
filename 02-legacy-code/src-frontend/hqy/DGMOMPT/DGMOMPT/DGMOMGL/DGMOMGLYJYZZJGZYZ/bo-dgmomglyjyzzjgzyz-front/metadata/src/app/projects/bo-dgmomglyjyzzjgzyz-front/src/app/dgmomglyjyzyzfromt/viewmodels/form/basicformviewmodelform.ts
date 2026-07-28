
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '作业组管理',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momJobGroupCode_4f9e0ddc_w42k',
        name: "{{momJobGroupCode_4f9e0ddc_w42k}}",
        binding: 'momJobGroupCode',
        updateOn: 'blur',
        defaultI18nValue: '作业组编码',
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
    momJobGroupCode: FormControl;

    @NgFormControl({
        id: 'momJobGroupName_42353551_gla2',
        name: "{{momJobGroupName_42353551_gla2}}",
        binding: 'momJobGroupName',
        updateOn: 'blur',
        defaultI18nValue: '作业组名称',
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
    momJobGroupName: FormControl;

    @NgFormControl({
        id: 'momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x',
        name: "{{momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x}}",
        binding: 'momFactoryName.momFactoryName_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFactoryName_MomFactoryName_MomFactoryName: FormControl;

}