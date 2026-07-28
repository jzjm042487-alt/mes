
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备管理字典',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWorkOrder',
        name: "{{momWorkOrder_6234f4fb_twu1}}",
        binding: 'momWorkOrder',
        updateOn: 'blur',
        defaultI18nValue: '工序',
    })
    momWorkOrder: FormControl;

    @NgFormControl({
        id: 'momStatisticalDi',
        name: "{{momStatisticalDi_0f2a92ed_xoru}}",
        binding: 'momStatisticalDi',
        updateOn: 'blur',
        defaultI18nValue: '节拍维度',
    })
    momStatisticalDi: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial1',
        name: "{{momInfoMaterial1_fb11a2e3_6ube}}",
        binding: 'momInfoMaterial1',
        updateOn: 'blur',
        defaultI18nValue: '材质1',
    })
    momInfoMaterial1: FormControl;

    @NgFormControl({
        id: 'momInfoMaterial2',
        name: "{{momInfoMaterial2_0c30b242_9dpr}}",
        binding: 'momInfoMaterial2',
        updateOn: 'blur',
        defaultI18nValue: '材质2',
    })
    momInfoMaterial2: FormControl;

}