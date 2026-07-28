
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '非常规焊缝模板明细',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_f7581a38_gmgu}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_f7581a38_rjf8}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_f7581a38_g2ry}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_f7581a38_mrgc}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momWeldType.momWeldType_MomWeldTypeName',
        name: "{{momWeldType_MomWeldType_MomWeldTypeName_79e00e13_06qx}}",
        binding: 'momWeldType.momWeldType_MomWeldTypeName',
        updateOn: 'blur',
        defaultI18nValue: '焊缝类型',
    })
    momWeldType_MomWeldType_MomWeldTypeName: FormControl;

    @NgFormControl({
        id: 'momWoodMaterial.momWoodMaterial_MomMaterialQuality',
        name: "{{momWoodMaterial_MomWoodMaterial_MomMaterialQuality_462de280_5hvy}}",
        binding: 'momWoodMaterial.momWoodMaterial_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '母材材质',
    })
    momWoodMaterial_MomWoodMaterial_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momSonMaterial.momSonMaterial_MomMaterialQuality',
        name: "{{momSonMaterial_MomSonMaterial_MomMaterialQuality_dcfa4a9e_pksz}}",
        binding: 'momSonMaterial.momSonMaterial_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '子材材质',
    })
    momSonMaterial_MomSonMaterial_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momInspectionNode.momInspectionNode_MomTsNode',
        name: "{{momInspectionNode_MomInspectionNode_MomTsNode_6fce7e1c_6vq9}}",
        binding: 'momInspectionNode.momInspectionNode_MomTsNode',
        updateOn: 'blur',
        defaultI18nValue: '探伤节点',
    })
    momInspectionNode_MomInspectionNode_MomTsNode: FormControl;

    @NgFormControl({
        id: 'momInspectionType.momInspectionType_MomTsMethod',
        name: "{{momInspectionType_MomInspectionType_MomTsMethod_0afe9373_11po}}",
        binding: 'momInspectionType.momInspectionType_MomTsMethod',
        updateOn: 'blur',
        defaultI18nValue: '探伤方式',
    })
    momInspectionType_MomInspectionType_MomTsMethod: FormControl;

    @NgFormControl({
        id: 'momWeldNum',
        name: "{{momWeldNum_72722659_jo2k}}",
        binding: 'momWeldNum',
        updateOn: 'blur',
        defaultI18nValue: '焊缝数量',
    })
    momWeldNum: FormControl;

    @NgFormControl({
        id: 'momWoodMaterialWJ',
        name: "{{momWoodMaterialWJ_baf899e7_6em7}}",
        binding: 'momWoodMaterialWJ',
        updateOn: 'blur',
        defaultI18nValue: '母材外径',
    })
    momWoodMaterialWJ: FormControl;

    @NgFormControl({
        id: 'momWoodMaterialBH',
        name: "{{momWoodMaterialBH_e670d8b2_u9py}}",
        binding: 'momWoodMaterialBH',
        updateOn: 'blur',
        defaultI18nValue: '母材壁厚',
    })
    momWoodMaterialBH: FormControl;

    @NgFormControl({
        id: 'momSonMaterialWJ',
        name: "{{momSonMaterialWJ_3637e8b5_3czj}}",
        binding: 'momSonMaterialWJ',
        updateOn: 'blur',
        defaultI18nValue: '子材外径',
    })
    momSonMaterialWJ: FormControl;

    @NgFormControl({
        id: 'momSonMaterialBH',
        name: "{{momSonMaterialBH_7c0d8fe6_88c9}}",
        binding: 'momSonMaterialBH',
        updateOn: 'blur',
        defaultI18nValue: '子材壁厚',
    })
    momSonMaterialBH: FormControl;

    @NgFormControl({
        id: 'momBreakagePattern',
        name: "{{momBreakagePattern_e763ad26_mjap}}",
        binding: 'momBreakagePattern',
        updateOn: 'blur',
        defaultI18nValue: '坡口形式',
    })
    momBreakagePattern: FormControl;

    @NgFormControl({
        id: 'momWeldingMethod',
        name: "{{momWeldingMethod_0afba533_3p8w}}",
        binding: 'momWeldingMethod',
        updateOn: 'blur',
        defaultI18nValue: '焊接方法',
    })
    momWeldingMethod: FormControl;

    @NgFormControl({
        id: 'momInspectionper',
        name: "{{momInspectionper_dbb685a8_gdsd}}",
        binding: 'momInspectionper',
        updateOn: 'blur',
        defaultI18nValue: '探伤比例',
    })
    momInspectionper: FormControl;

    @NgFormControl({
        id: 'momWeldCode',
        name: "{{momWeldCode_b6cefd52_hapg}}",
        binding: 'momWeldCode',
        updateOn: 'blur',
        defaultI18nValue: '焊缝编码',
    })
    momWeldCode: FormControl;

}