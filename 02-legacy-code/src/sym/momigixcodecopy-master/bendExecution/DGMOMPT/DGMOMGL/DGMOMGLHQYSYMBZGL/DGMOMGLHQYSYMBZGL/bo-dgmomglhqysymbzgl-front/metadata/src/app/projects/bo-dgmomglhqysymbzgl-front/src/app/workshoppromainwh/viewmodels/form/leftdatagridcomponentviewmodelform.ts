
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '车间工序维护',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'processCode',
        name: "{{processCode_57279468_i7vf}}",
        binding: 'processCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
    })
    processCode: FormControl;

    @NgFormControl({
        id: 'processName',
        name: "{{processName_2d924233_xt33}}",
        binding: 'processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    processName: FormControl;

    @NgFormControl({
        id: 'workHourMin',
        name: "{{workHourMin_cc0f0f3a_av5g}}",
        binding: 'workHourMin',
        updateOn: 'blur',
        defaultI18nValue: '工时公分',
    })
    workHourMin: FormControl;

    @NgFormControl({
        id: 'workHourMincoefficient',
        name: "{{workHourMincoefficient_24309f5b_21c9}}",
        binding: 'workHourMincoefficient',
        updateOn: 'blur',
        defaultI18nValue: '工时公分系数',
    })
    workHourMincoefficient: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_d5283599_wj33}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_d5283599_swx6}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_d5283599_aw6a}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_d5283599_7a8e}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}