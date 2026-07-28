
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
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momItemGrouping_53300497_p62r',
        name: "{{momItemGrouping_53300497_p62r}}",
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
        id: 'momNotes_e662eca7_qspt',
        name: "{{momNotes_e662eca7_qspt}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momGroupingType_884a7c2d_17zp',
        name: "{{momGroupingType_884a7c2d_17zp}}",
        binding: 'momGroupingType',
        updateOn: 'change',
        defaultI18nValue: '分组类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momGroupingType: FormControl;

}