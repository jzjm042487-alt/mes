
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
export class Modalcontainer6126partouthistoryDgmomljcrkmxsymComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{modalcontainer_6126_partouthistory_momPartList_MomPartList_Drawing_7acb2b84_3mcn}}",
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
        name: "{{modalcontainer_6126_partouthistory_momPartList_MomPartList_CompName_26c6cef0_ktty}}",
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
        name: "{{modalcontainer_6126_partouthistory_momPartList_MomPartList_Mrl_e695d1e5_b0po}}",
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
        id: 'momCurrentInventory',
        name: "{{modalcontainer_6126_partouthistory_momCurrentInventory_5856ce0f_gwqc}}",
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
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_6126_partouthistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_94f6476e_bz0c}}",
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

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_6126_partouthistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_e3facedf_ru8p}}",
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
        name: "{{modalcontainer_6126_partouthistory_momNumber_bba3f548_37m7}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '出库数量',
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
        name: "{{modalcontainer_6126_partouthistory_momBoxNo_5b02fc5c_1sy5}}",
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
        name: "{{modalcontainer_6126_partouthistory_momNotes_a9df10f5_a5js}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

}