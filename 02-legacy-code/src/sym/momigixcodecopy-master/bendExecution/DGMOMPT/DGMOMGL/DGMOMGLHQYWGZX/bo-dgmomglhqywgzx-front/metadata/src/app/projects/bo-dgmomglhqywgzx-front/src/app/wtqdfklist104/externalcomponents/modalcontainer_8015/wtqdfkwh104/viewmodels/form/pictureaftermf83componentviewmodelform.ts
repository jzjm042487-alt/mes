
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '整改后图片',
    enableValidate: true
})

@Injectable()
export class Modalcontainer8015wtqdfkwh104PictureafterMf83ComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'fileInfo.fileName',
        name: "{{modalcontainer_8015_wtqdfkwh104_fileInfo_FileName_1e823603_lent}}",
        binding: 'fileInfo.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    fileInfo_FileName: FormControl;

    @NgFormControl({
        id: 'fileInfo.fileSize',
        name: "{{modalcontainer_8015_wtqdfkwh104_fileInfo_FileSize_1e823603_wztd}}",
        binding: 'fileInfo.fileSize',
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
    fileInfo_FileSize: FormControl;

    @NgFormControl({
        id: 'fileInfo.fileCreateTime',
        name: "{{modalcontainer_8015_wtqdfkwh104_fileInfo_FileCreateTime_1e823603_59bh}}",
        binding: 'fileInfo.fileCreateTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '附件上传时间',
    })
    fileInfo_FileCreateTime: FormControl;

}