
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班次管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momClassesCode',
        name: "{{momClassesCode_7d5d9126_yck0}}",
        binding: 'momClassesCode',
        updateOn: 'blur',
        defaultI18nValue: '班次编码',
    })
    momClassesCode: FormControl;

    @NgFormControl({
        id: 'momClassesName',
        name: "{{momClassesName_01b87da2_vnm4}}",
        binding: 'momClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次名称',
    })
    momClassesName: FormControl;

    @NgFormControl({
        id: 'momAttendanceStart',
        name: "{{momAttendanceStart_9aad5f95_9fs0}}",
        binding: 'momAttendanceStart',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '考勤开始时间',
    })
    momAttendanceStart: FormControl;

    @NgFormControl({
        id: 'momAttendanceEnd',
        name: "{{momAttendanceEnd_b6f72f0c_86pi}}",
        binding: 'momAttendanceEnd',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '考勤结束时间',
    })
    momAttendanceEnd: FormControl;

    @NgFormControl({
        id: 'momAffiliatedCompany',
        name: "{{momAffiliatedCompany_c8cf3f97_tl5y}}",
        binding: 'momAffiliatedCompany',
        updateOn: 'blur',
        defaultI18nValue: '所属公司',
    })
    momAffiliatedCompany: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_20f4eca0_qkie}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_20f4eca0_acoi}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_20f4eca0_rs2s}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_20f4eca0_fi3r}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}