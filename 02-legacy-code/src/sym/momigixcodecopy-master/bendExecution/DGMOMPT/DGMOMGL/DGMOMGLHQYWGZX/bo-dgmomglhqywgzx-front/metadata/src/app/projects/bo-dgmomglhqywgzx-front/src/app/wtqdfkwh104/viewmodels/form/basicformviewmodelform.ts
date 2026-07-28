
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '104问题清单反馈表',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x',
        name: "{{momWorkshopId_MomWorkshopId_MomFactoryName_2bad8f76_f79x}}",
        binding: 'momWorkshopId.momWorkshopId_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '责任部门',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWorkshopId_MomWorkshopId_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momCodeNumber_a7eed045_5ee7',
        name: "{{momCodeNumber_a7eed045_5ee7}}",
        binding: 'momCodeNumber',
        updateOn: 'blur',
        defaultI18nValue: '质量问题编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCodeNumber: FormControl;

    @NgFormControl({
        id: 'momJobNumber_1ab4c28b_a46p',
        name: "{{momJobNumber_1ab4c28b_a46p}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momPartNumber_26ee2864_ju0j',
        name: "{{momPartNumber_26ee2864_ju0j}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'inspectionProcess_817b23a3_81t8',
        name: "{{inspectionProcess_817b23a3_81t8}}",
        binding: 'inspectionProcess',
        updateOn: 'blur',
        defaultI18nValue: '检查工序',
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
    inspectionProcess: FormControl;

    @NgFormControl({
        id: 'problemDescription_18cc4040_w0gj',
        name: "{{problemDescription_18cc4040_w0gj}}",
        binding: 'problemDescription',
        updateOn: 'blur',
        defaultI18nValue: '问题描述',
    })
    problemDescription: FormControl;

    @NgFormControl({
        id: 'momChecker_d27b6b4f_3owl',
        name: "{{momChecker_d27b6b4f_3owl}}",
        binding: 'momChecker',
        updateOn: 'blur',
        defaultI18nValue: '检查员',
    })
    momChecker: FormControl;

    @NgFormControl({
        id: 'momCheckTime_04ba981a_f1zd',
        name: "{{momCheckTime_04ba981a_f1zd}}",
        binding: 'momCheckTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '检查时间',
    })
    momCheckTime: FormControl;

    @NgFormControl({
        id: 'rectificationMeasures_d98dafd2_7bbu',
        name: "{{rectificationMeasures_d98dafd2_7bbu}}",
        binding: 'rectificationMeasures',
        updateOn: 'blur',
        defaultI18nValue: '整改措施',
    })
    rectificationMeasures: FormControl;

    @NgFormControl({
        id: 'handlingSituation_d1cd4124_vkw3',
        name: "{{handlingSituation_d1cd4124_vkw3}}",
        binding: 'handlingSituation',
        updateOn: 'blur',
        defaultI18nValue: '处理情况',
    })
    handlingSituation: FormControl;

}