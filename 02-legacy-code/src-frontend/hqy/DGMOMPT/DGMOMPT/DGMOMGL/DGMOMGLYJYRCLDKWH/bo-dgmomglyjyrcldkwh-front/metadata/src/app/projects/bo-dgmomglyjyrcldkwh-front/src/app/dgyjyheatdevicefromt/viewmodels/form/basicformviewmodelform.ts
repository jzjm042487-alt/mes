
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
        id: 'momEquipmentNumber_b5dcc878_ajv3',
        name: "{{momEquipmentNumber_b5dcc878_ajv3}}",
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
        id: 'momEquipmentName_92359b1f_hqez',
        name: "{{momEquipmentName_92359b1f_hqez}}",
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
        id: 'momRemarks_1d5e26d8_t62p',
        name: "{{momRemarks_1d5e26d8_t62p}}",
        binding: 'momRemarks',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momRemarks: FormControl;

    @NgFormControl({
        id: 'momEquipmentSize_a3453a22_5vln',
        name: "{{momEquipmentSize_a3453a22_5vln}}",
        binding: 'momEquipmentSize',
        updateOn: 'blur',
        defaultI18nValue: '炉型尺寸',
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
    momEquipmentSize: FormControl;

    @NgFormControl({
        id: 'momHeatLength_03b6c777_o2ru',
        name: "{{momHeatLength_03b6c777_o2ru}}",
        binding: 'momHeatLength',
        updateOn: 'blur',
        defaultI18nValue: '热处理长度',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'minValue',
                constraints: [0.01],
            }
        ]
    })
    momHeatLength: FormControl;

    @NgFormControl({
        id: 'momHeatHeight_5e30170b_jn5f',
        name: "{{momHeatHeight_5e30170b_jn5f}}",
        binding: 'momHeatHeight',
        updateOn: 'blur',
        defaultI18nValue: '热处理高度',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'minValue',
                constraints: [0.01],
            }
        ]
    })
    momHeatHeight: FormControl;

    @NgFormControl({
        id: 'momHeatWidth_4b0c944d_pcl3',
        name: "{{momHeatWidth_4b0c944d_pcl3}}",
        binding: 'momHeatWidth',
        updateOn: 'blur',
        defaultI18nValue: '热处理宽度',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'minValue',
                constraints: [0.01],
            }
        ]
    })
    momHeatWidth: FormControl;

    @NgFormControl({
        id: 'momMaxiWeighing_8ceb0ab2_xfas',
        name: "{{momMaxiWeighing_8ceb0ab2_xfas}}",
        binding: 'momMaxiWeighing',
        updateOn: 'blur',
        defaultI18nValue: '最大可承重',
        validRules: [
            {
                type: 'minValue',
                constraints: [0.01],
            }
        ]
    })
    momMaxiWeighing: FormControl;

    @NgFormControl({
        id: 'momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4',
        name: "{{momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4}}",
        binding: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
        updateOn: 'blur',
        valueChanged: 'basicformviewmodelmomLationSiteJobMomLationSiteJobMomWorkCenterNameFieldValueChanged1',
        defaultI18nValue: '工作中心',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLationSiteJob_MomLationSiteJob_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla',
        name: "{{momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla}}",
        binding: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '安装位置',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momInstallationSitePlace_MomInstallationSitePlace_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momBy10_654e9973_fylp',
        name: "{{momBy10_654e9973_fylp}}",
        binding: 'momBy10',
        updateOn: 'blur',
        defaultI18nValue: '炉型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momBy10: FormControl;

}