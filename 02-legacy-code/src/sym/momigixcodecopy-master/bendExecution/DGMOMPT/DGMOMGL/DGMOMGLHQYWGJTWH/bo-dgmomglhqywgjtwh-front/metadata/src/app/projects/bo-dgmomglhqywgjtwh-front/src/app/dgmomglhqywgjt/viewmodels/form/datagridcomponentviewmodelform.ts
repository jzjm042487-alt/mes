
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '弯管简图维护',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'mombendCode',
        name: "{{mombendCode_5f608d9a_neyq}}",
        binding: 'mombendCode',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
    })
    mombendCode: FormControl;

    @NgFormControl({
        id: 'mombendName',
        name: "{{mombendName_b315fa17_3sev}}",
        binding: 'mombendName',
        updateOn: 'blur',
        defaultI18nValue: '简图名称',
    })
    mombendName: FormControl;

    @NgFormControl({
        id: 'momImg',
        name: "{{momImg_a1e0bc80_jqs8}}",
        binding: 'momImg',
        updateOn: 'blur',
        defaultI18nValue: '简图图片',
    })
    momImg: FormControl;

    @NgFormControl({
        id: 'momTemplateValue',
        name: "{{momTemplateValue_8e3d248f_85iu}}",
        binding: 'momTemplateValue',
        updateOn: 'change',
        defaultI18nValue: '模板取值',
    })
    momTemplateValue: FormControl;

}