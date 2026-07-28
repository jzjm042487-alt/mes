
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '移库任务',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTaskNumber_475e26f2_1xln',
        name: "{{momTaskNumber_475e26f2_1xln}}",
        binding: 'momTaskNumber',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTaskNumber: FormControl;

    @NgFormControl({
        id: 'momNote_2b714274_u9d4',
        name: "{{momNote_2b714274_u9d4}}",
        binding: 'momNote',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNote: FormControl;

    @NgFormControl({
        id: 'momTaskTime_0a691476_mgm3',
        name: "{{momTaskTime_0a691476_mgm3}}",
        binding: 'momTaskTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '任务时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momTaskTime: FormControl;

    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2}}",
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
        id: 'momEmployeeld_MomEmployeeld_Name_a4417995_841z',
        name: "{{momEmployeeld_MomEmployeeld_Name_a4417995_841z}}",
        binding: 'momEmployeeld.momEmployeeld_Name',
        updateOn: 'blur',
        defaultI18nValue: '操作人员',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momEmployeeld_MomEmployeeld_Name: FormControl;

    @NgFormControl({
        id: 'momTansferTime_21f4ff05_defw',
        name: "{{momTansferTime_21f4ff05_defw}}",
        binding: 'momTansferTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '移库时间',
    })
    momTansferTime: FormControl;

    @NgFormControl({
        id: 'momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz',
        name: "{{momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz}}",
        binding: 'momClassesId.momClassesId_MomClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次',
    })
    momClassesId_MomClassesId_MomClassesName: FormControl;

}