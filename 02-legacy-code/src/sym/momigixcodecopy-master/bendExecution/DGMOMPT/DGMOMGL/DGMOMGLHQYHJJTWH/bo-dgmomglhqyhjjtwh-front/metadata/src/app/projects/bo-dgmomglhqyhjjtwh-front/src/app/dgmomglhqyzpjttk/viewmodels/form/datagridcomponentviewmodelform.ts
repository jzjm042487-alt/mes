
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '装配简图',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'diagramName',
        name: "{{diagramName_f4dc733f_5zew}}",
        binding: 'diagramName',
        updateOn: 'blur',
        defaultI18nValue: '简图名称',
    })
    diagramName: FormControl;

    @NgFormControl({
        id: 'diagramCode',
        name: "{{diagramCode_1a1fe30e_lfoo}}",
        binding: 'diagramCode',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
    })
    diagramCode: FormControl;

    @NgFormControl({
        id: 'diagramFileimg',
        name: "{{diagramFileimg_0860ee7b_p14a}}",
        binding: 'diagramFileimg',
        updateOn: 'blur',
        defaultI18nValue: '简图图片',
    })
    diagramFileimg: FormControl;

}