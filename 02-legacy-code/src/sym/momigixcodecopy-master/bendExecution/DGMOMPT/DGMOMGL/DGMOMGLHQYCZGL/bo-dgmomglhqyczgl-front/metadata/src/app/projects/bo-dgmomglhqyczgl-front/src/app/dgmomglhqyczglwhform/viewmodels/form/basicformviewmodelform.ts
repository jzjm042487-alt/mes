
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '材质管理',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialPage_fc693282_w4h8',
        name: "{{momMaterialPage_fc693282_w4h8}}",
        binding: 'momMaterialPage',
        updateOn: 'blur',
        defaultI18nValue: '材料分类',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialPage: FormControl;

    @NgFormControl({
        id: 'momMaterialType_641f9b58_kkel',
        name: "{{momMaterialType_641f9b58_kkel}}",
        binding: 'momMaterialType',
        updateOn: 'change',
        defaultI18nValue: '材料类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialType: FormControl;

    @NgFormControl({
        id: 'momMaterialQuality_2acf8892_9bl9',
        name: "{{momMaterialQuality_2acf8892_9bl9}}",
        binding: 'momMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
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
    momMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属车间',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momMark_c343704b_1ibd',
        name: "{{momMark_c343704b_1ibd}}",
        binding: 'momMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMark: FormControl;

    @NgFormControl({
        id: 'momSpecifiCations_b656f7af_jzt5',
        name: "{{momSpecifiCations_b656f7af_jzt5}}",
        binding: 'momSpecifiCations',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSpecifiCations: FormControl;

    @NgFormControl({
        id: 'momGroove_0a79c11d_8x9z',
        name: "{{momGroove_0a79c11d_8x9z}}",
        binding: 'momGroove',
        updateOn: 'blur',
        defaultI18nValue: '坡口',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGroove: FormControl;

    @NgFormControl({
        id: 'momIsYDCheck_db38b8bd_b2nb',
        name: "{{momIsYDCheck_db38b8bd_b2nb}}",
        binding: 'momIsYDCheck',
        updateOn: 'change',
        defaultI18nValue: '是否硬度检测',
    })
    momIsYDCheck: FormControl;

    @NgFormControl({
        id: 'momHardnessTop_a3e00ce0_gbme',
        name: "{{momHardnessTop_a3e00ce0_gbme}}",
        binding: 'momHardnessTop',
        updateOn: 'blur',
        defaultI18nValue: '硬度值上限',
    })
    momHardnessTop: FormControl;

    @NgFormControl({
        id: 'momHardnessBot_2badfb44_g1ec',
        name: "{{momHardnessBot_2badfb44_g1ec}}",
        binding: 'momHardnessBot',
        updateOn: 'blur',
        defaultI18nValue: '硬度值下限',
    })
    momHardnessBot: FormControl;

    @NgFormControl({
        id: 'momHardnessBc_05d80b4e_u4ku',
        name: "{{momHardnessBc_05d80b4e_u4ku}}",
        binding: 'momHardnessBc',
        updateOn: 'blur',
        defaultI18nValue: '硬度补偿值',
    })
    momHardnessBc: FormControl;

    @NgFormControl({
        id: 'momYTHMaterial_4edd080e_c42i',
        name: "{{momYTHMaterial_4edd080e_c42i}}",
        binding: 'momYTHMaterial',
        updateOn: 'blur',
        defaultI18nValue: '一体化材质',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momYTHMaterial: FormControl;

}