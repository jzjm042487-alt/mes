
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件盘点明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2550ljpdmxlistDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartId.momPartId_Drawing',
        name: "{{modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Drawing_7d0fce07_kcdj}}",
        binding: 'momPartId.momPartId_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '图号(零件图)',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartId_MomPartId_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartId.momPartId_CompCode',
        name: "{{modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompCode_ad7a64d5_a9ry}}",
        binding: 'momPartId.momPartId_CompCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartId_MomPartId_CompCode: FormControl;

    @NgFormControl({
        id: 'momPartId.momPartId_CompName',
        name: "{{modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_CompName_67253280_pbsc}}",
        binding: 'momPartId.momPartId_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartId_MomPartId_CompName: FormControl;

    @NgFormControl({
        id: 'momPartId.momPartId_Mrl',
        name: "{{modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_Mrl_f10ece2a_z5b2}}",
        binding: 'momPartId.momPartId_Mrl',
        updateOn: 'blur',
        defaultI18nValue: '材料',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartId_MomPartId_Mrl: FormControl;

    @NgFormControl({
        id: 'momPartId.momPartId_SingleWeight',
        name: "{{modalcontainer_2550_ljpdmxlist_momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh}}",
        binding: 'momPartId.momPartId_SingleWeight',
        updateOn: 'blur',
        defaultI18nValue: '单重',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartId_MomPartId_SingleWeight: FormControl;

    @NgFormControl({
        id: 'momEmployee.momEmployee_Name',
        name: "{{modalcontainer_2550_ljpdmxlist_momEmployee_MomEmployee_Name_5961c0d0_orcj}}",
        binding: 'momEmployee.momEmployee_Name',
        updateOn: 'blur',
        defaultI18nValue: '操作人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momEmployee_MomEmployee_Name: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_MomBoxNo',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2}}",
        binding: 'momBBId.momBBId_MomBoxNo',
        updateOn: 'blur',
        defaultI18nValue: '箱号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBBId_MomBBId_MomBoxNo: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_CurrentInventory',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_CurrentInventory_be890352_jknr}}",
        binding: 'momBBId.momBBId_CurrentInventory',
        updateOn: 'blur',
        defaultI18nValue: '当前库存',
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
    momBBId_MomBBId_CurrentInventory: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_MomWarehouseId_MomWarehouseName',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj}}",
        binding: 'momBBId.momBBId_MomWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBBId_MomBBId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_MomReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe}}",
        binding: 'momBBId.momBBId_MomReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr}}",
        binding: 'momBBId.momBBId_MomGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{modalcontainer_2550_ljpdmxlist_momNumber_03909eda_kb6i}}",
        binding: 'momNumber',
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
    momNumber: FormControl;

    @NgFormControl({
        id: 'momYKNumber',
        name: "{{modalcontainer_2550_ljpdmxlist_momYKNumber_ce617d08_y5ta}}",
        binding: 'momYKNumber',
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
    momYKNumber: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_MomJobNumber',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg}}",
        binding: 'momBBId.momBBId_MomJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBBId_MomBBId_MomJobNumber: FormControl;

    @NgFormControl({
        id: 'momBBId.momBBId_MomPartDrawingNo',
        name: "{{modalcontainer_2550_ljpdmxlist_momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x}}",
        binding: 'momBBId.momBBId_MomPartDrawingNo',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBBId_MomBBId_MomPartDrawingNo: FormControl;

}