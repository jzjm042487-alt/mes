
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工时大工序',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'processesName_2e85594f_kau7',
        name: "{{processesName_2e85594f_kau7}}",
        binding: 'processesName',
        updateOn: 'blur',
        defaultI18nValue: '大工序名称',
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
    processesName: FormControl;

    @NgFormControl({
        id: 'workshop_Workshop_MomFactoryName_86ba7621_wew0',
        name: "{{workshop_Workshop_MomFactoryName_86ba7621_wew0}}",
        binding: 'workshop.workshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '车间',
    })
    workshop_Workshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momIsProBalance_5a81e906_scac',
        name: "{{momIsProBalance_5a81e906_scac}}",
        binding: 'momIsProBalance',
        updateOn: 'change',
        defaultI18nValue: '是否工序平衡',
    })
    momIsProBalance: FormControl;

}