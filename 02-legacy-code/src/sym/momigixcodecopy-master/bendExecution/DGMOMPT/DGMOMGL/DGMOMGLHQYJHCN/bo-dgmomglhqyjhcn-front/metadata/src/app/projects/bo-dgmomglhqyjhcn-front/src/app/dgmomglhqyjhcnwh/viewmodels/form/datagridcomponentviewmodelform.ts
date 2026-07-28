
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '机焊产能',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLowerLimitWallThickness',
        name: "{{momLowerLimitWallThickness_1d47f770_8txt}}",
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
        name: "{{momLowerLimitOperator_00df7da8_494k}}",
        binding: 'momLowerLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '下限值比较符',
    })
    momLowerLimitOperator: FormControl;

    @NgFormControl({
        id: 'momUpperLimitWallThickness',
        name: "{{momUpperLimitWallThickness_53a2ae9e_xu5v}}",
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
        name: "{{momUpperLimitOperator_5376893f_2y57}}",
        binding: 'momUpperLimitOperator',
        updateOn: 'change',
        defaultI18nValue: '上限值比较符',
    })
    momUpperLimitOperator: FormControl;

    @NgFormControl({
        id: 'momHeadNumber',
        name: "{{momHeadNumber_20ddec46_vlmx}}",
        binding: 'momHeadNumber',
        updateOn: 'blur',
        defaultI18nValue: '头数',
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
    momHeadNumber: FormControl;

    @NgFormControl({
        id: 'momSingleHeadWeldTime',
        name: "{{momSingleHeadWeldTime_0d0be479_d90r}}",
        binding: 'momSingleHeadWeldTime',
        updateOn: 'blur',
        defaultI18nValue: '单头焊接时间',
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
    momSingleHeadWeldTime: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_ce4683b5_5zqh}}",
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
        name: "{{momProcessingType_02dfcae1_4zu4}}",
        binding: 'momProcessingType',
        updateOn: 'change',
        defaultI18nValue: '加工类别',
    })
    momProcessingType: FormControl;

    @NgFormControl({
        id: 'momRangeLower',
        name: "{{momRangeLower_bb861a7d_8kou}}",
        binding: 'momRangeLower',
        updateOn: 'blur',
        defaultI18nValue: '外径范围下限',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momRangeLower: FormControl;

    @NgFormControl({
        id: 'momRangeUpper',
        name: "{{momRangeUpper_c0e0cd2a_4y8x}}",
        binding: 'momRangeUpper',
        updateOn: 'blur',
        defaultI18nValue: '外径范围上限',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momRangeUpper: FormControl;

    @NgFormControl({
        id: 'momRangeUpperOperator',
        name: "{{momRangeUpperOperator_f501f3d7_qnpo}}",
        binding: 'momRangeUpperOperator',
        updateOn: 'change',
        defaultI18nValue: '外径范围上限符',
    })
    momRangeUpperOperator: FormControl;

    @NgFormControl({
        id: 'momRangeLowerOperator',
        name: "{{momRangeLowerOperator_fb1fc7ae_kt19}}",
        binding: 'momRangeLowerOperator',
        updateOn: 'change',
        defaultI18nValue: '外径范围下限符',
    })
    momRangeLowerOperator: FormControl;

}