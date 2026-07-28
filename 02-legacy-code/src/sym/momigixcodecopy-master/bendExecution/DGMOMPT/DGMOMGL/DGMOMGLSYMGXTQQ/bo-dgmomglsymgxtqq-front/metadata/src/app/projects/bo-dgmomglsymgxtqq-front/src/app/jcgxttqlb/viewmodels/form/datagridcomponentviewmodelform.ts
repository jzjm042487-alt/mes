
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '接长工序提前期',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_7476289c_3531}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momProcesCate',
        name: "{{momProcesCate_5a4f9b25_oqns}}",
        binding: 'momProcesCate',
        updateOn: 'change',
        defaultI18nValue: '加工类别',
    })
    momProcesCate: FormControl;

    @NgFormControl({
        id: 'momLeadTime',
        name: "{{momLeadTime_4798344e_8ity}}",
        binding: 'momLeadTime',
        updateOn: 'blur',
        defaultI18nValue: '提前期(天)',
    })
    momLeadTime: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_df6b91db_tkuh}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_df6b91db_wccu}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_df6b91db_6mbu}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_df6b91db_u66v}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momWallThickrange',
        name: "{{momWallThickrange_fcf30c4f_1pbz}}",
        binding: 'momWallThickrange',
        updateOn: 'blur',
        defaultI18nValue: '壁厚范围',
    })
    momWallThickrange: FormControl;

}