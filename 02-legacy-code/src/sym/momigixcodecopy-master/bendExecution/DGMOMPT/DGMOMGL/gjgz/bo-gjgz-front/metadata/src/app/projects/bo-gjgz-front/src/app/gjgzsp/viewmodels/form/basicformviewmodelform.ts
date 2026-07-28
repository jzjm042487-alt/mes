
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工具工装出入库表',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDocumentTime_c5788ff4_43wr',
        name: "{{momDocumentTime_c5788ff4_43wr}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momHandledBy_68bf130f_xnbl',
        name: "{{momHandledBy_68bf130f_xnbl}}",
        binding: 'momHandledBy',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHandledBy: FormControl;

    @NgFormControl({
        id: 'momNumber_c5997129_efn3',
        name: "{{momNumber_c5997129_efn3}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momNumber: FormControl;

}