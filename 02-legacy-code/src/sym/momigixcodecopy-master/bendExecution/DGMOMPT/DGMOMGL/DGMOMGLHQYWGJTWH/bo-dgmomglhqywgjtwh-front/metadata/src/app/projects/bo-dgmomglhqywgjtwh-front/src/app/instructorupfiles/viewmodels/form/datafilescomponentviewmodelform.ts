
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '附件上传',
    enableValidate: true
})

@Injectable()
export class DatafilesComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'filesUP.attachmentId',
        name: "{{filesUP_AttachmentId_745d7292_v3h6}}",
        binding: 'filesUP.attachmentId',
        updateOn: 'blur',
        defaultI18nValue: '附件Id',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    filesUP_AttachmentId: FormControl;

    @NgFormControl({
        id: 'filesUP.fileName',
        name: "{{filesUP_FileName_745d7292_lz45}}",
        binding: 'filesUP.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    filesUP_FileName: FormControl;

    @NgFormControl({
        id: 'filesUP.fileSize',
        name: "{{filesUP_FileSize_745d7292_azj3}}",
        binding: 'filesUP.fileSize',
        updateOn: 'blur',
        defaultI18nValue: '附件大小',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    filesUP_FileSize: FormControl;

    @NgFormControl({
        id: 'filesUP.fileCreateTime',
        name: "{{filesUP_FileCreateTime_745d7292_7r8c}}",
        binding: 'filesUP.fileCreateTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '附件上传时间',
    })
    filesUP_FileCreateTime: FormControl;

}