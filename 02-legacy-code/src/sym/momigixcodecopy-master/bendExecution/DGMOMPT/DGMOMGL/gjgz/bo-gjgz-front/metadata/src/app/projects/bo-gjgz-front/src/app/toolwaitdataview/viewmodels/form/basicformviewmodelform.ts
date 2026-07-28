
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工具工装借用还回记录表',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momReplaceReturnState_f2bb595e_vurs',
        name: "{{momReplaceReturnState_f2bb595e_vurs}}",
        binding: 'momReplaceReturnState',
        updateOn: 'change',
        defaultI18nValue: '更换还回状态',
    })
    momReplaceReturnState: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomMaterialCode_bfec280d_y962',
        name: "{{momToolinaId_MomToolinaId_MomMaterialCode_bfec280d_y962}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码/图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomMaterialName_4ea218e6_02pl',
        name: "{{momToolinaId_MomToolinaId_MomMaterialName_4ea218e6_02pl}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomMaterialType_ebe2e1c4_ahj1',
        name: "{{momToolinaId_MomToolinaId_MomMaterialType_ebe2e1c4_ahj1}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialType',
        updateOn: 'blur',
        defaultI18nValue: '物料类型',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomMaterialType: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomModelNumber_4d247ebd_zu61',
        name: "{{momToolinaId_MomToolinaId_MomModelNumber_4d247ebd_zu61}}",
        binding: 'momToolinaId.momToolinaId_MomModelNumber',
        updateOn: 'blur',
        defaultI18nValue: '型号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomModelNumber: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomSpecification_30bc5514_05as',
        name: "{{momToolinaId_MomToolinaId_MomSpecification_30bc5514_05as}}",
        binding: 'momToolinaId.momToolinaId_MomSpecification',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomSpecification: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomType_3a2a3509_qew9',
        name: "{{momToolinaId_MomToolinaId_MomType_3a2a3509_qew9}}",
        binding: 'momToolinaId.momToolinaId_MomType',
        updateOn: 'blur',
        defaultI18nValue: '分类',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomType: FormControl;

    @NgFormControl({
        id: 'momToolinaId_MomToolinaId_MomUnit_4839f393_hrbs',
        name: "{{momToolinaId_MomToolinaId_MomUnit_4839f393_hrbs}}",
        binding: 'momToolinaId.momToolinaId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momToolinaId_MomToolinaId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momCreateEdit_LastChangedBy_9901c6fc_zj53',
        name: "{{momCreateEdit_LastChangedBy_9901c6fc_zj53}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momReplacementTime_b623e712_xvrz',
        name: "{{momReplacementTime_b623e712_xvrz}}",
        binding: 'momReplacementTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '更换时间',
    })
    momReplacementTime: FormControl;

    @NgFormControl({
        id: 'momReplacement_1d3d87f2_lpgc',
        name: "{{momReplacement_1d3d87f2_lpgc}}",
        binding: 'momReplacement',
        updateOn: 'blur',
        defaultI18nValue: '更换人（库管）',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReplacement: FormControl;

    @NgFormControl({
        id: 'momReplaceReason_80ed5890_28yu',
        name: "{{momReplaceReason_80ed5890_28yu}}",
        binding: 'momReplaceReason',
        updateOn: 'blur',
        defaultI18nValue: '更换原因',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReplaceReason: FormControl;

    @NgFormControl({
        id: 'momReturnTime_beaad287_04kf',
        name: "{{momReturnTime_beaad287_04kf}}",
        binding: 'momReturnTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '预计还回时间',
    })
    momReturnTime: FormControl;

    @NgFormControl({
        id: 'momNumber_3aade9bf_v0ct',
        name: "{{momNumber_3aade9bf_v0ct}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '更换/还回数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momRealReturnTime_6a9ebd8b_t2vu',
        name: "{{momRealReturnTime_6a9ebd8b_t2vu}}",
        binding: 'momRealReturnTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '实际还回时间',
    })
    momRealReturnTime: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_082be7c3_dwh9',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_082be7c3_dwh9}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_3089657c_7r5j',
        name: "{{momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_3089657c_7r5j}}",
        binding: 'momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momProcessUser_MomProcessUser_Name_508b26f9_ffa1',
        name: "{{momProcessUser_MomProcessUser_Name_508b26f9_ffa1}}",
        binding: 'momProcessUser.momProcessUser_Name',
        updateOn: 'blur',
        defaultI18nValue: '名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProcessUser_MomProcessUser_Name: FormControl;

}