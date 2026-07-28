
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工序可用时间维护',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'processName',
        name: "{{processName_f983d68f_kepw}}",
        binding: 'processName',
        updateOn: 'change',
        defaultI18nValue: '工序名称',
    })
    processName: FormControl;

    @NgFormControl({
        id: 'processType',
        name: "{{processType_0675c360_s98e}}",
        binding: 'processType',
        updateOn: 'change',
        defaultI18nValue: '工序类型',
    })
    processType: FormControl;

    @NgFormControl({
        id: 'numberOfDevices',
        name: "{{numberOfDevices_0cdfd411_lgcb}}",
        binding: 'numberOfDevices',
        updateOn: 'blur',
        defaultI18nValue: '设备台数',
    })
    numberOfDevices: FormControl;

    @NgFormControl({
        id: 'classes',
        name: "{{classes_cf93b6ed_2k2u}}",
        binding: 'classes',
        updateOn: 'change',
        defaultI18nValue: '班次',
    })
    classes: FormControl;

    @NgFormControl({
        id: 'classesTime',
        name: "{{classesTime_c4318c87_epfm}}",
        binding: 'classesTime',
        updateOn: 'blur',
        defaultI18nValue: '每班时间',
    })
    classesTime: FormControl;

    @NgFormControl({
        id: 'classesNumber',
        name: "{{classesNumber_9f73acf2_vzzo}}",
        binding: 'classesNumber',
        updateOn: 'blur',
        defaultI18nValue: '班组数量',
    })
    classesNumber: FormControl;

}