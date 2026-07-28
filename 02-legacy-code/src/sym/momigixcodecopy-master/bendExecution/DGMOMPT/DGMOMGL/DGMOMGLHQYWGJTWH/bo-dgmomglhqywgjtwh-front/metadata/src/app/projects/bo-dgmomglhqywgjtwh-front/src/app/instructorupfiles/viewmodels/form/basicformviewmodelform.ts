
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '指导书上传',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'instructorCode_bb143066_2ly8',
        name: "{{instructorCode_bb143066_2ly8}}",
        binding: 'instructorCode',
        updateOn: 'blur',
        defaultI18nValue: '指导书编号',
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
    instructorCode: FormControl;

    @NgFormControl({
        id: 'instructorName_b3f545f0_g59s',
        name: "{{instructorName_b3f545f0_g59s}}",
        binding: 'instructorName',
        updateOn: 'blur',
        defaultI18nValue: '指导书名称',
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
    instructorName: FormControl;

    @NgFormControl({
        id: 'createInfo_CreatedBy_a98a0e49_fucz',
        name: "{{createInfo_CreatedBy_a98a0e49_fucz}}",
        binding: 'createInfo.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    createInfo_CreatedBy: FormControl;

    @NgFormControl({
        id: 'createInfo_CreatedOn_a98a0e49_fz99',
        name: "{{createInfo_CreatedOn_a98a0e49_fz99}}",
        binding: 'createInfo.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    createInfo_CreatedOn: FormControl;

    @NgFormControl({
        id: 'createInfo_LastChangedBy_a98a0e49_kk9n',
        name: "{{createInfo_LastChangedBy_a98a0e49_kk9n}}",
        binding: 'createInfo.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    createInfo_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'createInfo_LastChangedOn_a98a0e49_d30i',
        name: "{{createInfo_LastChangedOn_a98a0e49_d30i}}",
        binding: 'createInfo.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    createInfo_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz',
        name: "{{flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz}}",
        binding: 'flawDetection.flawDetection_MomTsMethod',
        updateOn: 'blur',
        defaultI18nValue: '探伤方式',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    flawDetection_FlawDetection_MomTsMethod: FormControl;

    @NgFormControl({
        id: 'instructorType_9536972d_3vrf',
        name: "{{instructorType_9536972d_3vrf}}",
        binding: 'instructorType',
        updateOn: 'change',
        defaultI18nValue: '指导书类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    instructorType: FormControl;

}