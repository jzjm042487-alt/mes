
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '热处理炉次表',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momHeatTreatmentMethod',
        name: "{{momHeatTreatmentMethod_424114bd_hm07}}",
        binding: 'momHeatTreatmentMethod',
        updateOn: 'change',
        defaultI18nValue: '热处理方式',
    })
    momHeatTreatmentMethod: FormControl;

    @NgFormControl({
        id: 'momHeatTreatmentTime',
        name: "{{momHeatTreatmentTime_30799c1f_g3pu}}",
        binding: 'momHeatTreatmentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '热处理时间',
    })
    momHeatTreatmentTime: FormControl;

    @NgFormControl({
        id: 'momEquipmentId.momEquipmentId_MomEquipmentName',
        name: "{{momEquipmentId_MomEquipmentId_MomEquipmentName_8b45fd0e_jhvf}}",
        binding: 'momEquipmentId.momEquipmentId_MomEquipmentName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
    })
    momEquipmentId_MomEquipmentId_MomEquipmentName: FormControl;

    @NgFormControl({
        id: 'momFurnaceBatch',
        name: "{{momFurnaceBatch_7201516a_7xvd}}",
        binding: 'momFurnaceBatch',
        updateOn: 'blur',
        defaultI18nValue: '炉批次',
    })
    momFurnaceBatch: FormControl;

    @NgFormControl({
        id: 'momHeatTreatmentStatus',
        name: "{{momHeatTreatmentStatus_4907b0cb_wtfh}}",
        binding: 'momHeatTreatmentStatus',
        updateOn: 'change',
        defaultI18nValue: '热处理状态',
    })
    momHeatTreatmentStatus: FormControl;

    @NgFormControl({
        id: 'momCompleteTime',
        name: "{{momCompleteTime_858dbebf_e7qv}}",
        binding: 'momCompleteTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '热处理完成时间',
    })
    momCompleteTime: FormControl;

}