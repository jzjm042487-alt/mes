
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '热处理工序提前期',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialnew',
        name: "{{momMaterialnew_b66ade8c_9fjn}}",
        binding: 'momMaterialnew',
        updateOn: 'blur',
        defaultI18nValue: '材质',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialnew: FormControl;

    @NgFormControl({
        id: 'momUpperLimitWallThickness',
        name: "{{momUpperLimitWallThickness_450eadd7_jjo5}}",
        binding: 'momUpperLimitWallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限值',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momUpperLimitWallThickness: FormControl;

    @NgFormControl({
        id: 'momLowerLimitWallThickness',
        name: "{{momLowerLimitWallThickness_5ac25624_fht4}}",
        binding: 'momLowerLimitWallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限值',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momLowerLimitWallThickness: FormControl;

    @NgFormControl({
        id: 'momUpperLimitOperator',
        name: "{{momUpperLimitOperator_72a1bfb7_ka5o}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momLowerLimitOperator',
        name: "{{momLowerLimitOperator_93c6b9f7_5v6v}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momLeadTime',
        name: "{{momLeadTime_3dfc0d1a_v9j9}}",
        binding: 'momLeadTime',
        updateOn: 'blur',
        defaultI18nValue: '提前期(h)',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momLeadTime: FormControl;

}