
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备台账',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEquipmentNumber_9c20f833_yzxi',
        name: "{{momEquipmentNumber_9c20f833_yzxi}}",
        binding: 'momEquipmentNumber',
        updateOn: 'blur',
        defaultI18nValue: '设备编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momEquipmentNumber: FormControl;

    @NgFormControl({
        id: 'momEquipmentName_cfdb8a32_3srl',
        name: "{{momEquipmentName_cfdb8a32_3srl}}",
        binding: 'momEquipmentName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momEquipmentName: FormControl;

    @NgFormControl({
        id: 'momSpecificationModel_c806a6cc_e9pd',
        name: "{{momSpecificationModel_c806a6cc_e9pd}}",
        binding: 'momSpecificationModel',
        updateOn: 'blur',
        defaultI18nValue: '规格型号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSpecificationModel: FormControl;

    @NgFormControl({
        id: 'momTypeNumber_8365f274_47pp',
        name: "{{momTypeNumber_8365f274_47pp}}",
        binding: 'momTypeNumber',
        updateOn: 'blur',
        defaultI18nValue: '类型编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTypeNumber: FormControl;

    @NgFormControl({
        id: 'momTypeName_a0b69b13_gvaq',
        name: "{{momTypeName_a0b69b13_gvaq}}",
        binding: 'momTypeName',
        updateOn: 'blur',
        defaultI18nValue: '类型名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTypeName: FormControl;

    @NgFormControl({
        id: 'momEquipmentPrimarySecondary_2445bd6c_0qx0',
        name: "{{momEquipmentPrimarySecondary_2445bd6c_0qx0}}",
        binding: 'momEquipmentPrimarySecondary',
        updateOn: 'blur',
        defaultI18nValue: '设备主次',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momEquipmentPrimarySecondary: FormControl;

    @NgFormControl({
        id: 'momFunctionLocation_1b933288_hxd6',
        name: "{{momFunctionLocation_1b933288_hxd6}}",
        binding: 'momFunctionLocation',
        updateOn: 'blur',
        defaultI18nValue: '功能位置',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFunctionLocation: FormControl;

    @NgFormControl({
        id: 'momInstallationLocation_78550b8b_yac5',
        name: "{{momInstallationLocation_78550b8b_yac5}}",
        binding: 'momInstallationLocation',
        updateOn: 'blur',
        defaultI18nValue: '安装地点',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInstallationLocation: FormControl;

    @NgFormControl({
        id: 'momDeviceStatus_2f9f8156_a8ea',
        name: "{{momDeviceStatus_2f9f8156_a8ea}}",
        binding: 'momDeviceStatus',
        updateOn: 'blur',
        defaultI18nValue: '设备状态',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDeviceStatus: FormControl;

    @NgFormControl({
        id: 'momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_8f5e9c83_9zx8}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '所属车间',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p',
        name: "{{momproductionine_Momproductionine_MomLineName_640ed0c6_nk0p}}",
        binding: 'momproductionine.momproductionine_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '所属产线',
    })
    momproductionine_Momproductionine_MomLineName: FormControl;

    @NgFormControl({
        id: 'processingArea_f1724cf8_tcol',
        name: "{{processingArea_f1724cf8_tcol}}",
        binding: 'processingArea',
        updateOn: 'change',
        defaultI18nValue: '加工区域',
    })
    processingArea: FormControl;

}