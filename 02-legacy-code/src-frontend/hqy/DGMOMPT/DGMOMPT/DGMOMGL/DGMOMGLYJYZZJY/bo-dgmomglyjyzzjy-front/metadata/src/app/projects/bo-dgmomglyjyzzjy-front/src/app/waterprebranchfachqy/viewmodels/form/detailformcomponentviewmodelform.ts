
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '分厂水压',
    enableValidate: true
})

@Injectable()
export class DetailFormComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'unifiedNumber_571fec44_jns4',
        name: "{{unifiedNumber_571fec44_jns4}}",
        binding: 'unifiedNumber',
        updateOn: 'blur',
        defaultI18nValue: '统一编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    unifiedNumber: FormControl;

    @NgFormControl({
        id: 'deviceName_b0fa99a3_7ous',
        name: "{{deviceName_b0fa99a3_7ous}}",
        binding: 'deviceName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    deviceName: FormControl;

    @NgFormControl({
        id: 'model_4f776af3_juyv',
        name: "{{model_4f776af3_juyv}}",
        binding: 'model',
        updateOn: 'blur',
        defaultI18nValue: '型号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    model: FormControl;

    @NgFormControl({
        id: 'measurementRange_cede082f_6e09',
        name: "{{measurementRange_cede082f_6e09}}",
        binding: 'measurementRange',
        updateOn: 'blur',
        defaultI18nValue: '测量范围',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    measurementRange: FormControl;

    @NgFormControl({
        id: 'accuracy_477f538e_lg0p',
        name: "{{accuracy_477f538e_lg0p}}",
        binding: 'accuracy',
        updateOn: 'blur',
        defaultI18nValue: '准确度/分度值',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    accuracy: FormControl;

    @NgFormControl({
        id: 'postingDate_5722ad22_ai7d',
        name: "{{postingDate_5722ad22_ai7d}}",
        binding: 'postingDate',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '入账时间',
    })
    postingDate: FormControl;

    @NgFormControl({
        id: 'lastCalibrationTime_b8de182f_b5c2',
        name: "{{lastCalibrationTime_b8de182f_b5c2}}",
        binding: 'lastCalibrationTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最近检校时间',
    })
    lastCalibrationTime: FormControl;

    @NgFormControl({
        id: 'validUntilTime_a05380ab_jr6t',
        name: "{{validUntilTime_a05380ab_jr6t}}",
        binding: 'validUntilTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    validUntilTime: FormControl;

    @NgFormControl({
        id: 'slowInspectionNum_403f4fcf_qiau',
        name: "{{slowInspectionNum_403f4fcf_qiau}}",
        binding: 'slowInspectionNum',
        updateOn: 'blur',
        defaultI18nValue: '缓检申请编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    slowInspectionNum: FormControl;

    @NgFormControl({
        id: 'slowInspectionTime_c860b078_9wcf',
        name: "{{slowInspectionTime_c860b078_9wcf}}",
        binding: 'slowInspectionTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '缓检申请时间',
    })
    slowInspectionTime: FormControl;

    @NgFormControl({
        id: 'enableStatus_affc57f3_9uiu',
        name: "{{enableStatus_affc57f3_9uiu}}",
        binding: 'enableStatus',
        updateOn: 'change',
        defaultI18nValue: '在用状态',
    })
    enableStatus: FormControl;

}