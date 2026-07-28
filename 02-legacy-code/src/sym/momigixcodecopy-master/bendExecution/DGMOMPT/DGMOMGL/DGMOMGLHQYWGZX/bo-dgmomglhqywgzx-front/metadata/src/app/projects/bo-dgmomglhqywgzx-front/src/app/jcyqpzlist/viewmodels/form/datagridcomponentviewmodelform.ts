
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '检测仪器配置',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'workshop.workshop_MomFactoryName',
        name: "{{workshop_workshop_MomFactoryName_0f7d2e32_iyno}}",
        binding: 'workshop.workshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '车间名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    workshop_workshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'detectionType',
        name: "{{detectionType_6dc6a4ef_hdqf}}",
        binding: 'detectionType',
        updateOn: 'change',
        defaultI18nValue: '检测类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    detectionType: FormControl;

    @NgFormControl({
        id: 'lastDetectionTime',
        name: "{{lastDetectionTime_36f981f7_szrr}}",
        binding: 'lastDetectionTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '上次检定时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    lastDetectionTime: FormControl;

    @NgFormControl({
        id: 'validityPeriod',
        name: "{{validityPeriod_101e822f_8p6b}}",
        binding: 'validityPeriod',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    validityPeriod: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_d0c78e88_962s}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_d0c78e88_849f}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_d0c78e88_5mwa}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_d0c78e88_htgr}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'testingInstrumCode',
        name: "{{testingInstrumCode_7544312a_1fuk}}",
        binding: 'testingInstrumCode',
        updateOn: 'blur',
        defaultI18nValue: '仪器编码',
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
    testingInstrumCode: FormControl;

    @NgFormControl({
        id: 'testingInstrumName',
        name: "{{testingInstrumName_fe4e0908_o5u3}}",
        binding: 'testingInstrumName',
        updateOn: 'blur',
        defaultI18nValue: '仪器名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    testingInstrumName: FormControl;

    @NgFormControl({
        id: 'testingInstrumType',
        name: "{{testingInstrumType_bb181d07_g5ni}}",
        binding: 'testingInstrumType',
        updateOn: 'blur',
        defaultI18nValue: '仪器型号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    testingInstrumType: FormControl;

    @NgFormControl({
        id: 'momSerialNumber',
        name: "{{momSerialNumber_b3f659a0_f76k}}",
        binding: 'momSerialNumber',
        updateOn: 'blur',
        defaultI18nValue: '顺序号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSerialNumber: FormControl;

    @NgFormControl({
        id: 'momHardCompe',
        name: "{{momHardCompe_9aa298dd_ceu6}}",
        binding: 'momHardCompe',
        updateOn: 'change',
        defaultI18nValue: '是否硬度补偿',
    })
    momHardCompe: FormControl;

    @NgFormControl({
        id: 'momBPZJ',
        name: "{{momBPZJ_dd22dd8e_d0cv}}",
        binding: 'momBPZJ',
        updateOn: 'blur',
        defaultI18nValue: '表盘直径',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momBPZJ: FormControl;

    @NgFormControl({
        id: 'momBPJD',
        name: "{{momBPJD_0226634e_hqyk}}",
        binding: 'momBPJD',
        updateOn: 'blur',
        defaultI18nValue: '表盘精度',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momBPJD: FormControl;

    @NgFormControl({
        id: 'momYBLC',
        name: "{{momYBLC_0d212f62_fgix}}",
        binding: 'momYBLC',
        updateOn: 'blur',
        defaultI18nValue: '仪表量程',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momYBLC: FormControl;

    @NgFormControl({
        id: 'momYDJLX',
        name: "{{momYDJLX_d4cbade1_kpcl}}",
        binding: 'momYDJLX',
        updateOn: 'change',
        defaultI18nValue: '硬度计类型',
    })
    momYDJLX: FormControl;

}