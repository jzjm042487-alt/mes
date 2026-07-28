
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '装配产能',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLowerLimitTurns',
        name: "{{momLowerLimitTurns_e3275c16_bc0h}}",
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
        id: 'momLowerLimitOperator',
        name: "{{momLowerLimitOperator_d84d1f48_3ain}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momUpperLimitTurns',
        name: "{{momUpperLimitTurns_fbd0cf93_6l0h}}",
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
        id: 'momUpperLimitOperator',
        name: "{{momUpperLimitOperator_56edd71c_q7ul}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momWeldingScreensNumber',
        name: "{{momWeldingScreensNumber_bad21c06_0jdf}}",
        binding: 'momWeldingScreensNumber',
        updateOn: 'blur',
        defaultI18nValue: '7跨装焊屏数',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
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
    momWeldingScreensNumber: FormControl;

    @NgFormControl({
        id: 'momSingleScreenTime',
        name: "{{momSingleScreenTime_f9ab15d1_y1li}}",
        binding: 'momSingleScreenTime',
        updateOn: 'blur',
        defaultI18nValue: '单屏组装时间(s)',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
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
    momSingleScreenTime: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_8fa3ae25_5lgd}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLineType: FormControl;

}