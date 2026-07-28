
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备台账',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEquipmentNumber',
        name: "{{momEquipmentNumber_e9dd8816_qzda}}",
        binding: 'momEquipmentNumber',
        updateOn: 'blur',
        defaultI18nValue: '设备编号',
    })
    momEquipmentNumber: FormControl;

    @NgFormControl({
        id: 'momEquipmentName',
        name: "{{momEquipmentName_eced41e6_d1zy}}",
        binding: 'momEquipmentName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
    })
    momEquipmentName: FormControl;

    @NgFormControl({
        id: 'momSpecificationModel',
        name: "{{momSpecificationModel_04e364ae_40nh}}",
        binding: 'momSpecificationModel',
        updateOn: 'blur',
        defaultI18nValue: '规格型号',
    })
    momSpecificationModel: FormControl;

    @NgFormControl({
        id: 'momTypeNumber',
        name: "{{momTypeNumber_99da5aba_soqo}}",
        binding: 'momTypeNumber',
        updateOn: 'blur',
        defaultI18nValue: '类型编号',
    })
    momTypeNumber: FormControl;

    @NgFormControl({
        id: 'momTypeName',
        name: "{{momTypeName_960c5551_kel5}}",
        binding: 'momTypeName',
        updateOn: 'blur',
        defaultI18nValue: '类型名称',
    })
    momTypeName: FormControl;

    @NgFormControl({
        id: 'momEquipmentPrimarySecondary',
        name: "{{momEquipmentPrimarySecondary_dc66236a_icic}}",
        binding: 'momEquipmentPrimarySecondary',
        updateOn: 'blur',
        defaultI18nValue: '设备主次',
    })
    momEquipmentPrimarySecondary: FormControl;

    @NgFormControl({
        id: 'momFunctionLocation',
        name: "{{momFunctionLocation_865523f8_ue3c}}",
        binding: 'momFunctionLocation',
        updateOn: 'blur',
        defaultI18nValue: '功能位置',
    })
    momFunctionLocation: FormControl;

    @NgFormControl({
        id: 'momInstallationLocation',
        name: "{{momInstallationLocation_2cae9c74_8nry}}",
        binding: 'momInstallationLocation',
        updateOn: 'blur',
        defaultI18nValue: '安装地点',
    })
    momInstallationLocation: FormControl;

    @NgFormControl({
        id: 'momDepartmentCharge',
        name: "{{momDepartmentCharge_cb0d6087_vna3}}",
        binding: 'momDepartmentCharge',
        updateOn: 'blur',
        defaultI18nValue: '分管部门',
    })
    momDepartmentCharge: FormControl;

    @NgFormControl({
        id: 'momSupplier',
        name: "{{momSupplier_8e851943_chkv}}",
        binding: 'momSupplier',
        updateOn: 'blur',
        defaultI18nValue: '供货商',
    })
    momSupplier: FormControl;

    @NgFormControl({
        id: 'momDateManufacture',
        name: "{{momDateManufacture_4062f02c_u5f9}}",
        binding: 'momDateManufacture',
        updateOn: 'blur',
        defaultI18nValue: '生产日期',
    })
    momDateManufacture: FormControl;

    @NgFormControl({
        id: 'momDeviceStatus',
        name: "{{momDeviceStatus_0b9dd22a_h0qu}}",
        binding: 'momDeviceStatus',
        updateOn: 'change',
        defaultI18nValue: '设备状态',
    })
    momDeviceStatus: FormControl;

    @NgFormControl({
        id: 'momWorkshop.momWorkshop_MomFactoryName',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_6ae9c64e_up3a}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属车间',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momproductionine.momproductionine_MomLineName',
        name: "{{momproductionine_Momproductionine_MomLineName_4d9adb5e_8fj4}}",
        binding: 'momproductionine.momproductionine_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '所属产线',
    })
    momproductionine_Momproductionine_MomLineName: FormControl;

    @NgFormControl({
        id: 'momEnableStatus',
        name: "{{momEnableStatus_f289bc21_rx6j}}",
        binding: 'momEnableStatus',
        updateOn: 'change',
        defaultI18nValue: '启用状态',
    })
    momEnableStatus: FormControl;

    @NgFormControl({
        id: 'processingArea',
        name: "{{processingArea_d209abab_v54w}}",
        binding: 'processingArea',
        updateOn: 'change',
        defaultI18nValue: '加工区域',
    })
    processingArea: FormControl;

}