
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '101模具管理',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTemplateName',
        name: "{{momTemplateName_8c0b78a4_6wlm}}",
        binding: 'momTemplateName',
        updateOn: 'blur',
        defaultI18nValue: '名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTemplateName: FormControl;

    @NgFormControl({
        id: 'momDrawingNumber',
        name: "{{momDrawingNumber_7683fc3d_6z1i}}",
        binding: 'momDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momContent',
        name: "{{momContent_86d17110_z76b}}",
        binding: 'momContent',
        updateOn: 'blur',
        defaultI18nValue: '内容说明',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momContent: FormControl;

    @NgFormControl({
        id: 'momDateInclusion',
        name: "{{momDateInclusion_faddfbd6_cri3}}",
        binding: 'momDateInclusion',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '收录日期',
    })
    momDateInclusion: FormControl;

    @NgFormControl({
        id: 'momCombinedEquipment',
        name: "{{momCombinedEquipment_250c8845_piq7}}",
        binding: 'momCombinedEquipment',
        updateOn: 'change',
        defaultI18nValue: '联用设备',
    })
    momCombinedEquipment: FormControl;

}