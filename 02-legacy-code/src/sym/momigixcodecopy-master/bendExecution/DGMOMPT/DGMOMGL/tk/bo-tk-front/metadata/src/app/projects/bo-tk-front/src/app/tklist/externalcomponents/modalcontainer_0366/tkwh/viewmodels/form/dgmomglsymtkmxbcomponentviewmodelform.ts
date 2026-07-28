
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '题库明细表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0366tkwhDgmomglsymtkmxbComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momOption',
        name: "{{modalcontainer_0366_tkwh_momOption_c3771d3c_3ysi}}",
        binding: 'momOption',
        updateOn: 'blur',
        defaultI18nValue: '选项',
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
    momOption: FormControl;

    @NgFormControl({
        id: 'correctAnswer',
        name: "{{modalcontainer_0366_tkwh_correctAnswer_75dbdc19_kt32}}",
        binding: 'correctAnswer',
        updateOn: 'blur',
        defaultI18nValue: '正确答案',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    correctAnswer: FormControl;

    @NgFormControl({
        id: 'analysis',
        name: "{{modalcontainer_0366_tkwh_analysis_f584f57a_ngxx}}",
        binding: 'analysis',
        updateOn: 'blur',
        defaultI18nValue: '解析',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    analysis: FormControl;

}