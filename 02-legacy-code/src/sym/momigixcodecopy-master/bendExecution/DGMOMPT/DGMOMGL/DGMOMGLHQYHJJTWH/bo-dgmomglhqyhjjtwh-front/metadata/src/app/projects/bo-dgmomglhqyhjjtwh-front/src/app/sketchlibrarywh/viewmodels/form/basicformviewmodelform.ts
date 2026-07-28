
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊接简图图库',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'diagramName_98038a1b_iqq8',
        name: "{{diagramName_98038a1b_iqq8}}",
        binding: 'diagramName',
        updateOn: 'blur',
        defaultI18nValue: '简图名称',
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
    diagramName: FormControl;

    @NgFormControl({
        id: 'diagramCode_4bd9ff31_0y87',
        name: "{{diagramCode_4bd9ff31_0y87}}",
        binding: 'diagramCode',
        updateOn: 'blur',
        defaultI18nValue: '简图编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    diagramCode: FormControl;

    @NgFormControl({
        id: 'diagramFileUP_FileName_614d99de_dq2r',
        name: "{{diagramFileUP_FileName_614d99de_dq2r}}",
        binding: 'diagramFileUP.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    diagramFileUP_FileName: FormControl;

    @NgFormControl({
        id: 'diagramFileUP_AttachmentId_614d99de_ylwp',
        name: "{{diagramFileUP_AttachmentId_614d99de_ylwp}}",
        binding: 'diagramFileUP.attachmentId',
        updateOn: 'blur',
        defaultI18nValue: '附件Id',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    diagramFileUP_AttachmentId: FormControl;

    @NgFormControl({
        id: 'diagramFileUP_FileSize_614d99de_kley',
        name: "{{diagramFileUP_FileSize_614d99de_kley}}",
        binding: 'diagramFileUP.fileSize',
        updateOn: 'blur',
        defaultI18nValue: '附件大小',
    })
    diagramFileUP_FileSize: FormControl;

    @NgFormControl({
        id: 'diagramFileUP_FileCreateTime_614d99de_aheu',
        name: "{{diagramFileUP_FileCreateTime_614d99de_aheu}}",
        binding: 'diagramFileUP.fileCreateTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '附件上传时间',
    })
    diagramFileUP_FileCreateTime: FormControl;

    @NgFormControl({
        id: 'momTemplateValue_9675dfd8_1t0c',
        name: "{{momTemplateValue_9675dfd8_1t0c}}",
        binding: 'momTemplateValue',
        updateOn: 'change',
        defaultI18nValue: '模板取值',
    })
    momTemplateValue: FormControl;

}