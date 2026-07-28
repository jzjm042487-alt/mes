
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '质检报告路径配置表',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_e0830959_wppm}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_e0830959_22qv}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_e0830959_q8ko}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_e0830959_y9e3}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momQcFormId',
        name: "{{momQcFormId_6f945c82_4lx6}}",
        binding: 'momQcFormId',
        updateOn: 'blur',
        defaultI18nValue: '质检表单ID',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momQcFormId: FormControl;

    @NgFormControl({
        id: 'momQcFormName',
        name: "{{momQcFormName_6cd3e2d3_qeix}}",
        binding: 'momQcFormName',
        updateOn: 'blur',
        defaultI18nValue: '质检表单名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momQcFormName: FormControl;

    @NgFormControl({
        id: 'momVisitUrl',
        name: "{{momVisitUrl_d432eb7f_tbho}}",
        binding: 'momVisitUrl',
        updateOn: 'blur',
        defaultI18nValue: '访问路径',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momVisitUrl: FormControl;

}