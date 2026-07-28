
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '设备类型',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCategoryCode',
        name: "{{momCategoryCode_af009806_x8nf}}",
        binding: 'momCategoryCode',
        updateOn: 'blur',
        defaultI18nValue: '类别编码',
    })
    momCategoryCode: FormControl;

    @NgFormControl({
        id: 'momCategoryName',
        name: "{{momCategoryName_251f255b_5uwz}}",
        binding: 'momCategoryName',
        updateOn: 'blur',
        defaultI18nValue: '类别名称',
    })
    momCategoryName: FormControl;

    @NgFormControl({
        id: 'momFactory',
        name: "{{momFactory_460f61a4_vf0g}}",
        binding: 'momFactory',
        updateOn: 'blur',
        defaultI18nValue: '工厂',
    })
    momFactory: FormControl;

    @NgFormControl({
        id: 'momRemarks',
        name: "{{momRemarks_f4410793_722h}}",
        binding: 'momRemarks',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momRemarks: FormControl;

}