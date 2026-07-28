
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer9279pdzxmxwhDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momInventoryNumber',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryNumber_b69367f3_pngc}}",
        binding: 'momInventoryNumber',
        updateOn: 'blur',
        valueChanged: 'momInventoryNumberFieldValueChanged',
        defaultI18nValue: '盘点数量',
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
    momInventoryNumber: FormControl;

    @NgFormControl({
        id: 'profitLossFigures',
        name: "{{modalcontainer_9279_pdzxmxwh_profitLossFigures_3a1dbb30_ubp9}}",
        binding: 'profitLossFigures',
        updateOn: 'blur',
        defaultI18nValue: '盈亏数',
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
    profitLossFigures: FormControl;

    @NgFormControl({
        id: 'momPhysicalInventory',
        name: "{{modalcontainer_9279_pdzxmxwh_momPhysicalInventory_ee706132_e5gh}}",
        binding: 'momPhysicalInventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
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
    momPhysicalInventory: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momInventoryTime',
        name: "{{modalcontainer_9279_pdzxmxwh_momInventoryTime_3a789b03_sfna}}",
        binding: 'momInventoryTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '盘点时间',
    })
    momInventoryTime: FormControl;

}