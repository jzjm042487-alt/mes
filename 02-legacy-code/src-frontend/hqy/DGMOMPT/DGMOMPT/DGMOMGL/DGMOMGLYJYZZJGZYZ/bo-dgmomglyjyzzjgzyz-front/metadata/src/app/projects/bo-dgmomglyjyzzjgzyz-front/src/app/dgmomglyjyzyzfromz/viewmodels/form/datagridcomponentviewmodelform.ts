
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '作业组管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momJobGroupCode',
        name: "{{momJobGroupCode_bb9719c3_hk2m}}",
        binding: 'momJobGroupCode',
        updateOn: 'blur',
        defaultI18nValue: '作业组编码',
    })
    momJobGroupCode: FormControl;

    @NgFormControl({
        id: 'momJobGroupName',
        name: "{{momJobGroupName_c1ac771c_ld9i}}",
        binding: 'momJobGroupName',
        updateOn: 'blur',
        defaultI18nValue: '作业组名称',
    })
    momJobGroupName: FormControl;

    @NgFormControl({
        id: 'momFactoryName.momFactoryName_MomFactoryName',
        name: "{{momFactoryName_MomFactoryName_MomFactoryName_f11f45eb_bk23}}",
        binding: 'momFactoryName.momFactoryName_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momFactoryName_MomFactoryName_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_be4eb777_s430}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_be4eb777_p061}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_be4eb777_w7zd}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_be4eb777_wcrn}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}