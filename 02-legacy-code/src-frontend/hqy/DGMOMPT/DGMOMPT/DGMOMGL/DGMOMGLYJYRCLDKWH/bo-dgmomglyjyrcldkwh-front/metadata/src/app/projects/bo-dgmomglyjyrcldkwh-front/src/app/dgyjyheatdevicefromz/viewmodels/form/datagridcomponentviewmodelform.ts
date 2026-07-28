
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
        name: "{{momEquipmentNumber_7de89932_1ev1}}",
        binding: 'momEquipmentNumber',
        updateOn: 'blur',
        defaultI18nValue: '设备编号',
    })
    momEquipmentNumber: FormControl;

    @NgFormControl({
        id: 'momEquipmentName',
        name: "{{momEquipmentName_14b39f0e_lv9k}}",
        binding: 'momEquipmentName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
    })
    momEquipmentName: FormControl;

    @NgFormControl({
        id: 'momEnableStatus',
        name: "{{momEnableStatus_7f5a0041_8hj7}}",
        binding: 'momEnableStatus',
        updateOn: 'change',
        defaultI18nValue: '启用状态',
    })
    momEnableStatus: FormControl;

    @NgFormControl({
        id: 'momEquipmentSize',
        name: "{{momEquipmentSize_31218955_lw30}}",
        binding: 'momEquipmentSize',
        updateOn: 'blur',
        defaultI18nValue: '设备尺寸',
    })
    momEquipmentSize: FormControl;

    @NgFormControl({
        id: 'momHeatLength',
        name: "{{momHeatLength_8c35a4e8_w8uu}}",
        binding: 'momHeatLength',
        updateOn: 'blur',
        defaultI18nValue: '热处理长度',
    })
    momHeatLength: FormControl;

    @NgFormControl({
        id: 'momHeatHeight',
        name: "{{momHeatHeight_b7979d0b_n0lk}}",
        binding: 'momHeatHeight',
        updateOn: 'blur',
        defaultI18nValue: '热处理高度',
    })
    momHeatHeight: FormControl;

    @NgFormControl({
        id: 'momHeatWidth',
        name: "{{momHeatWidth_9a0f74b0_7vz7}}",
        binding: 'momHeatWidth',
        updateOn: 'blur',
        defaultI18nValue: '热处理宽度',
    })
    momHeatWidth: FormControl;

    @NgFormControl({
        id: 'momMaxiWeighing',
        name: "{{momMaxiWeighing_97ba8190_1pvu}}",
        binding: 'momMaxiWeighing',
        updateOn: 'blur',
        defaultI18nValue: '最大可承重',
    })
    momMaxiWeighing: FormControl;

    @NgFormControl({
        id: 'momRemarks',
        name: "{{momRemarks_4bd74698_z8f5}}",
        binding: 'momRemarks',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momRemarks: FormControl;

    @NgFormControl({
        id: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
        name: "{{momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_bb7c1871_k824}}",
        binding: 'momInstallationSitePlace.momInstallationSitePlace_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
    })
    momInstallationSitePlace_MomInstallationSitePlace_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
        name: "{{momLationSiteJob_MomLationSiteJob_MomWorkCenterName_bd2afed0_760i}}",
        binding: 'momLationSiteJob.momLationSiteJob_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
    })
    momLationSiteJob_MomLationSiteJob_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momBy10',
        name: "{{momBy10_4aeb19b1_e3oa}}",
        binding: 'momBy10',
        updateOn: 'blur',
        defaultI18nValue: '炉型',
    })
    momBy10: FormControl;

}