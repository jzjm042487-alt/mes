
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
export class Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momCreateEdit_LastChangedBy',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedBy_37b2c35d_gnad}}",
        binding: 'momCreateEdit_LastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '盘点人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit_LastChangedOn',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedOn_8fdf93cc_wbes}}",
        binding: 'momCreateEdit_LastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '盘点时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momPhysicalInventory',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momPhysicalInventory_94fff282_1b8m}}",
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
        id: 'momInventoryNumber',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryNumber_cf342783_c4yc}}",
        binding: 'momInventoryNumber',
        updateOn: 'blur',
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
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_profitLossFigures_27d6bb9f_5lva}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName',
        name: "{{modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

}