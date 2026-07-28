
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '问题清单反馈表',
    enableValidate: true
})

@Injectable()
export class DetailFormComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momProblemNumber_7a9969ff_6lio',
        name: "{{momProblemNumber_7a9969ff_6lio}}",
        binding: 'momProblemNumber',
        updateOn: 'blur',
        defaultI18nValue: '问题清单号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProblemNumber: FormControl;

    @NgFormControl({
        id: 'momPartNumber_ca0d805d_qzsh',
        name: "{{momPartNumber_ca0d805d_qzsh}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'momQuestion_76eb9b6d_zvoz',
        name: "{{momQuestion_76eb9b6d_zvoz}}",
        binding: 'momQuestion',
        updateOn: 'blur',
        defaultI18nValue: '问题',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momQuestion: FormControl;

    @NgFormControl({
        id: 'momDescription_b1ff3411_tnwf',
        name: "{{momDescription_b1ff3411_tnwf}}",
        binding: 'momDescription',
        updateOn: 'blur',
        defaultI18nValue: '问题描述',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDescription: FormControl;

    @NgFormControl({
        id: 'suggestedHandMethod_130a651f_5dwj',
        name: "{{suggestedHandMethod_130a651f_5dwj}}",
        binding: 'suggestedHandMethod',
        updateOn: 'blur',
        defaultI18nValue: '建议处理方式',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    suggestedHandMethod: FormControl;

    @NgFormControl({
        id: 'proposeWorkshop_f0a6b19c_f3lb',
        name: "{{proposeWorkshop_f0a6b19c_f3lb}}",
        binding: 'proposeWorkshop',
        updateOn: 'blur',
        defaultI18nValue: '提出车间',
    })
    proposeWorkshop: FormControl;

    @NgFormControl({
        id: 'proposer_4558557d_ia44',
        name: "{{proposer_4558557d_ia44}}",
        binding: 'proposer',
        updateOn: 'blur',
        defaultI18nValue: '提出人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    proposer: FormControl;

    @NgFormControl({
        id: 'proposeTime_5efa5cc6_v3zc',
        name: "{{proposeTime_5efa5cc6_v3zc}}",
        binding: 'proposeTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '提出时间',
    })
    proposeTime: FormControl;

    @NgFormControl({
        id: 'partName_f25e4959_zo5r',
        name: "{{partName_f25e4959_zo5r}}",
        binding: 'partName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    partName: FormControl;

}