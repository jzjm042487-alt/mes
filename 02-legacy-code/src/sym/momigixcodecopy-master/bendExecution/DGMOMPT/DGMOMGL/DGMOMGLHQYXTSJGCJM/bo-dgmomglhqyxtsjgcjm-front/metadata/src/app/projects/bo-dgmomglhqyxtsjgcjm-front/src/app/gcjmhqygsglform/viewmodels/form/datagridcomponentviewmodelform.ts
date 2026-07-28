
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '公司管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCompanyCode',
        name: "{{momCompanyCode_65b2d74e_2kux}}",
        binding: 'momCompanyCode',
        updateOn: 'blur',
        defaultI18nValue: '公司编码',
    })
    momCompanyCode: FormControl;

    @NgFormControl({
        id: 'momCompanyName',
        name: "{{momCompanyName_778f70fd_a99b}}",
        binding: 'momCompanyName',
        updateOn: 'blur',
        defaultI18nValue: '公司名称',
    })
    momCompanyName: FormControl;

    @NgFormControl({
        id: 'momCompanyAddress',
        name: "{{momCompanyAddress_5eed04c3_4gve}}",
        binding: 'momCompanyAddress',
        updateOn: 'blur',
        defaultI18nValue: '公司地址',
    })
    momCompanyAddress: FormControl;

    @NgFormControl({
        id: 'momCompanyTel',
        name: "{{momCompanyTel_f9178cd0_ukqn}}",
        binding: 'momCompanyTel',
        updateOn: 'blur',
        defaultI18nValue: '公司电话',
    })
    momCompanyTel: FormControl;

    @NgFormControl({
        id: 'momCompanyType',
        name: "{{momCompanyType_09e4e668_vt5e}}",
        binding: 'momCompanyType',
        updateOn: 'change',
        defaultI18nValue: '公司类型',
    })
    momCompanyType: FormControl;

    @NgFormControl({
        id: 'momCreate.createdBy',
        name: "{{momCreate_CreatedBy_f9f5a9bf_zhov}}",
        binding: 'momCreate.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreate_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreate.createdOn',
        name: "{{momCreate_CreatedOn_f9f5a9bf_rhht}}",
        binding: 'momCreate.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreate_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreate.lastChangedBy',
        name: "{{momCreate_LastChangedBy_f9f5a9bf_w505}}",
        binding: 'momCreate.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreate_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreate.lastChangedOn',
        name: "{{momCreate_LastChangedOn_f9f5a9bf_5bta}}",
        binding: 'momCreate.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreate_LastChangedOn: FormControl;

}