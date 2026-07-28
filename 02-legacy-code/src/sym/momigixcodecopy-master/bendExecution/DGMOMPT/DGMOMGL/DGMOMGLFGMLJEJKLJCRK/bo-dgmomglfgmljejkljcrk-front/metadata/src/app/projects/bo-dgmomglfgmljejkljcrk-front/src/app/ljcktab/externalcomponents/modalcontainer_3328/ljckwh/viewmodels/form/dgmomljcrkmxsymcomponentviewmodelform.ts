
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
export class Modalcontainer3328ljckwhDgmomljcrkmxsymComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_Drawing_b97882fa_id9z}}",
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
        id: 'momPartList.momPartList_CompCode',
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_CompCode_152aa73b_p4vq}}",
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
        id: 'momPartList.momPartList_CompName',
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_CompName_486c60de_u102}}",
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
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_Mrl_1b1f8f26_pc29}}",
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
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_SingleWeight_01aa6e84_jg09}}",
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
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_PlmGuige_13ffe5f4_tpbu}}",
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
        name: "{{modalcontainer_3328_ljckwh_momPartList_MomPartList_RouteLine_1ac5756d_uje3}}",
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
        name: "{{modalcontainer_3328_ljckwh_momNumber_19616e9c_lghu}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '出库数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_3328_ljckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_d3af67af_m1lc}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '出库货位',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_3328_ljckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_2287302a_6iux}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        valueChanged: 'momReservoirAreaMomReservoirAreaMomReservoirAreaNameFieldValueChanged',
        defaultI18nValue: '出库库区',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momBoxNo',
        name: "{{modalcontainer_3328_ljckwh_momBoxNo_2e46baba_dhz0}}",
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
        name: "{{modalcontainer_3328_ljckwh_momNotes_25fca408_u1ro}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momCurrentInventory',
        name: "{{modalcontainer_3328_ljckwh_momCurrentInventory_88224c75_kixy}}",
        binding: 'momCurrentInventory',
        updateOn: 'blur',
        defaultI18nValue: '可用库存',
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

}