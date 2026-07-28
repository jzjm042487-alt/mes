
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '附件上传',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'filesUP.fileName',
        name: "{{filesUP_FileName_861a7763_da2j}}",
        binding: 'filesUP.fileName',
        updateOn: 'blur',
        defaultI18nValue: '附件名称',
    })
    filesUP_FileName: FormControl;

    @NgFormControl({
        id: 'filesUP.fileSize',
        name: "{{filesUP_FileSize_861a7763_p2s7}}",
        binding: 'filesUP.fileSize',
        updateOn: 'blur',
        defaultI18nValue: '附件大小',
    })
    filesUP_FileSize: FormControl;

    @NgFormControl({
        id: 'filesUP.fileCreateTime',
        name: "{{filesUP_FileCreateTime_861a7763_pl8j}}",
        binding: 'filesUP.fileCreateTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '附件上传时间',
    })
    filesUP_FileCreateTime: FormControl;

}