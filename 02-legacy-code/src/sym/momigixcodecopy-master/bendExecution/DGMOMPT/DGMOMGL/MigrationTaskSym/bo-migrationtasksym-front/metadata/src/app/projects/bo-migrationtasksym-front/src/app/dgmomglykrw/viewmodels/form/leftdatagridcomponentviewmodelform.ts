
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '移库任务',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTaskNumber',
        name: "{{momTaskNumber_76a25e9e_9zxf}}",
        binding: 'momTaskNumber',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    momTaskNumber: FormControl;

    @NgFormControl({
        id: 'momGenerationMethod',
        name: "{{momGenerationMethod_83eefe74_0vcb}}",
        binding: 'momGenerationMethod',
        updateOn: 'change',
        defaultI18nValue: '生成方式',
    })
    momGenerationMethod: FormControl;

    @NgFormControl({
        id: 'momTaskTime',
        name: "{{momTaskTime_7f58b938_v7or}}",
        binding: 'momTaskTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '任务时间',
    })
    momTaskTime: FormControl;

    @NgFormControl({
        id: 'momExecutionStatus',
        name: "{{momExecutionStatus_20a35133_p7ej}}",
        binding: 'momExecutionStatus',
        updateOn: 'change',
        defaultI18nValue: '执行状态',
    })
    momExecutionStatus: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_d6dc4e65_75nl}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momEmployeeld.momEmployeeld_Name',
        name: "{{momEmployeeld_MomEmployeeld_Name_8dbdb7d3_vu1n}}",
        binding: 'momEmployeeld.momEmployeeld_Name',
        updateOn: 'blur',
        defaultI18nValue: '操作人员',
    })
    momEmployeeld_MomEmployeeld_Name: FormControl;

    @NgFormControl({
        id: 'momClassesId.momClassesId_MomClassesName',
        name: "{{momClassesId_MomClassesId_MomClassesName_b5fbac44_7qvm}}",
        binding: 'momClassesId.momClassesId_MomClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次名称',
    })
    momClassesId_MomClassesId_MomClassesName: FormControl;

}