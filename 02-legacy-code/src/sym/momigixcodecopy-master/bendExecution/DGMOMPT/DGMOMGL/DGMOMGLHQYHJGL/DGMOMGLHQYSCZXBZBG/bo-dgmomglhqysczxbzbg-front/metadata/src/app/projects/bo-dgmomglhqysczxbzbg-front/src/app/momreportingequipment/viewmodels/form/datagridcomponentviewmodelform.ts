
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组派工单派工单详情',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_projectName',
        name: "{{dispatchOrderId_dispatchOrderId_projectName_bfec28e3_xcaa}}",
        binding: 'dispatchOrderId.dispatchOrderId_projectName',
        updateOn: 'blur',
        defaultI18nValue: '项目名称',
    })
    dispatchOrderId_dispatchOrderId_projectName: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_jobNumber',
        name: "{{dispatchOrderId_dispatchOrderId_jobNumber_05f5afad_5dxb}}",
        binding: 'dispatchOrderId.dispatchOrderId_jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    dispatchOrderId_dispatchOrderId_jobNumber: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',
        name: "{{dispatchOrderId_dispatchOrderId_partsDrawingNumber_f58ee759_mdmk}}",
        binding: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    dispatchOrderId_dispatchOrderId_partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_partsDrawingName',
        name: "{{dispatchOrderId_dispatchOrderId_partsDrawingName_c758864c_3t0c}}",
        binding: 'dispatchOrderId.dispatchOrderId_partsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    dispatchOrderId_dispatchOrderId_partsDrawingName: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',
        name: "{{dispatchOrderId_dispatchOrderId_componentDrawingNumber_101d604c_4sqq}}",
        binding: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    dispatchOrderId_dispatchOrderId_componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'dispatchOrderId.dispatchOrderId_componentDrawingName',
        name: "{{dispatchOrderId_dispatchOrderId_componentDrawingName_aea959e6_hi8z}}",
        binding: 'dispatchOrderId.dispatchOrderId_componentDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    dispatchOrderId_dispatchOrderId_componentDrawingName: FormControl;

    @NgFormControl({
        id: 'productionLineInfo',
        name: "{{productionLineInfo_c2f644a5_g6wz}}",
        binding: 'productionLineInfo',
        updateOn: 'blur',
        defaultI18nValue: '产线信息',
    })
    productionLineInfo: FormControl;

    @NgFormControl({
        id: 'productionLineName',
        name: "{{productionLineName_eae450eb_mdnp}}",
        binding: 'productionLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
    })
    productionLineName: FormControl;

    @NgFormControl({
        id: 'executeProcess',
        name: "{{executeProcess_639775c2_2vgy}}",
        binding: 'executeProcess',
        updateOn: 'blur',
        defaultI18nValue: '执行工序',
    })
    executeProcess: FormControl;

    @NgFormControl({
        id: 'dispatchNumber',
        name: "{{dispatchNumber_15ede273_kqdt}}",
        binding: 'dispatchNumber',
        updateOn: 'blur',
        defaultI18nValue: '计划数量',
    })
    dispatchNumber: FormControl;

    @NgFormControl({
        id: 'reportQty',
        name: "{{reportQty_9621f4f6_fgfv}}",
        binding: 'reportQty',
        updateOn: 'blur',
        defaultI18nValue: '报工数量',
    })
    reportQty: FormControl;

    @NgFormControl({
        id: 'reportingEquipment',
        name: "{{reportingEquipment_19a81798_0aj8}}",
        binding: 'reportingEquipment',
        updateOn: 'blur',
        defaultI18nValue: '设备报工数量',
    })
    reportingEquipment: FormControl;

}