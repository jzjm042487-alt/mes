
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件移库明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer5640movestorewhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt',
        name: "{{externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt}}",
        binding: 'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '移入库区',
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
    momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv',
        name: "{{externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv}}",
        binding: 'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '移入货位',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momBoxNoIn_1c11cff7_d14a',
        name: "{{externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_momBoxNoIn_1c11cff7_d14a}}",
        binding: 'momBoxNoIn',
        updateOn: 'blur',
        defaultI18nValue: '箱号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBoxNoIn: FormControl;

    @NgFormControl({
        id: 'moveNumber_1a711bb5_626k',
        name: "{{externalcontainer_2055_spaceinventory_modalcontainer_5640_movestorewh_moveNumber_1a711bb5_626k}}",
        binding: 'moveNumber',
        updateOn: 'blur',
        defaultI18nValue: '移库数量',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    moveNumber: FormControl;

}