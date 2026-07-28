
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '实动工时配置',
    enableValidate: true
})

@Injectable()
export class Modalcontainer4102hqysdgspzcardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'processName_fb5bcb45_flcw',
        name: "{{modalcontainer_4102_hqysdgspzcard_processName_fb5bcb45_flcw}}",
        binding: 'processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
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
    processName: FormControl;

    @NgFormControl({
        id: 'processCode_7b742922_smos',
        name: "{{modalcontainer_4102_hqysdgspzcard_processCode_7b742922_smos}}",
        binding: 'processCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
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
    processCode: FormControl;

    @NgFormControl({
        id: 'workshop_Workshop_MomFactoryName_e04de722_tjto',
        name: "{{modalcontainer_4102_hqysdgspzcard_workshop_Workshop_MomFactoryName_e04de722_tjto}}",
        binding: 'workshop.workshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    workshop_Workshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'type_a28670ca_reh5',
        name: "{{modalcontainer_4102_hqysdgspzcard_type_a28670ca_reh5}}",
        binding: 'type',
        updateOn: 'change',
        defaultI18nValue: '类型',
    })
    type: FormControl;

    @NgFormControl({
        id: 'workingDays_960294b3_zd28',
        name: "{{modalcontainer_4102_hqysdgspzcard_workingDays_960294b3_zd28}}",
        binding: 'workingDays',
        updateOn: 'blur',
        defaultI18nValue: '工作天数',
    })
    workingDays: FormControl;

    @NgFormControl({
        id: 'numberOfWorkers_a3911ccb_be50',
        name: "{{modalcontainer_4102_hqysdgspzcard_numberOfWorkers_a3911ccb_be50}}",
        binding: 'numberOfWorkers',
        updateOn: 'blur',
        defaultI18nValue: '作业人数',
    })
    numberOfWorkers: FormControl;

    @NgFormControl({
        id: 'dailyWorkingHours_6073720a_vm3r',
        name: "{{modalcontainer_4102_hqysdgspzcard_dailyWorkingHours_6073720a_vm3r}}",
        binding: 'dailyWorkingHours',
        updateOn: 'blur',
        defaultI18nValue: '每日工时',
    })
    dailyWorkingHours: FormControl;

    @NgFormControl({
        id: 'coefficient1_5a243d2b_scrp',
        name: "{{modalcontainer_4102_hqysdgspzcard_coefficient1_5a243d2b_scrp}}",
        binding: 'coefficient1',
        updateOn: 'blur',
        defaultI18nValue: '系数1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    coefficient1: FormControl;

    @NgFormControl({
        id: 'coefficient2_e1feef42_ae4u',
        name: "{{modalcontainer_4102_hqysdgspzcard_coefficient2_e1feef42_ae4u}}",
        binding: 'coefficient2',
        updateOn: 'blur',
        defaultI18nValue: '系数2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    coefficient2: FormControl;

    @NgFormControl({
        id: 'coefficient3_da779760_fef1',
        name: "{{modalcontainer_4102_hqysdgspzcard_coefficient3_da779760_fef1}}",
        binding: 'coefficient3',
        updateOn: 'blur',
        defaultI18nValue: '系数3',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    coefficient3: FormControl;

    @NgFormControl({
        id: 'processGroup_78e43918_b1uj',
        name: "{{modalcontainer_4102_hqysdgspzcard_processGroup_78e43918_b1uj}}",
        binding: 'processGroup',
        updateOn: 'blur',
        defaultI18nValue: '工序分组',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    processGroup: FormControl;

}