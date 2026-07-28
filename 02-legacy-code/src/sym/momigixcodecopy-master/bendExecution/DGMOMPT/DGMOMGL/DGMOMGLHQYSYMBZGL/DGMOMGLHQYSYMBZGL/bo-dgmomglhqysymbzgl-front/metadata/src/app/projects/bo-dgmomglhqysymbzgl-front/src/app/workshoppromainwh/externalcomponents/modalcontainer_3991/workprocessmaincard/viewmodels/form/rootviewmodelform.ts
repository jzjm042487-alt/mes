
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '车间工序维护',
    enableValidate: false
})

@Injectable()
export class Modalcontainer3991workprocessmaincardRootViewmodelForm extends Form {
}