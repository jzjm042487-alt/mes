
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '排班计划',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momRosterName',
        name: "{{momRosterName_fd5220a4_x214}}",
        binding: 'momRosterName',
        updateOn: 'blur',
        defaultI18nValue: '排班名称',
    })
    momRosterName: FormControl;

    @NgFormControl({
        id: 'momAffiliatedFactory',
        name: "{{momAffiliatedFactory_b3b1cee2_o1at}}",
        binding: 'momAffiliatedFactory',
        updateOn: 'blur',
        defaultI18nValue: '所属工厂',
    })
    momAffiliatedFactory: FormControl;

    @NgFormControl({
        id: 'momNameSchedulingTeam',
        name: "{{momNameSchedulingTeam_9331ca73_br5b}}",
        binding: 'momNameSchedulingTeam',
        updateOn: 'blur',
        defaultI18nValue: '排班班组名称',
    })
    momNameSchedulingTeam: FormControl;

    @NgFormControl({
        id: 'momShiftScheduling',
        name: "{{momShiftScheduling_cf5a2154_xsik}}",
        binding: 'momShiftScheduling',
        updateOn: 'blur',
        defaultI18nValue: '排班班次',
    })
    momShiftScheduling: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_749f4221_ktnt}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_749f4221_pvfq}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_749f4221_3gbo}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_749f4221_pfsx}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}