
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊接简图维护',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDiagram_a8b3ba0a_sepq',
        name: "{{momDiagram_a8b3ba0a_sepq}}",
        binding: 'momDiagram',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDiagram: FormControl;

    @NgFormControl({
        id: 'momPipelength_24cd1dc8_q5wt',
        name: "{{momPipelength_24cd1dc8_q5wt}}",
        binding: 'momPipelength',
        updateOn: 'blur',
        valueChanged: 'momPipelengthFieldValueChanged',
        defaultI18nValue: '管子长度',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momPipelength: FormControl;

    @NgFormControl({
        id: 'momGasCutting_04c15fd4_sdjf',
        name: "{{momGasCutting_04c15fd4_sdjf}}",
        binding: 'momGasCutting',
        updateOn: 'blur',
        defaultI18nValue: '气割形式',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGasCutting: FormControl;

    @NgFormControl({
        id: 'momWeldPos1_d154005e_vws7',
        name: "{{momWeldPos1_d154005e_vws7}}",
        binding: 'momWeldPos1',
        updateOn: 'blur',
        valueChanged: 'momWeldPos1FieldValueChanged',
        defaultI18nValue: '焊接位置1',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWeldPos1: FormControl;

    @NgFormControl({
        id: 'momPitch_877ab412_0zrc',
        name: "{{momPitch_877ab412_0zrc}}",
        binding: 'momPitch',
        updateOn: 'blur',
        valueChanged: 'momPitchFieldValueChanged',
        defaultI18nValue: '节距',
    })
    momPitch: FormControl;

    @NgFormControl({
        id: 'momSlope_f5a324e5_t11f',
        name: "{{momSlope_f5a324e5_t11f}}",
        binding: 'momSlope',
        updateOn: 'blur',
        defaultI18nValue: '斜率',
    })
    momSlope: FormControl;

    @NgFormControl({
        id: 'momWeldPos2_54aecb8e_q4tq',
        name: "{{momWeldPos2_54aecb8e_q4tq}}",
        binding: 'momWeldPos2',
        updateOn: 'blur',
        valueChanged: 'momWeldPos2FieldValueChanged',
        defaultI18nValue: '焊接位置2',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWeldPos2: FormControl;

    @NgFormControl({
        id: 'momFlatSteelOrientation_fe922713_dfwh',
        name: "{{momFlatSteelOrientation_fe922713_dfwh}}",
        binding: 'momFlatSteelOrientation',
        updateOn: 'change',
        defaultI18nValue: '扁钢方位',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFlatSteelOrientation: FormControl;

    @NgFormControl({
        id: 'momFlatSteelPost1_4319840b_4wez',
        name: "{{momFlatSteelPost1_4319840b_4wez}}",
        binding: 'momFlatSteelPost1',
        updateOn: 'blur',
        valueChanged: 'momFlatSteelPost1FieldValueChanged',
        defaultI18nValue: '扁钢位置1',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFlatSteelPost1: FormControl;

    @NgFormControl({
        id: 'momFlatSteelPost2_bf261fb0_s3t0',
        name: "{{momFlatSteelPost2_bf261fb0_s3t0}}",
        binding: 'momFlatSteelPost2',
        updateOn: 'blur',
        valueChanged: 'momFlatSteelPost2FieldValueChanged',
        defaultI18nValue: '扁钢位置2',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFlatSteelPost2: FormControl;

    @NgFormControl({
        id: 'momISendVal_6ee7dd88_6g3h',
        name: "{{momISendVal_6ee7dd88_6g3h}}",
        binding: 'momISendVal',
        updateOn: 'change',
        valueChanged: 'basicformviewmodelmomISendValFieldValueChange1',
        defaultI18nValue: '是否传值',
    })
    momISendVal: FormControl;

    @NgFormControl({
        id: 'momSelDraw_adea3ba6_029f',
        name: "{{momSelDraw_adea3ba6_029f}}",
        binding: 'momSelDraw',
        updateOn: 'blur',
        defaultI18nValue: '选择简图',
    })
    momSelDraw: FormControl;

    @NgFormControl({
        id: 'momDrawNoView_dadc9709_v4up',
        name: "{{momDrawNoView_dadc9709_v4up}}",
        binding: 'momDrawNoView',
        updateOn: 'blur',
        defaultI18nValue: '简图id',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDrawNoView: FormControl;

}