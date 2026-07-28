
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
export class Modalcontainer6460ljrkwhDgmomljcrkmxsymComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompName_0941fbf1_k4wz}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Mrl',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_Mrl_d150bff6_vq8f}}",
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
        id: 'momPartList.momPartList_SingleWeight',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_SingleWeight_9f1019f1_rv2j}}",
        binding: 'momPartList.momPartList_SingleWeight',
        updateOn: 'blur',
        defaultI18nValue: '重量/kg',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_SingleWeight: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_PlmGuige',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_PlmGuige_9761f4ec_ln4j}}",
        binding: 'momPartList.momPartList_PlmGuige',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_PlmGuige: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_Drawing_389b0f8b_uyzd}}",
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
        id: 'momCurrentInventory',
        name: "{{modalcontainer_6460_ljrkwh_momCurrentInventory_f5b0eae2_3v8g}}",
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
        name: "{{modalcontainer_6460_ljrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d896e5a_rxdk}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '入库库区',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momBoxNo',
        name: "{{modalcontainer_6460_ljrkwh_momBoxNo_487447b1_yn40}}",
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
        name: "{{modalcontainer_6460_ljrkwh_momNotes_799a8c7c_57ww}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_RouteLine',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_RouteLine_ed2a4645_hy4e}}",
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
        id: 'momNumber',
        name: "{{modalcontainer_6460_ljrkwh_momNumber_5e7b061b_buek}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '入库数量',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompCode',
        name: "{{modalcontainer_6460_ljrkwh_momPartList_MomPartList_CompCode_74e7e231_uuf9}}",
        binding: 'momPartList.momPartList_CompCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_CompCode: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_6460_ljrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_ecef6186_n4ci}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '入库货位',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

}