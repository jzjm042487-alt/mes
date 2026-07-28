
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '热处理典卡维护',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momHeatNumber',
        name: "{{momHeatNumber_10e3eb94_jh20}}",
        binding: 'momHeatNumber',
        updateOn: 'blur',
        defaultI18nValue: '热处理典卡号',
    })
    momHeatNumber: FormControl;

    @NgFormControl({
        id: 'momPage',
        name: "{{momPage_30f6236c_xya7}}",
        binding: 'momPage',
        updateOn: 'blur',
        defaultI18nValue: '页数',
    })
    momPage: FormControl;

    @NgFormControl({
        id: 'momMaterial',
        name: "{{momMaterial_d04b14ec_9dqh}}",
        binding: 'momMaterial',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterial: FormControl;

    @NgFormControl({
        id: 'momHeatPreservation',
        name: "{{momHeatPreservation_e1e18960_oecc}}",
        binding: 'momHeatPreservation',
        updateOn: 'blur',
        defaultI18nValue: '保温温度',
    })
    momHeatPreservation: FormControl;

    @NgFormControl({
        id: 'momUpperLimit',
        name: "{{momUpperLimit_3d0bbc27_8njn}}",
        binding: 'momUpperLimit',
        updateOn: 'blur',
        defaultI18nValue: '上限温度',
    })
    momUpperLimit: FormControl;

    @NgFormControl({
        id: 'momLowerLimit',
        name: "{{momLowerLimit_4d41dbb3_vfoz}}",
        binding: 'momLowerLimit',
        updateOn: 'blur',
        defaultI18nValue: '下限温度',
    })
    momLowerLimit: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_b6b04d67_rzxw}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momAddTime',
        name: "{{momAddTime_8f066ec1_hwj8}}",
        binding: 'momAddTime',
        updateOn: 'blur',
        defaultI18nValue: '允许增加时间',
    })
    momAddTime: FormControl;

    @NgFormControl({
        id: 'momState',
        name: "{{momState_68098d8f_ij7w}}",
        binding: 'momState',
        updateOn: 'change',
        defaultI18nValue: '状态',
    })
    momState: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_24bbcdb8_5jf1}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_24bbcdb8_ea53}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momWorkshop.momWorkshop_MomFactoryName',
        name: "{{momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j}}",
        binding: 'momWorkshop.momWorkshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momWorkshop_MomWorkshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momInStoveTemp',
        name: "{{momInStoveTemp_53f9997a_gjhn}}",
        binding: 'momInStoveTemp',
        updateOn: 'blur',
        defaultI18nValue: '入炉温度',
    })
    momInStoveTemp: FormControl;

    @NgFormControl({
        id: 'momInterrogSpeed',
        name: "{{momInterrogSpeed_04b76c59_8h77}}",
        binding: 'momInterrogSpeed',
        updateOn: 'blur',
        defaultI18nValue: '升温速度',
    })
    momInterrogSpeed: FormControl;

    @NgFormControl({
        id: 'momHoldingTime',
        name: "{{momHoldingTime_5e3202f1_wj4b}}",
        binding: 'momHoldingTime',
        updateOn: 'blur',
        defaultI18nValue: '保温时间',
    })
    momHoldingTime: FormControl;

    @NgFormControl({
        id: 'momCoolingRate',
        name: "{{momCoolingRate_6f579b70_6zrt}}",
        binding: 'momCoolingRate',
        updateOn: 'blur',
        defaultI18nValue: '降温速度',
    })
    momCoolingRate: FormControl;

    @NgFormControl({
        id: 'momCoolingType',
        name: "{{momCoolingType_c2abfc0a_jd9e}}",
        binding: 'momCoolingType',
        updateOn: 'blur',
        defaultI18nValue: '冷却方式',
    })
    momCoolingType: FormControl;

    @NgFormControl({
        id: 'momOutStoveTemp',
        name: "{{momOutStoveTemp_d60ee12d_kv03}}",
        binding: 'momOutStoveTemp',
        updateOn: 'blur',
        defaultI18nValue: '出炉温度',
    })
    momOutStoveTemp: FormControl;

    @NgFormControl({
        id: 'mompdfFile.fileName',
        name: "{{mompdfFile_FileName_78ef666a_uas0}}",
        binding: 'mompdfFile.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
    })
    mompdfFile_FileName: FormControl;

}