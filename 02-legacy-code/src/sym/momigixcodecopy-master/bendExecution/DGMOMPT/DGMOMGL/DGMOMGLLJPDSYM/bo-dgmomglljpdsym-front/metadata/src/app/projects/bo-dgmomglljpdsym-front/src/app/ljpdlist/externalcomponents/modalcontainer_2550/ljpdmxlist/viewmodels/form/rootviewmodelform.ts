
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件盘点明细',
    enableValidate: false
})

@Injectable()
export class Modalcontainer2550ljpdmxlistRootViewmodelForm extends Form {
}