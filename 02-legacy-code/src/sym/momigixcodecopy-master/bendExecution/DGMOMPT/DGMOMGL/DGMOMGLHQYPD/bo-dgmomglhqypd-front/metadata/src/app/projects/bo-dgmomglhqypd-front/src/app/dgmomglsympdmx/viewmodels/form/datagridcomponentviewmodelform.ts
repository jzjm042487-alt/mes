
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点任务明细',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory',
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_9407ca00_d6vs}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory',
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
    momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode',
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_339fe032_aoh2}}",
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
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_df610fdf_ahsg}}",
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
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_04339534_ui48}}",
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
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_c9d90772_it4j}}",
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
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_af17eff4_jt0r}}",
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
        id: 'momInventoryNumber',
        name: "{{momInventoryNumber_df169cd4_1azr}}",
        binding: 'momInventoryNumber',
        updateOn: 'blur',
        defaultI18nValue: '盘点数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momInventoryNumber: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Name',
        name: "{{momEmployeeId_MomEmployeeId_Name_7b392d84_h2md}}",
        binding: 'momEmployeeId.momEmployeeId_Name',
        updateOn: 'blur',
        defaultI18nValue: '操作人员',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momEmployeeId_MomEmployeeId_Name: FormControl;

    @NgFormControl({
        id: 'momInventoryTime',
        name: "{{momInventoryTime_379cb292_7lej}}",
        binding: 'momInventoryTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '盘点时间',
    })
    momInventoryTime: FormControl;

    @NgFormControl({
        id: 'momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode',
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_ca89ef6f_fowj}}",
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
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_be9a954c_6fqc}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity: FormControl;

    @NgFormControl({
        id: 'profitLossFigures',
        name: "{{profitLossFigures_6e878594_dtcv}}",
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
        name: "{{momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_7c06ab81_8zyo}}",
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