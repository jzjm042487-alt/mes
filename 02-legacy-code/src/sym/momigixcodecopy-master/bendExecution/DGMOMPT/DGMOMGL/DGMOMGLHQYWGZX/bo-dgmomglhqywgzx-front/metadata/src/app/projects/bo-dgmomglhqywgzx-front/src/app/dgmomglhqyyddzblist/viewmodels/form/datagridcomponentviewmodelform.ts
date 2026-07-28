
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '硬度对照表',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterial',
        name: "{{momMaterial_f81267d5_9t90}}",
        binding: 'momMaterial',
        updateOn: 'blur',
        defaultI18nValue: '材质规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterial: FormControl;

    @NgFormControl({
        id: 'momCorrectedValue',
        name: "{{momCorrectedValue_67080233_rjay}}",
        binding: 'momCorrectedValue',
        updateOn: 'blur',
        defaultI18nValue: '修正值',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCorrectedValue: FormControl;

    @NgFormControl({
        id: 'momMcscz1',
        name: "{{momMcscz1_efff0c9f_httx}}",
        binding: 'momMcscz1',
        updateOn: 'blur',
        valueChanged: 'momMcscz1FieldValueChanged',
        defaultI18nValue: '母材实测值HB',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMcscz1: FormControl;

    @NgFormControl({
        id: 'momMcpjz1',
        name: "{{momMcpjz1_d52e4416_8j75}}",
        binding: 'momMcpjz1',
        updateOn: 'blur',
        defaultI18nValue: '母材平均值HB',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMcpjz1: FormControl;

    @NgFormControl({
        id: 'momMcscz2',
        name: "{{momMcscz2_893c2bfe_xc2t}}",
        binding: 'momMcscz2',
        updateOn: 'blur',
        valueChanged: 'momMcscz1FieldValueChanged',
        defaultI18nValue: '母材实测值HBHLD',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMcscz2: FormControl;

    @NgFormControl({
        id: 'momMcpjz2',
        name: "{{momMcpjz2_9afe0333_hg30}}",
        binding: 'momMcpjz2',
        updateOn: 'blur',
        defaultI18nValue: '母材平均值HBHLD',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMcpjz2: FormControl;

}