
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘机管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDryingMachineNumber',
        name: "{{momDryingMachineNumber_fcaaafe9_284q}}",
        binding: 'momDryingMachineNumber',
        updateOn: 'blur',
        defaultI18nValue: '烘机编号',
    })
    momDryingMachineNumber: FormControl;

    @NgFormControl({
        id: 'momDryingMachineType',
        name: "{{momDryingMachineType_38374514_9kee}}",
        binding: 'momDryingMachineType',
        updateOn: 'change',
        defaultI18nValue: '烘机类型',
    })
    momDryingMachineType: FormControl;

    @NgFormControl({
        id: 'momDryingMachineStatus',
        name: "{{momDryingMachineStatus_a8d669aa_hjqe}}",
        binding: 'momDryingMachineStatus',
        updateOn: 'change',
        defaultI18nValue: '烘机状态',
    })
    momDryingMachineStatus: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_5634f98d_j1je}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_98b23e34_h2pj}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_f86073ae_8nwh}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_8eea51d7_2oto}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_8eea51d7_ax03}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momDryingMachineName',
        name: "{{momDryingMachineName_3166686e_f84l}}",
        binding: 'momDryingMachineName',
        updateOn: 'blur',
        defaultI18nValue: '烘机名称',
    })
    momDryingMachineName: FormControl;

}