
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '系统用户',
    enableValidate: false
})

@Injectable()
export class Modalcontainer6481userconnectcardDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'name',
        name: "{{modalcontainer_6481_userconnectcard_name_0dc0b2e1_g6n9}}",
        binding: 'name',
        updateOn: 'blur',
        defaultI18nValue: '用户名称',
    })
    name: FormControl;

    @NgFormControl({
        id: 'code',
        name: "{{modalcontainer_6481_userconnectcard_code_61a848ed_548t}}",
        binding: 'code',
        updateOn: 'blur',
        defaultI18nValue: '用户编号',
    })
    code: FormControl;

    @NgFormControl({
        id: 'curGroup',
        name: "{{modalcontainer_6481_userconnectcard_curGroup_36f1ba3b_ihyv}}",
        binding: 'curGroup',
        updateOn: 'blur',
        defaultI18nValue: '当前分组',
    })
    curGroup: FormControl;

    @NgFormControl({
        id: 'orgName',
        name: "{{modalcontainer_6481_userconnectcard_orgName_db8e5d83_wvw3}}",
        binding: 'orgName',
        updateOn: 'blur',
        defaultI18nValue: '组织岗位名称',
    })
    orgName: FormControl;

}