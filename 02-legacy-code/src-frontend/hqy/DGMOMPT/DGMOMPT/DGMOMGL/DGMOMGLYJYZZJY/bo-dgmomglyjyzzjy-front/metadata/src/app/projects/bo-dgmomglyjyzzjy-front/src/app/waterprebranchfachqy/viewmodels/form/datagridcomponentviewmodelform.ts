
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '分厂水压',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'unifiedNumber',
        name: "{{unifiedNumber_571fec44_svq7}}",
        binding: 'unifiedNumber',
        updateOn: 'blur',
        defaultI18nValue: '统一编号',
    })
    unifiedNumber: FormControl;

    @NgFormControl({
        id: 'deviceName',
        name: "{{deviceName_b0fa99a3_koek}}",
        binding: 'deviceName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
    })
    deviceName: FormControl;

    @NgFormControl({
        id: 'model',
        name: "{{model_4f776af3_tejx}}",
        binding: 'model',
        updateOn: 'blur',
        defaultI18nValue: '型号',
    })
    model: FormControl;

    @NgFormControl({
        id: 'measurementRange',
        name: "{{measurementRange_cede082f_0281}}",
        binding: 'measurementRange',
        updateOn: 'blur',
        defaultI18nValue: '测量范围',
    })
    measurementRange: FormControl;

    @NgFormControl({
        id: 'accuracy',
        name: "{{accuracy_477f538e_p3d6}}",
        binding: 'accuracy',
        updateOn: 'blur',
        defaultI18nValue: '准确度/分度值',
    })
    accuracy: FormControl;

    @NgFormControl({
        id: 'postingDate',
        name: "{{postingDate_5722ad22_vtf9}}",
        binding: 'postingDate',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '入账时间',
    })
    postingDate: FormControl;

    @NgFormControl({
        id: 'lastCalibrationTime',
        name: "{{lastCalibrationTime_b8de182f_9gb5}}",
        binding: 'lastCalibrationTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最近检校时间',
    })
    lastCalibrationTime: FormControl;

    @NgFormControl({
        id: 'validUntilTime',
        name: "{{validUntilTime_a05380ab_vakr}}",
        binding: 'validUntilTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    validUntilTime: FormControl;

    @NgFormControl({
        id: 'slowInspectionNum',
        name: "{{slowInspectionNum_403f4fcf_8jy3}}",
        binding: 'slowInspectionNum',
        updateOn: 'blur',
        defaultI18nValue: '缓检申请编号',
    })
    slowInspectionNum: FormControl;

    @NgFormControl({
        id: 'slowInspectionTime',
        name: "{{slowInspectionTime_c860b078_vujd}}",
        binding: 'slowInspectionTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '缓检申请时间',
    })
    slowInspectionTime: FormControl;

    @NgFormControl({
        id: 'enableStatus',
        name: "{{enableStatus_affc57f3_d3ny}}",
        binding: 'enableStatus',
        updateOn: 'change',
        defaultI18nValue: '在用状态',
    })
    enableStatus: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_1c7f2730_ht3t}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_1c7f2730_6y1f}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_1c7f2730_xksx}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_1c7f2730_o2lg}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}