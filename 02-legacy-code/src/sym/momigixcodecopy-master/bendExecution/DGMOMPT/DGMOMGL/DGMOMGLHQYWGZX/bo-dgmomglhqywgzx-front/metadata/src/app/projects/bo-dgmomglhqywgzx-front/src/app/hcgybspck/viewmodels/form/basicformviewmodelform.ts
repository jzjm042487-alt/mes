
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊材工艺表106',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'structuralComponent_863fab28_pqw3',
        name: "{{structuralComponent_863fab28_pqw3}}",
        binding: 'structuralComponent',
        updateOn: 'blur',
        defaultI18nValue: '结构件',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    structuralComponent: FormControl;

    @NgFormControl({
        id: 'baseMaterial1_1d21320d_c4d1',
        name: "{{baseMaterial1_1d21320d_c4d1}}",
        binding: 'baseMaterial1',
        updateOn: 'blur',
        defaultI18nValue: '母材材质1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    baseMaterial1: FormControl;

    @NgFormControl({
        id: 'baseMaterial2_0d58da06_5ai1',
        name: "{{baseMaterial2_0d58da06_5ai1}}",
        binding: 'baseMaterial2',
        updateOn: 'blur',
        defaultI18nValue: '母材材质2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    baseMaterial2: FormControl;

    @NgFormControl({
        id: 'weldingMethod_8fb9bc5e_ed9a',
        name: "{{weldingMethod_8fb9bc5e_ed9a}}",
        binding: 'weldingMethod',
        updateOn: 'blur',
        defaultI18nValue: '焊接方法',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    weldingMethod: FormControl;

    @NgFormControl({
        id: 'weldingMaterialGrade_56b82126_u794',
        name: "{{weldingMaterialGrade_56b82126_u794}}",
        binding: 'weldingMaterialGrade',
        updateOn: 'blur',
        defaultI18nValue: '焊材牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    weldingMaterialGrade: FormControl;

    @NgFormControl({
        id: 'specifications_6cdf59e6_edgu',
        name: "{{specifications_6cdf59e6_edgu}}",
        binding: 'specifications',
        updateOn: 'blur',
        defaultI18nValue: '焊材规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    specifications: FormControl;

    @NgFormControl({
        id: 'weldingCurrent_44a9ae83_5uxo',
        name: "{{weldingCurrent_44a9ae83_5uxo}}",
        binding: 'weldingCurrent',
        updateOn: 'blur',
        defaultI18nValue: '焊接电流',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    weldingCurrent: FormControl;

    @NgFormControl({
        id: 'weldingVoltage_9c002414_7wzf',
        name: "{{weldingVoltage_9c002414_7wzf}}",
        binding: 'weldingVoltage',
        updateOn: 'blur',
        defaultI18nValue: '焊接电压',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    weldingVoltage: FormControl;

    @NgFormControl({
        id: 'weldingSpeed_268a39bc_h1fr',
        name: "{{weldingSpeed_268a39bc_h1fr}}",
        binding: 'weldingSpeed',
        updateOn: 'blur',
        defaultI18nValue: '焊接速度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    weldingSpeed: FormControl;

    @NgFormControl({
        id: 'preheatingTemperature_bc591cc3_pu31',
        name: "{{preheatingTemperature_bc591cc3_pu31}}",
        binding: 'preheatingTemperature',
        updateOn: 'blur',
        defaultI18nValue: '预热温度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    preheatingTemperature: FormControl;

    @NgFormControl({
        id: 'interpassTemperature_b6ea88f6_12o2',
        name: "{{interpassTemperature_b6ea88f6_12o2}}",
        binding: 'interpassTemperature',
        updateOn: 'blur',
        defaultI18nValue: '层间温度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    interpassTemperature: FormControl;

    @NgFormControl({
        id: 'momNotes_002e3d12_5zh6',
        name: "{{momNotes_002e3d12_5zh6}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momNotes: FormControl;

}