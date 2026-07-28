
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '备料工序提前期',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_3e65b8ef_rkg1}}",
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

    @NgFormControl({
        id: 'momUpperLimitWallThickness',
        name: "{{momUpperLimitWallThickness_e554b42f_1ryh}}",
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
        name: "{{momLowerLimitWallThickness_6e8722dc_7xcq}}",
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
        name: "{{momUpperLimitOperator_f3ad564b_cqg9}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momLowerLimitOperator',
        name: "{{momLowerLimitOperator_dba98923_wuk1}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momLeadTime',
        name: "{{momLeadTime_da10b4b4_hmz6}}",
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

    @NgFormControl({
        id: 'momMaterialnew',
        name: "{{momMaterialnew_100ec832_igam}}",
        binding: 'momMaterialnew',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialnew: FormControl;

}