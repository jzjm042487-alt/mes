
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '硬度原始值',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s',
        name: "{{momCZGLID_MomCZGLID_MomMaterialQuality_bc065ba0_bb8s}}",
        binding: 'momCZGLID.momCZGLID_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momCZGLID_MomCZGLID_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momOutsideDiameter_6765a78b_r8z8',
        name: "{{momOutsideDiameter_6765a78b_r8z8}}",
        binding: 'momOutsideDiameter',
        updateOn: 'blur',
        defaultI18nValue: '外径',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momOutsideDiameter: FormControl;

    @NgFormControl({
        id: 'momWallThickness_c2249503_4ppg',
        name: "{{momWallThickness_c2249503_4ppg}}",
        binding: 'momWallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWallThickness: FormControl;

    @NgFormControl({
        id: 'momJobNumber_153ddf27_1ti1',
        name: "{{momJobNumber_153ddf27_1ti1}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momHardnessBc_c0587ab3_14cr',
        name: "{{momHardnessBc_c0587ab3_14cr}}",
        binding: 'momHardnessBc',
        updateOn: 'blur',
        defaultI18nValue: '补偿值',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHardnessBc: FormControl;

    @NgFormControl({
        id: 'momHardnessTop_cbad7499_uxgm',
        name: "{{momHardnessTop_cbad7499_uxgm}}",
        binding: 'momHardnessTop',
        updateOn: 'blur',
        defaultI18nValue: '硬度值上限',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHardnessTop: FormControl;

    @NgFormControl({
        id: 'momHardnessBot_f29ea101_0vi4',
        name: "{{momHardnessBot_f29ea101_0vi4}}",
        binding: 'momHardnessBot',
        updateOn: 'blur',
        defaultI18nValue: '硬度值下限',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHardnessBot: FormControl;

}