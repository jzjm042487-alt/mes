
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊接简图图库',
    enableValidate: false
})

@Injectable()
export class Modalcontainer8872sketchlibrarywhRootViewmodelForm extends Form {
}