
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '固定焊绩效系数',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'externalDiameter',
        name: "{{externalDiameter_1523ac72_1x4d}}",
        binding: 'externalDiameter',
        updateOn: 'blur',
        defaultI18nValue: '外径',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    externalDiameter: FormControl;

    @NgFormControl({
        id: 'wallThickness',
        name: "{{wallThickness_4d237fe0_ey8p}}",
        binding: 'wallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    wallThickness: FormControl;

    @NgFormControl({
        id: 'rounding',
        name: "{{rounding_f53f4496_h7x2}}",
        binding: 'rounding',
        updateOn: 'blur',
        defaultI18nValue: '取整',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    rounding: FormControl;

}