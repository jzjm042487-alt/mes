
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '质量检验部宣传栏主表',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'id',
        name: "{{id_c1dbe577_0dl2}}",
        binding: 'id',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    id: FormControl;

    @NgFormControl({
        id: 'version',
        name: "{{version_a3c9d894_w1ka}}",
        binding: 'version',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '版本',
    })
    version: FormControl;

    @NgFormControl({
        id: 'billStatus.billState',
        name: "{{billStatus_BillState_4c40162c_r690}}",
        binding: 'billStatus.billState',
        updateOn: 'change',
        defaultI18nValue: '状态',
    })
    billStatus_BillState: FormControl;

    @NgFormControl({
        id: 'processInstance.processInstance',
        name: "{{processInstance_ProcessInstance_4a862586_ir5z}}",
        binding: 'processInstance.processInstance',
        updateOn: 'blur',
        defaultI18nValue: '流程实例',
    })
    processInstance_ProcessInstance: FormControl;

    @NgFormControl({
        id: 'momDataState',
        name: "{{momDataState_059a8f33_mqua}}",
        binding: 'momDataState',
        updateOn: 'change',
        defaultI18nValue: '数据状态(0:有效，1:无效)',
    })
    momDataState: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_041b5ada_6du9}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_041b5ada_wwa8}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_041b5ada_2hfd}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_041b5ada_cgl9}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdById',
        name: "{{momCreateEdit_CreatedById_041b5ada_vgoh}}",
        binding: 'momCreateEdit.createdById',
        updateOn: 'blur',
        defaultI18nValue: '创建人ID',
    })
    momCreateEdit_CreatedById: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedById',
        name: "{{momCreateEdit_LastChangedById_041b5ada_nspe}}",
        binding: 'momCreateEdit.lastChangedById',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人ID',
    })
    momCreateEdit_LastChangedById: FormControl;

    @NgFormControl({
        id: 'momTitle',
        name: "{{momTitle_51613f01_tjc8}}",
        binding: 'momTitle',
        updateOn: 'blur',
        defaultI18nValue: '标题',
    })
    momTitle: FormControl;

    @NgFormControl({
        id: 'momModelSort',
        name: "{{momModelSort_564ac317_jiui}}",
        binding: 'momModelSort',
        updateOn: 'blur',
        defaultI18nValue: '模块标识',
    })
    momModelSort: FormControl;

}