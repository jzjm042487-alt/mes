
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '热处理典卡维护',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momHeatNumber_0ce9dbb5_sy0i',
        name: "{{momHeatNumber_0ce9dbb5_sy0i}}",
        binding: 'momHeatNumber',
        updateOn: 'blur',
        defaultI18nValue: '热处理典卡号',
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
    momHeatNumber: FormControl;

    @NgFormControl({
        id: 'momPage_11be0055_7p0u',
        name: "{{momPage_11be0055_7p0u}}",
        binding: 'momPage',
        updateOn: 'blur',
        defaultI18nValue: '页数',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPage: FormControl;

    @NgFormControl({
        id: 'momMaterial_b1fe3831_n4yj',
        name: "{{momMaterial_b1fe3831_n4yj}}",
        binding: 'momMaterial',
        updateOn: 'blur',
        defaultI18nValue: '材质',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterial: FormControl;

    @NgFormControl({
        id: 'momHeatPreservation_0797d3ec_y2dg',
        name: "{{momHeatPreservation_0797d3ec_y2dg}}",
        binding: 'momHeatPreservation',
        updateOn: 'blur',
        defaultI18nValue: '保温温度',
    })
    momHeatPreservation: FormControl;

    @NgFormControl({
        id: 'momUpperLimit_85003dff_5w40',
        name: "{{momUpperLimit_85003dff_5w40}}",
        binding: 'momUpperLimit',
        updateOn: 'blur',
        defaultI18nValue: '上限温度',
    })
    momUpperLimit: FormControl;

    @NgFormControl({
        id: 'momLowerLimit_c2298afb_ie24',
        name: "{{momLowerLimit_c2298afb_ie24}}",
        binding: 'momLowerLimit',
        updateOn: 'blur',
        defaultI18nValue: '下限温度',
    })
    momLowerLimit: FormControl;

    @NgFormControl({
        id: 'momAddTime_e9216e7c_2szl',
        name: "{{momAddTime_e9216e7c_2szl}}",
        binding: 'momAddTime',
        updateOn: 'blur',
        defaultI18nValue: '允许增加时间',
        validRules: [
            {
                type: 'matches',
                constraints: ['^[1-9]\\d*$'],
                message: '只能填入正整数',
            }
        ]
    })
    momAddTime: FormControl;

    @NgFormControl({
        id: 'momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momInStoveTemp_38e2c512_p5j3',
        name: "{{momInStoveTemp_38e2c512_p5j3}}",
        binding: 'momInStoveTemp',
        updateOn: 'blur',
        defaultI18nValue: '入炉温度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInStoveTemp: FormControl;

    @NgFormControl({
        id: 'momInterrogSpeed_9cd741b8_g85v',
        name: "{{momInterrogSpeed_9cd741b8_g85v}}",
        binding: 'momInterrogSpeed',
        updateOn: 'blur',
        defaultI18nValue: '升温速度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInterrogSpeed: FormControl;

    @NgFormControl({
        id: 'momHoldingTime_22c11620_9ztb',
        name: "{{momHoldingTime_22c11620_9ztb}}",
        binding: 'momHoldingTime',
        updateOn: 'blur',
        defaultI18nValue: '保温时间',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHoldingTime: FormControl;

    @NgFormControl({
        id: 'momCoolingRate_e99389d8_afja',
        name: "{{momCoolingRate_e99389d8_afja}}",
        binding: 'momCoolingRate',
        updateOn: 'blur',
        defaultI18nValue: '降温速度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCoolingRate: FormControl;

    @NgFormControl({
        id: 'momCoolingType_6ccbad9a_22sk',
        name: "{{momCoolingType_6ccbad9a_22sk}}",
        binding: 'momCoolingType',
        updateOn: 'blur',
        defaultI18nValue: '冷却方式',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCoolingType: FormControl;

    @NgFormControl({
        id: 'momOutStoveTemp_4bf3905f_76in',
        name: "{{momOutStoveTemp_4bf3905f_76in}}",
        binding: 'momOutStoveTemp',
        updateOn: 'blur',
        defaultI18nValue: '出炉温度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momOutStoveTemp: FormControl;

    @NgFormControl({
        id: 'momNotes_1a936b51_379v',
        name: "{{momNotes_1a936b51_379v}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'mompdfFile_FileName_9ea9650f_3qrl',
        name: "{{mompdfFile_FileName_9ea9650f_3qrl}}",
        binding: 'mompdfFile.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    mompdfFile_FileName: FormControl;

}