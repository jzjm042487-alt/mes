
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工序可用时间维护',
    enableValidate: true
})

@Injectable()
export class Modalcontainer9300processstimecardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'processName_81d8d326_d2g3',
        name: "{{modalcontainer_9300_processstimecard_processName_81d8d326_d2g3}}",
        binding: 'processName',
        updateOn: 'change',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    processName: FormControl;

    @NgFormControl({
        id: 'processType_9bc7f694_e592',
        name: "{{modalcontainer_9300_processstimecard_processType_9bc7f694_e592}}",
        binding: 'processType',
        updateOn: 'change',
        defaultI18nValue: '工序类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    processType: FormControl;

    @NgFormControl({
        id: 'numberOfDevices_2e948b09_f361',
        name: "{{modalcontainer_9300_processstimecard_numberOfDevices_2e948b09_f361}}",
        binding: 'numberOfDevices',
        updateOn: 'blur',
        defaultI18nValue: '设备台数',
    })
    numberOfDevices: FormControl;

    @NgFormControl({
        id: 'classes_8f1a7274_c9qw',
        name: "{{modalcontainer_9300_processstimecard_classes_8f1a7274_c9qw}}",
        binding: 'classes',
        updateOn: 'change',
        defaultI18nValue: '班次',
    })
    classes: FormControl;

    @NgFormControl({
        id: 'classesTime_76daa87a_d3e4',
        name: "{{modalcontainer_9300_processstimecard_classesTime_76daa87a_d3e4}}",
        binding: 'classesTime',
        updateOn: 'blur',
        defaultI18nValue: '每班时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    classesTime: FormControl;

    @NgFormControl({
        id: 'classesNumber_644ef05b_iqws',
        name: "{{modalcontainer_9300_processstimecard_classesNumber_644ef05b_iqws}}",
        binding: 'classesNumber',
        updateOn: 'blur',
        defaultI18nValue: '班组数量',
    })
    classesNumber: FormControl;

}