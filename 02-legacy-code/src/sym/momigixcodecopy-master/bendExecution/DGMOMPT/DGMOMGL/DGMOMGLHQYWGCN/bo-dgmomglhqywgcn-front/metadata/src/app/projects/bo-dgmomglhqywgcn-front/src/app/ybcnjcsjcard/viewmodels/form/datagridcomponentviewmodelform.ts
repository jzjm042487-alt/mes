
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '油包工序产能',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        name: "{{momMaterialnew_MomMaterialnew_MomMaterialQuality_8b6e63f4_j6j1}}",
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

    @NgFormControl({
        id: 'momLowerLimitWallThickness',
        name: "{{momLowerLimitWallThickness_5a707fce_rg04}}",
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
        id: 'momUpperLimitWallThickness',
        name: "{{momUpperLimitWallThickness_afe94537_o2wb}}",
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
        id: 'momLowerLimitOperator',
        name: "{{momLowerLimitOperator_154e5fcd_ek2o}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momUpperLimitOperator',
        name: "{{momUpperLimitOperator_7d5efde1_cmy3}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momOilPressureScreenNo',
        name: "{{momOilPressureScreenNo_cafe9d4c_vgi5}}",
        binding: 'momOilPressureScreenNo',
        updateOn: 'blur',
        defaultI18nValue: '每日可油包屏数',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momOilPressureScreenNo: FormControl;

}