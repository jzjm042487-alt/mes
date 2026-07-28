
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '排产基础数据维护明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3678pcsjwhDgmomglsympcjcsjwhmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterial.momMaterial_MomMaterialQuality',
        name: "{{modalcontainer_3678_pcsjwh_momMaterial_MomMaterial_MomMaterialQuality_36dac535_5rug}}",
        binding: 'momMaterial.momMaterial_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterial_MomMaterial_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momDiameterUpper',
        name: "{{modalcontainer_3678_pcsjwh_momDiameterUpper_cdea0551_gebr}}",
        binding: 'momDiameterUpper',
        updateOn: 'blur',
        defaultI18nValue: '外径上限',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momDiameterUpper: FormControl;

    @NgFormControl({
        id: 'momDiameterLower',
        name: "{{modalcontainer_3678_pcsjwh_momDiameterLower_80f9f3ed_rq3s}}",
        binding: 'momDiameterLower',
        updateOn: 'blur',
        defaultI18nValue: '外径下限',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momDiameterLower: FormControl;

    @NgFormControl({
        id: 'momWallThicknessUpper',
        name: "{{modalcontainer_3678_pcsjwh_momWallThicknessUpper_56c9a55e_2hrc}}",
        binding: 'momWallThicknessUpper',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momWallThicknessUpper: FormControl;

    @NgFormControl({
        id: 'momWallThicknessLower',
        name: "{{modalcontainer_3678_pcsjwh_momWallThicknessLower_ea4f5298_boyd}}",
        binding: 'momWallThicknessLower',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momWallThicknessLower: FormControl;

    @NgFormControl({
        id: 'momCorrectionFactor',
        name: "{{modalcontainer_3678_pcsjwh_momCorrectionFactor_cb3cd05f_v1oa}}",
        binding: 'momCorrectionFactor',
        updateOn: 'blur',
        defaultI18nValue: '修正系数',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momCorrectionFactor: FormControl;

}