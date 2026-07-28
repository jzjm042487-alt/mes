
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件盘点主表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer4053ljpdrwwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode_f0529325_0urd',
        name: "{{modalcontainer_4053_ljpdrwwh_momCode_f0529325_0urd}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '盘点编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momEmployee_MomEmployee_Name_f010ebf5_k8k8',
        name: "{{modalcontainer_4053_ljpdrwwh_momEmployee_MomEmployee_Name_f010ebf5_k8k8}}",
        binding: 'momEmployee.momEmployee_Name',
        updateOn: 'blur',
        defaultI18nValue: '指定人员',
    })
    momEmployee_MomEmployee_Name: FormControl;

    @NgFormControl({
        id: 'momPartId_d5e643c0_eusa',
        name: "{{modalcontainer_4053_ljpdrwwh_momPartId_d5e643c0_eusa}}",
        binding: 'momPartId',
        updateOn: 'blur',
        defaultI18nValue: '零件',
    })
    momPartId: FormControl;

    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05',
        name: "{{modalcontainer_4053_ljpdrwwh_momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1',
        name: "{{modalcontainer_4053_ljpdrwwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9',
        name: "{{modalcontainer_4053_ljpdrwwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

}