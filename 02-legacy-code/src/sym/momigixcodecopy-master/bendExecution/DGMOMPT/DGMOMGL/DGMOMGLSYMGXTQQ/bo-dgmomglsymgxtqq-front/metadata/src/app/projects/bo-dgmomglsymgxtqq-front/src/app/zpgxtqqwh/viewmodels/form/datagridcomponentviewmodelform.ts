
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '装配工序提前期',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_8dec43d1_el9u}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momUpperLimitTurns',
        name: "{{momUpperLimitTurns_6673d437_97lf}}",
        binding: 'momUpperLimitTurns',
        updateOn: 'blur',
        defaultI18nValue: '圈数上限值',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momUpperLimitTurns: FormControl;

    @NgFormControl({
        id: 'momLowerLimitTurns',
        name: "{{momLowerLimitTurns_8466667c_ph22}}",
        binding: 'momLowerLimitTurns',
        updateOn: 'blur',
        defaultI18nValue: '圈数下限值',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momLowerLimitTurns: FormControl;

    @NgFormControl({
        id: 'momUpperLimitOperator',
        name: "{{momUpperLimitOperator_fc7b9953_91b0}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momLowerLimitOperator',
        name: "{{momLowerLimitOperator_e157731e_40vx}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momLeadTime',
        name: "{{momLeadTime_1173d6eb_8qkh}}",
        binding: 'momLeadTime',
        updateOn: 'blur',
        defaultI18nValue: '提前期(h)',
        validRules: [
            {
                type: 'minValue',
                constraints: [1],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momLeadTime: FormControl;

}