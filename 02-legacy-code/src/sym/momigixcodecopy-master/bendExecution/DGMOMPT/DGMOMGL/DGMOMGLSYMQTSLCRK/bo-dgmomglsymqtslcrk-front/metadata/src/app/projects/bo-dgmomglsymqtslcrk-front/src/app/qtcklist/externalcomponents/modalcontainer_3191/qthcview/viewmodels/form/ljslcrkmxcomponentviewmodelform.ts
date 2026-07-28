
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '申领出入库明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3191qthcviewLjslcrkmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomUnit',
        name: "{{modalcontainer_3191_qthcview_momMaterialId_MomMaterialId_MomUnit_f7893555_ayew}}",
        binding: 'momMaterialId.momMaterialId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momQuantity',
        name: "{{modalcontainer_3191_qthcview_momQuantity_6900b555_5h0y}}",
        binding: 'momQuantity',
        updateOn: 'blur',
        defaultI18nValue: '出入库数量',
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
    momQuantity: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_3191_qthcview_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_3191_qthcview_momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{modalcontainer_3191_qthcview_momInspectionCode_7f8eefd1_902g}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{modalcontainer_3191_qthcview_momPeriodValidity_bb2f8aa1_qxe7}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{modalcontainer_3191_qthcview_momBakingCount_c19fcca5_el2z}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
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
    momBakingCount: FormControl;

    @NgFormControl({
        id: 'momIsSpecialUse',
        name: "{{modalcontainer_3191_qthcview_momIsSpecialUse_e3985f38_abdf}}",
        binding: 'momIsSpecialUse',
        updateOn: 'change',
        defaultI18nValue: '是否专用',
    })
    momIsSpecialUse: FormControl;

}