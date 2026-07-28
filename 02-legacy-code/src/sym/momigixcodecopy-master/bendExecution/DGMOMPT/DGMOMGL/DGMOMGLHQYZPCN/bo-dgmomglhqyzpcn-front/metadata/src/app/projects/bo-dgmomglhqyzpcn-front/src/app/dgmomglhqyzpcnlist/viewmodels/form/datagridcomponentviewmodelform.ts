
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '装配产能',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWeldingScreensNumber',
        name: "{{momWeldingScreensNumber_c35e1405_n93m}}",
        binding: 'momWeldingScreensNumber',
        updateOn: 'blur',
        defaultI18nValue: '7跨装焊屏数',
    })
    momWeldingScreensNumber: FormControl;

    @NgFormControl({
        id: 'momSingleScreenTime',
        name: "{{momSingleScreenTime_343f81f1_33qu}}",
        binding: 'momSingleScreenTime',
        updateOn: 'blur',
        defaultI18nValue: '单屏组装时间',
    })
    momSingleScreenTime: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_cc84c336_hgap}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_cc84c336_hrng}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_cc84c336_c7sr}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_cc84c336_d651}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_41825047_e7bh}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momLimitTurnsRange',
        name: "{{momLimitTurnsRange_f1d72b10_z89q}}",
        binding: 'momLimitTurnsRange',
        updateOn: 'blur',
        defaultI18nValue: '圈数范围',
    })
    momLimitTurnsRange: FormControl;

}