
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '指导书上传',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'instructorCode',
        name: "{{instructorCode_b3c5e512_wwk2}}",
        binding: 'instructorCode',
        updateOn: 'blur',
        defaultI18nValue: '指导书编号',
    })
    instructorCode: FormControl;

    @NgFormControl({
        id: 'instructorName',
        name: "{{instructorName_335f7481_hsln}}",
        binding: 'instructorName',
        updateOn: 'blur',
        defaultI18nValue: '指导书名称',
    })
    instructorName: FormControl;

    @NgFormControl({
        id: 'createInfo.createdBy',
        name: "{{createInfo_CreatedBy_f539df88_jlpv}}",
        binding: 'createInfo.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    createInfo_CreatedBy: FormControl;

    @NgFormControl({
        id: 'createInfo.createdOn',
        name: "{{createInfo_CreatedOn_f539df88_xnj4}}",
        binding: 'createInfo.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    createInfo_CreatedOn: FormControl;

    @NgFormControl({
        id: 'createInfo.lastChangedBy',
        name: "{{createInfo_LastChangedBy_f539df88_b1ii}}",
        binding: 'createInfo.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    createInfo_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'createInfo.lastChangedOn',
        name: "{{createInfo_LastChangedOn_f539df88_zejm}}",
        binding: 'createInfo.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    createInfo_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'instructorType',
        name: "{{instructorType_6bff37d1_afeo}}",
        binding: 'instructorType',
        updateOn: 'change',
        defaultI18nValue: '指导书类型',
    })
    instructorType: FormControl;

    @NgFormControl({
        id: 'flawDetection.flawDetection_MomTsMethod',
        name: "{{flawDetection_FlawDetection_MomTsMethod_4abc8445_aq7s}}",
        binding: 'flawDetection.flawDetection_MomTsMethod',
        updateOn: 'blur',
        defaultI18nValue: '探伤方式',
    })
    flawDetection_FlawDetection_MomTsMethod: FormControl;

}