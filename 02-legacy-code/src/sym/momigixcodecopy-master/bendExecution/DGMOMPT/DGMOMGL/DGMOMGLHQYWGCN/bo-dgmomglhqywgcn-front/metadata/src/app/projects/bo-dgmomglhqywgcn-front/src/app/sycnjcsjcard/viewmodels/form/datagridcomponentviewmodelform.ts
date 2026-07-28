
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '水压工序产能',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        name: "{{momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16}}",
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
        name: "{{momLowerLimitWallThickness_3f4f0b72_rbfu}}",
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
        name: "{{momUpperLimitWallThickness_07f372aa_giry}}",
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
        name: "{{momLowerLimitOperator_cd6c41b6_u0k1}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momUpperLimitOperator',
        name: "{{momUpperLimitOperator_ebbb113e_czmu}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '壁厚上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momWaterPressureScreenNo',
        name: "{{momWaterPressureScreenNo_cdbb2ab2_21rd}}",
        binding: 'momWaterPressureScreenNo',
        updateOn: 'blur',
        defaultI18nValue: '每日可水压屏数',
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
    momWaterPressureScreenNo: FormControl;

}