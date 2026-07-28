
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '项次分组',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momItemGrouping',
        name: "{{momItemGrouping_b104fe1f_hqlu}}",
        binding: 'momItemGrouping',
        updateOn: 'blur',
        defaultI18nValue: '项次分组',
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
    momItemGrouping: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_89ce2a8a_l88p}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

}