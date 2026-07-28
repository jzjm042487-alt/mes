
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备管理字典',
    enableValidate: true
})

@Injectable()
export class DetailFormComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWorkOrder_6234f4fb_96lg',
        name: "{{momWorkOrder_6234f4fb_96lg}}",
        binding: 'momWorkOrder',
        updateOn: 'blur',
        defaultI18nValue: '工序',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWorkOrder: FormControl;

    @NgFormControl({
        id: 'momStatisticalDi_0f2a92ed_e9b3',
        name: "{{momStatisticalDi_0f2a92ed_e9b3}}",
        binding: 'momStatisticalDi',
        updateOn: 'blur',
        defaultI18nValue: '节拍维度',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momStatisticalDi: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial1_fb11a2e3_modd',
        name: "{{momInfoMaterial1_fb11a2e3_modd}}",
        binding: 'momInfoMaterial1',
        updateOn: 'blur',
        defaultI18nValue: '材质1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInfoMaterial1: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial2_0c30b242_qund',
        name: "{{momInfoMaterial2_0c30b242_qund}}",
        binding: 'momInfoMaterial2',
        updateOn: 'blur',
        defaultI18nValue: '材质2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInfoMaterial2: FormControl;

}