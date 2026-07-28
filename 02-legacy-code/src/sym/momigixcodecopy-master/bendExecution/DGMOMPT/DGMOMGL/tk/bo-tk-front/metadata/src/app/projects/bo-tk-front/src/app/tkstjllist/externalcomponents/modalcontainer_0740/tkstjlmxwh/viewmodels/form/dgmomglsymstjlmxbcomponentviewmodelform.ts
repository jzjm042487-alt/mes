
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '刷题记录明细表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0740tkstjlmxwhDgmomglsymstjlmxbComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'bcChooseAnswer',
        name: "{{modalcontainer_0740_tkstjlmxwh_bcChooseAnswer_0bcc7345_ocl5}}",
        binding: 'bcChooseAnswer',
        updateOn: 'blur',
        defaultI18nValue: '本次答案',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    bcChooseAnswer: FormControl;

    @NgFormControl({
        id: 'stNumber',
        name: "{{modalcontainer_0740_tkstjlmxwh_stNumber_bec6fda7_yezi}}",
        binding: 'stNumber',
        updateOn: 'blur',
        defaultI18nValue: '刷题次数',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    stNumber: FormControl;

    @NgFormControl({
        id: 'isCorrect',
        name: "{{modalcontainer_0740_tkstjlmxwh_isCorrect_5963aed0_wkzc}}",
        binding: 'isCorrect',
        updateOn: 'change',
        defaultI18nValue: '是否正确',
    })
    isCorrect: FormControl;

    @NgFormControl({
        id: 'tkChildId.tkChildId',
        name: "{{modalcontainer_0740_tkstjlmxwh_tkChildId_9bfda0fb_ybat}}",
        binding: 'tkChildId.tkChildId',
        updateOn: 'blur',
        defaultI18nValue: '题库子表Id',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    tkChildId: FormControl;

    @NgFormControl({
        id: 'tkMainId.tkMainId',
        name: "{{modalcontainer_0740_tkstjlmxwh_tkMainId_54cea667_xzm8}}",
        binding: 'tkMainId.tkMainId',
        updateOn: 'blur',
        defaultI18nValue: '题库主表Id',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    tkMainId: FormControl;

}