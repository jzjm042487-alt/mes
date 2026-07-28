
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件盘点主表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode',
        name: "{{momCode_1142ad0b_5327}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '盘点编号',
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_401cad20_8f5c}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{momReservoirArea_MomReservoirArea_MomReservoirAreaName_7a912e37_9ykj}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_40e697a0_3t98}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momEmployee.momEmployee_Name',
        name: "{{momEmployee_MomEmployee_Name_69dc61cf_vrvs}}",
        binding: 'momEmployee.momEmployee_Name',
        updateOn: 'blur',
        defaultI18nValue: '指定人员',
    })
    momEmployee_MomEmployee_Name: FormControl;

    @NgFormControl({
        id: 'momInventoryState',
        name: "{{momInventoryState_0e077dbc_fw5g}}",
        binding: 'momInventoryState',
        updateOn: 'change',
        defaultI18nValue: '盘点状态',
    })
    momInventoryState: FormControl;

    @NgFormControl({
        id: 'inventoryProgress',
        name: "{{inventoryProgress_9eb12395_4mvq}}",
        binding: 'inventoryProgress',
        updateOn: 'blur',
        defaultI18nValue: '盘点进度',
    })
    inventoryProgress: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_5d7333d5_8qln}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_5d7333d5_wzea}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_5d7333d5_99aa}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_5d7333d5_klq1}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}