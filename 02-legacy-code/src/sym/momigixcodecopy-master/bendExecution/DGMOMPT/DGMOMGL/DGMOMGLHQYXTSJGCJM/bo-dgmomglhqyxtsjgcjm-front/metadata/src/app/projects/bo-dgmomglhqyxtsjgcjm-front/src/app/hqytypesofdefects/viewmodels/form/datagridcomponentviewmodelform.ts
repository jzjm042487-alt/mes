
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '缺陷种类维护',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'defectCode',
        name: "{{defectCode_1544f9ea_mb13}}",
        binding: 'defectCode',
        updateOn: 'blur',
        defaultI18nValue: '缺陷代号',
    })
    defectCode: FormControl;

    @NgFormControl({
        id: 'defectType',
        name: "{{defectType_696a2735_frcd}}",
        binding: 'defectType',
        updateOn: 'blur',
        defaultI18nValue: '缺陷种类',
    })
    defectType: FormControl;

    @NgFormControl({
        id: 'momCreate.createdBy',
        name: "{{momCreate_CreatedBy_75e392d1_02v4}}",
        binding: 'momCreate.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreate_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreate.createdOn',
        name: "{{momCreate_CreatedOn_75e392d1_byzj}}",
        binding: 'momCreate.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreate_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreate.lastChangedBy',
        name: "{{momCreate_LastChangedBy_75e392d1_9ulg}}",
        binding: 'momCreate.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreate_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreate.lastChangedOn',
        name: "{{momCreate_LastChangedOn_75e392d1_y7sx}}",
        binding: 'momCreate.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreate_LastChangedOn: FormControl;

}