
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊接简图图库',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'diagramName',
        name: "{{diagramName_ded3774b_n7uh}}",
        binding: 'diagramName',
        updateOn: 'blur',
        defaultI18nValue: '简图名称',
    })
    diagramName: FormControl;

    @NgFormControl({
        id: 'diagramCode',
        name: "{{diagramCode_ade9ac47_6258}}",
        binding: 'diagramCode',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
    })
    diagramCode: FormControl;

    @NgFormControl({
        id: 'diagramFileimg',
        name: "{{diagramFileimg_a0c966f8_te7m}}",
        binding: 'diagramFileimg',
        updateOn: 'blur',
        defaultI18nValue: '简图图片',
    })
    diagramFileimg: FormControl;

    @NgFormControl({
        id: 'momTemplateValue',
        name: "{{momTemplateValue_ffbabcc0_tyr8}}",
        binding: 'momTemplateValue',
        updateOn: 'change',
        defaultI18nValue: '模板取值',
    })
    momTemplateValue: FormControl;

}