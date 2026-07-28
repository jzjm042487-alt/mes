
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '在制品配置表',
    enableValidate: false
})

@Injectable()
export class Modalcontainer4046zzpconfigcardRootViewmodelForm extends Form {
}