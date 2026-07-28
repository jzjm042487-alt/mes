
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '库存明细',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId.momWarehouse_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouse_MomWarehouseName_b0699108_o3de}}",
        binding: 'momWarehouseId.momWarehouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        name: "{{momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_531cb7d0_vvso}}",
        binding: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momPhysicallnventory',
        name: "{{momPhysicallnventory_883c0c27_21a6}}",
        binding: 'momPhysicallnventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
    })
    momPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{momPeriodValidity_77e3135d_ctqr}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{momInspectionCode_8eea22e7_3bcd}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{momMaterialId_MomMaterialId_MomMaterialName_44290fe5_j7jl}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{momMaterialId_MomMaterialId_MomMaterialCode_b7df1ffe_dgv3}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{momMaterialId_MomMaterialId_MomSpecifications_9bdb8074_fbgn}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{momMaterialId_MomMaterialId_MomMark_8b2bfbe2_fuvt}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomUnit',
        name: "{{momMaterialId_MomMaterialId_MomUnit_397151cf_1mqj}}",
        binding: 'momMaterialId.momMaterialId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momMaterialId_MomMaterialId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{momBakingCount_0939d88d_8acc}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
    })
    momBakingCount: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_d420421b_03q2}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

}