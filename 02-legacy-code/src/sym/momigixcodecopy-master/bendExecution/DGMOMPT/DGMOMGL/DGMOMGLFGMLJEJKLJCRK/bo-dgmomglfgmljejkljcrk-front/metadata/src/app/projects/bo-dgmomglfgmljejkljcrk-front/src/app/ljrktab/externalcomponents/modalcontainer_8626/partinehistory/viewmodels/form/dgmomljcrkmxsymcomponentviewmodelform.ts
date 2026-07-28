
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
export class Modalcontainer8626partinehistoryDgmomljcrkmxsymComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{modalcontainer_8626_partinehistory_momPartList_MomPartList_Drawing_c393e8cc_dve6}}",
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
        name: "{{modalcontainer_8626_partinehistory_momPartList_MomPartList_CompName_206bc2aa_uw8h}}",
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
        name: "{{modalcontainer_8626_partinehistory_momPartList_MomPartList_Mrl_07ac71fd_i2i4}}",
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
        name: "{{modalcontainer_8626_partinehistory_momPartList_MomPartList_SingleWeight_36260fb6_ml84}}",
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
        name: "{{modalcontainer_8626_partinehistory_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8f51f7c6_89yf}}",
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
        name: "{{modalcontainer_8626_partinehistory_momBoxNo_332e73d0_8aze}}",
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
        name: "{{modalcontainer_8626_partinehistory_momNotes_15716e25_u46i}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{modalcontainer_8626_partinehistory_momNumber_42c93308_34qi}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '数量',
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
        id: 'momFlag',
        name: "{{modalcontainer_8626_partinehistory_momFlag_a66c6810_lmo8}}",
        binding: 'momFlag',
        updateOn: 'blur',
        defaultI18nValue: '红冲后新数据的id',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFlag: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_8626_partinehistory_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_a5c95897_w9y0}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '入库货位',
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
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

}