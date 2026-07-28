
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘机管理',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDryingMachineNumber_e2a9d320_qfvq',
        name: "{{momDryingMachineNumber_e2a9d320_qfvq}}",
        binding: 'momDryingMachineNumber',
        updateOn: 'blur',
        defaultI18nValue: '烘机编号',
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
    momDryingMachineNumber: FormControl;

    @NgFormControl({
        id: 'momDryingMachineName_ecd0a76e_82r8',
        name: "{{momDryingMachineName_ecd0a76e_82r8}}",
        binding: 'momDryingMachineName',
        updateOn: 'blur',
        defaultI18nValue: '烘机名称',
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
    momDryingMachineName: FormControl;

    @NgFormControl({
        id: 'momDryingMachineType_f3bf5aed_65zo',
        name: "{{momDryingMachineType_f3bf5aed_65zo}}",
        binding: 'momDryingMachineType',
        updateOn: 'change',
        defaultI18nValue: '烘机类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momDryingMachineType: FormControl;

    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7}}",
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
        id: 'momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momNotes_3ba919ce_g90y',
        name: "{{momNotes_3ba919ce_g90y}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

}