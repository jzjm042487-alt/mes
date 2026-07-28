
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '非常规焊缝模板明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWeldType.momWeldType_MomWeldTypeName',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z}}",
        binding: 'momWeldType.momWeldType_MomWeldTypeName',
        updateOn: 'blur',
        defaultI18nValue: '焊缝类型',
    })
    momWeldType_MomWeldType_MomWeldTypeName: FormControl;

    @NgFormControl({
        id: 'momWoodMaterial.momWoodMaterial_MomMaterialQuality',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1}}",
        binding: 'momWoodMaterial.momWoodMaterial_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '母材材质',
    })
    momWoodMaterial_MomWoodMaterial_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momSonMaterial.momSonMaterial_MomMaterialQuality',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h}}",
        binding: 'momSonMaterial.momSonMaterial_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '子材材质',
    })
    momSonMaterial_MomSonMaterial_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momInspectionNode.momInspectionNode_MomTsNode',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj}}",
        binding: 'momInspectionNode.momInspectionNode_MomTsNode',
        updateOn: 'blur',
        defaultI18nValue: '探伤节点',
    })
    momInspectionNode_MomInspectionNode_MomTsNode: FormControl;

    @NgFormControl({
        id: 'momInspectionType.momInspectionType_MomTsMethod',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer}}",
        binding: 'momInspectionType.momInspectionType_MomTsMethod',
        updateOn: 'blur',
        defaultI18nValue: '探伤方式',
    })
    momInspectionType_MomInspectionType_MomTsMethod: FormControl;

    @NgFormControl({
        id: 'momWeldNum',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWeldNum_e6145588_719n}}",
        binding: 'momWeldNum',
        updateOn: 'blur',
        defaultI18nValue: '焊缝数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momWeldNum: FormControl;

    @NgFormControl({
        id: 'momWoodMaterialWJ',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWoodMaterialWJ_5ac207d3_fpl0}}",
        binding: 'momWoodMaterialWJ',
        updateOn: 'blur',
        defaultI18nValue: '母材外径',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWoodMaterialWJ: FormControl;

    @NgFormControl({
        id: 'momWoodMaterialBH',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWoodMaterialBH_4ee1ceb8_iw9x}}",
        binding: 'momWoodMaterialBH',
        updateOn: 'blur',
        defaultI18nValue: '母材壁厚',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWoodMaterialBH: FormControl;

    @NgFormControl({
        id: 'momSonMaterialWJ',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momSonMaterialWJ_2a02a411_eb7i}}",
        binding: 'momSonMaterialWJ',
        updateOn: 'blur',
        defaultI18nValue: '子材外径',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSonMaterialWJ: FormControl;

    @NgFormControl({
        id: 'momSonMaterialBH',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momSonMaterialBH_29482a36_n0qp}}",
        binding: 'momSonMaterialBH',
        updateOn: 'blur',
        defaultI18nValue: '子材壁厚',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSonMaterialBH: FormControl;

    @NgFormControl({
        id: 'momBreakagePattern',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momBreakagePattern_c7365027_zxwz}}",
        binding: 'momBreakagePattern',
        updateOn: 'blur',
        defaultI18nValue: '坡口形式',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBreakagePattern: FormControl;

    @NgFormControl({
        id: 'momWeldingMethod',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWeldingMethod_7418da97_38o4}}",
        binding: 'momWeldingMethod',
        updateOn: 'blur',
        defaultI18nValue: '焊接方法',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWeldingMethod: FormControl;

    @NgFormControl({
        id: 'momInspectionper',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momInspectionper_95c47cd3_nnpi}}",
        binding: 'momInspectionper',
        updateOn: 'blur',
        defaultI18nValue: '探伤比例',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInspectionper: FormControl;

    @NgFormControl({
        id: 'momWeldCode',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWeldCode_c5ff1e58_hmjg}}",
        binding: 'momWeldCode',
        updateOn: 'blur',
        defaultI18nValue: '焊缝编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWeldCode: FormControl;

}