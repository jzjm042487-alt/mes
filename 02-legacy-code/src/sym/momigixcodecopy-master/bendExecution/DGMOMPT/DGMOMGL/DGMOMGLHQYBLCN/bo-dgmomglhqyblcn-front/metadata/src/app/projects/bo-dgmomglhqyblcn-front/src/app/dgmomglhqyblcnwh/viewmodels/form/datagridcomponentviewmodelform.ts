
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '备料产能',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLowerLimitWallThickness',
        name: "{{momLowerLimitWallThickness_87be7a7e_4qdt}}",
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
        id: 'momLowerLimitOperator',
        name: "{{momLowerLimitOperator_1b6a7cd6_g6u2}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momUpperLimitWallThickness',
        name: "{{momUpperLimitWallThickness_1849725d_y49v}}",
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
        id: 'momUpperLimitOperator',
        name: "{{momUpperLimitOperator_24a3ace4_gse5}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momSingleProcessingTime',
        name: "{{momSingleProcessingTime_8811226b_8vzk}}",
        binding: 'momSingleProcessingTime',
        updateOn: 'blur',
        defaultI18nValue: '单根加工时间（s）',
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
    momSingleProcessingTime: FormControl;

    @NgFormControl({
        id: 'momCapacity',
        name: "{{momCapacity_46250d77_a860}}",
        binding: 'momCapacity',
        updateOn: 'blur',
        defaultI18nValue: '备料线能力（根）',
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
    momCapacity: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_0b87013c_94to}}",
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
        id: 'momProcessingType',
        name: "{{momProcessingType_33e13c6a_q8vr}}",
        binding: 'momProcessingType',
        updateOn: 'change',
        defaultI18nValue: '加工类别',
    })
    momProcessingType: FormControl;

    @NgFormControl({
        id: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        name: "{{momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8}}",
        binding: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialnew_MomMaterialnew_MomMaterialQuality: FormControl;

}