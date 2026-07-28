
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '库存明细',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPhysicallnventory',
        name: "{{momPhysicallnventory_3a39e77d_wxfx}}",
        binding: 'momPhysicallnventory',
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
    momPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouse_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_qd4e}}",
        binding: 'momWarehouseId.momWarehouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWarehouseId_MomWarehouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_vcbn}}",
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
        name: "{{momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_22wb}}",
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
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{momMaterialId_MomMaterialId_MomSpecifications_afdcd068_pwja}}",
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
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{momMaterialId_MomMaterialId_MomMark_a0ef7ce2_ngcx}}",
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
        id: 'momInspectionCode',
        name: "{{momInspectionCode_1a11aee7_7uno}}",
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
        name: "{{momPeriodValidity_3dba0d6c_4one}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momOverdueDays',
        name: "{{momOverdueDays_494ffca1_i61t}}",
        binding: 'momOverdueDays',
        updateOn: 'blur',
        defaultI18nValue: '超期天数',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momOverdueDays: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId.momReservoirArea_MomReservoirAreaName',
        name: "{{momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_vtqr}}",
        binding: 'momReservoirAreaId.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirAreaId_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        name: "{{momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_f3t3}}",
        binding: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momOverdueIdentification',
        name: "{{momOverdueIdentification_66668b04_19s1}}",
        binding: 'momOverdueIdentification',
        updateOn: 'change',
        defaultI18nValue: '超期标识',
    })
    momOverdueIdentification: FormControl;

}