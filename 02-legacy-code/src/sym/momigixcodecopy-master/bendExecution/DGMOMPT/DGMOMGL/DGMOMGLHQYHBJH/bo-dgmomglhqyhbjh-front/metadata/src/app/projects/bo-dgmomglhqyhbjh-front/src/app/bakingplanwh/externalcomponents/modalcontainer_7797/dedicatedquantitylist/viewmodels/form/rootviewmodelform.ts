
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '专用数量虚拟vo',
    enableValidate: false
})

@Injectable()
export class Modalcontainer7797dedicatedquantitylistRootViewmodelForm extends Form {
}