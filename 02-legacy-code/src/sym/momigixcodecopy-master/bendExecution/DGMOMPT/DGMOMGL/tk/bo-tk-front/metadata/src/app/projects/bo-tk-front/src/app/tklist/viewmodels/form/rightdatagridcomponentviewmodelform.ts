
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '题库明细表',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momOption',
        name: "{{momOption_5ab7f24a_rjaq}}",
        binding: 'momOption',
        updateOn: 'blur',
        defaultI18nValue: '选项',
    })
    momOption: FormControl;

    @NgFormControl({
        id: 'correctAnswer',
        name: "{{correctAnswer_a0c70676_6sba}}",
        binding: 'correctAnswer',
        updateOn: 'blur',
        defaultI18nValue: '正确答案',
    })
    correctAnswer: FormControl;

    @NgFormControl({
        id: 'analysis',
        name: "{{analysis_90ac016b_o8d3}}",
        binding: 'analysis',
        updateOn: 'blur',
        defaultI18nValue: '解析',
    })
    analysis: FormControl;

}