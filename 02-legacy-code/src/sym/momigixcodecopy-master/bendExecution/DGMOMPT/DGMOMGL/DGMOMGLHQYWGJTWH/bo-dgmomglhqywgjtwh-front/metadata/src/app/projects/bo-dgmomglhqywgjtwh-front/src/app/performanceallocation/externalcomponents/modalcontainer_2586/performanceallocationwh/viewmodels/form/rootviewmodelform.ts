
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '绩效配置',
    enableValidate: false
})

@Injectable()
export class Modalcontainer2586performanceallocationwhRootViewmodelForm extends Form {
}