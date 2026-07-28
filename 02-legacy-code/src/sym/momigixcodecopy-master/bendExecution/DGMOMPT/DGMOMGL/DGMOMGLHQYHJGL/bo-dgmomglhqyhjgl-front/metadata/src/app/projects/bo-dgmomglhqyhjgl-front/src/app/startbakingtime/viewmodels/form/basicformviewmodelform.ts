
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '库存明细',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momStartBakingTime_2b3780b7_affr',
        name: "{{momStartBakingTime_2b3780b7_affr}}",
        binding: 'momStartBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '开始烘焙时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momStartBakingTime: FormControl;

}