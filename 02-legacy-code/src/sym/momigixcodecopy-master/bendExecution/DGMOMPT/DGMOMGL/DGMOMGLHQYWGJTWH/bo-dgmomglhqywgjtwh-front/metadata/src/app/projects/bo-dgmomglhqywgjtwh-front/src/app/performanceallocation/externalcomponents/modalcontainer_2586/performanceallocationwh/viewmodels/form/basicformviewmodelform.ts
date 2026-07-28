
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '绩效配置',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2586performanceallocationwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'externalDiameter_d394ccf8_rzqa',
        name: "{{modalcontainer_2586_performanceallocationwh_externalDiameter_d394ccf8_rzqa}}",
        binding: 'externalDiameter',
        updateOn: 'blur',
        defaultI18nValue: '外径',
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
    externalDiameter: FormControl;

    @NgFormControl({
        id: 'wallThickness_758ee45a_f1za',
        name: "{{modalcontainer_2586_performanceallocationwh_wallThickness_758ee45a_f1za}}",
        binding: 'wallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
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
    wallThickness: FormControl;

    @NgFormControl({
        id: 'processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq',
        name: "{{modalcontainer_2586_performanceallocationwh_processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq}}",
        binding: 'processCorrelation.processCorrelation_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序关联',
    })
    processCorrelation_ProcessCorrelation_MomProcessName: FormControl;

    @NgFormControl({
        id: 'standardProcess_StandardProcess_MomProcessName_e989367b_wl5y',
        name: "{{modalcontainer_2586_performanceallocationwh_standardProcess_StandardProcess_MomProcessName_e989367b_wl5y}}",
        binding: 'standardProcess.standardProcess_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '标准工序',
    })
    standardProcess_StandardProcess_MomProcessName: FormControl;

    @NgFormControl({
        id: 'coefficient1_ef0d9229_vy49',
        name: "{{modalcontainer_2586_performanceallocationwh_coefficient1_ef0d9229_vy49}}",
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
        id: 'coefficient2_93fd5226_2z2t',
        name: "{{modalcontainer_2586_performanceallocationwh_coefficient2_93fd5226_2z2t}}",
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
        id: 'momLength_af65a7a9_b75m',
        name: "{{modalcontainer_2586_performanceallocationwh_momLength_af65a7a9_b75m}}",
        binding: 'momLength',
        updateOn: 'blur',
        defaultI18nValue: '长度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momLength: FormControl;

    @NgFormControl({
        id: 'momWidth_42722542_4jm9',
        name: "{{modalcontainer_2586_performanceallocationwh_momWidth_42722542_4jm9}}",
        binding: 'momWidth',
        updateOn: 'blur',
        defaultI18nValue: '宽度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWidth: FormControl;

    @NgFormControl({
        id: 'momHeight_d98c2813_pcym',
        name: "{{modalcontainer_2586_performanceallocationwh_momHeight_d98c2813_pcym}}",
        binding: 'momHeight',
        updateOn: 'blur',
        defaultI18nValue: '高度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHeight: FormControl;

}