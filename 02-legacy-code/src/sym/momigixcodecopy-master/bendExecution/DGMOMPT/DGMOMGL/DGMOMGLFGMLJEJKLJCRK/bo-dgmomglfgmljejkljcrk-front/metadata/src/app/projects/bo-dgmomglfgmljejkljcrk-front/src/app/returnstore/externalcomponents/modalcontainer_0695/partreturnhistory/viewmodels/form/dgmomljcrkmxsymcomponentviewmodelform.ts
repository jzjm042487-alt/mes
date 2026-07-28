
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件出入库明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0695partreturnhistoryDgmomljcrkmxsymComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{modalcontainer_0695_partreturnhistory_momPartList_MomPartList_Drawing_a24f8c1a_t1an}}",
        binding: 'momPartList.momPartList_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{modalcontainer_0695_partreturnhistory_momPartList_MomPartList_CompName_149f83bf_6hev}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Mrl',
        name: "{{modalcontainer_0695_partreturnhistory_momPartList_MomPartList_Mrl_eac10e66_r4vi}}",
        binding: 'momPartList.momPartList_Mrl',
        updateOn: 'blur',
        defaultI18nValue: '材料',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_Mrl: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_PlmGuige',
        name: "{{modalcontainer_0695_partreturnhistory_momPartList_MomPartList_PlmGuige_91498265_bfi9}}",
        binding: 'momPartList.momPartList_PlmGuige',
        updateOn: 'blur',
        defaultI18nValue: 'PLM零件规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_PlmGuige: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_RouteLine',
        name: "{{modalcontainer_0695_partreturnhistory_momPartList_MomPartList_RouteLine_c8a3ff43_hv5g}}",
        binding: 'momPartList.momPartList_RouteLine',
        updateOn: 'blur',
        defaultI18nValue: '工艺路线',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_RouteLine: FormControl;

    @NgFormControl({
        id: 'momCurrentInventory',
        name: "{{modalcontainer_0695_partreturnhistory_momCurrentInventory_fec97d49_mi33}}",
        binding: 'momCurrentInventory',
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
    momCurrentInventory: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_0695_partreturnhistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_3ath}}",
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
        id: 'momNumber',
        name: "{{modalcontainer_0695_partreturnhistory_momNumber_7a168c79_z45s}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '退库数量',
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
        id: 'momBoxNo',
        name: "{{modalcontainer_0695_partreturnhistory_momBoxNo_62d7d8ea_bc2i}}",
        binding: 'momBoxNo',
        updateOn: 'blur',
        defaultI18nValue: '箱号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBoxNo: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{modalcontainer_0695_partreturnhistory_momNotes_becb08f6_n6lj}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_0695_partreturnhistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_zy8k}}",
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

}