
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '字典管理',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'dictionaryNumber',
        name: "{{dictionaryNumber_33cf995e_2rt4}}",
        binding: 'dictionaryNumber',
        updateOn: 'blur',
        defaultI18nValue: '字典编号',
    })
    dictionaryNumber: FormControl;

    @NgFormControl({
        id: 'dictionaryName',
        name: "{{dictionaryName_6183521f_1n40}}",
        binding: 'dictionaryName',
        updateOn: 'blur',
        defaultI18nValue: '字典名称',
    })
    dictionaryName: FormControl;

    @NgFormControl({
        id: 'dictionaryType',
        name: "{{dictionaryType_69b6198d_723s}}",
        binding: 'dictionaryType',
        updateOn: 'blur',
        defaultI18nValue: '字典类型',
    })
    dictionaryType: FormControl;

    @NgFormControl({
        id: 'dictionaryRemark',
        name: "{{dictionaryRemark_54f61362_twc5}}",
        binding: 'dictionaryRemark',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    dictionaryRemark: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_4f4c4b93_vk0s}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_4f4c4b93_h6be}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_4f4c4b93_m9re}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_4f4c4b93_1gc3}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'dictionaryStatus',
        name: "{{dictionaryStatus_273c5639_f1hv}}",
        binding: 'dictionaryStatus',
        updateOn: 'change',
        defaultI18nValue: '字典状态',
    })
    dictionaryStatus: FormControl;

}