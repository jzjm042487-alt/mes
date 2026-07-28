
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
        id: 'momOverdueIdentification',
        name: "{{momOverdueIdentification_b0ad2dfa_3sq2}}",
        binding: 'momOverdueIdentification',
        updateOn: 'change',
        defaultI18nValue: '超期标识',
    })
    momOverdueIdentification: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouse_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouse_MomWarehouseName_b6265993_fn3g}}",
        binding: 'momWarehouseId.momWarehouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_4b0ca5cc_nbrp}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        name: "{{momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_403bf76b_afqh}}",
        binding: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{momMaterialId_MomMaterialId_MomMaterialName_72523a75_aeuk}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{momMaterialId_MomMaterialId_MomMaterialCode_4825534c_o25x}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{momMaterialId_MomMaterialId_MomSpecifications_8a886b6e_uweg}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{momMaterialId_MomMaterialId_MomMark_2aae92ff_q5az}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{momInspectionCode_d0562b83_bgbq}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{momPeriodValidity_5864f435_zgoc}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momOverdueDays',
        name: "{{momOverdueDays_4911edb6_vioz}}",
        binding: 'momOverdueDays',
        updateOn: 'blur',
        defaultI18nValue: '超期天数',
    })
    momOverdueDays: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_3012f3f4_u2qs}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '更新时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}