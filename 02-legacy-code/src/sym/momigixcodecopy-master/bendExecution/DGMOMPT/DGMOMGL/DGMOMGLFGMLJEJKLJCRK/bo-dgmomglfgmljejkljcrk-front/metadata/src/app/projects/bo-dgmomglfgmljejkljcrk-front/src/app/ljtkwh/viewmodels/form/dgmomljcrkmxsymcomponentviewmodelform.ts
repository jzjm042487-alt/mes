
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
export class DgmomljcrkmxsymComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{momPartList_MomPartList_Drawing_70827b69_sjjq}}",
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
        name: "{{momPartList_MomPartList_CompName_4b96e95b_1j3x}}",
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
        name: "{{momPartList_MomPartList_Mrl_d6dc37e2_3f92}}",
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
        name: "{{momPartList_MomPartList_SingleWeight_c4c94e9e_3a3k}}",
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
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{momReservoirArea_MomReservoirArea_MomReservoirAreaName_c1b3a9ef_y7qu}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '退库库区',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_a6da2f1e_3wmt}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '退库数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momBoxNo',
        name: "{{momBoxNo_e8da4a7a_i56h}}",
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
        name: "{{momNotes_de56bff2_nz31}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_8ee42734_d9t9}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '退库货位',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

}