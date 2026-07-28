
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班次管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1009dgmomhqybcglwhformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momClassesCode_9731db5d_gjbe',
        name: "{{modalcontainer_1009_dgmomhqybcglwhform_momClassesCode_9731db5d_gjbe}}",
        binding: 'momClassesCode',
        updateOn: 'blur',
        defaultI18nValue: '班次编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momClassesCode: FormControl;

    @NgFormControl({
        id: 'momClassesName_0d02c214_kbdx',
        name: "{{modalcontainer_1009_dgmomhqybcglwhform_momClassesName_0d02c214_kbdx}}",
        binding: 'momClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momClassesName: FormControl;

    @NgFormControl({
        id: 'momAttendanceStart_96e38ef9_4n8d',
        name: "{{modalcontainer_1009_dgmomhqybcglwhform_momAttendanceStart_96e38ef9_4n8d}}",
        binding: 'momAttendanceStart',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '考勤开始时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAttendanceStart: FormControl;

    @NgFormControl({
        id: 'momAttendanceEnd_bd162fd4_ie9o',
        name: "{{modalcontainer_1009_dgmomhqybcglwhform_momAttendanceEnd_bd162fd4_ie9o}}",
        binding: 'momAttendanceEnd',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '考勤结束时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAttendanceEnd: FormControl;

    @NgFormControl({
        id: 'momAffiliatedCompany_00342c15_z9zm',
        name: "{{modalcontainer_1009_dgmomhqybcglwhform_momAffiliatedCompany_00342c15_z9zm}}",
        binding: 'momAffiliatedCompany',
        updateOn: 'blur',
        defaultI18nValue: '所属公司',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAffiliatedCompany: FormControl;

}