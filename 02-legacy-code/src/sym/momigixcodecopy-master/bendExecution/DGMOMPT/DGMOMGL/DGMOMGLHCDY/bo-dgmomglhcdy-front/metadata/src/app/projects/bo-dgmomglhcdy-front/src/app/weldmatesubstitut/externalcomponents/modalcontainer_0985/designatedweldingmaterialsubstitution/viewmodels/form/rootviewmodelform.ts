
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊材代用',
    enableValidate: false
})

@Injectable()
export class Modalcontainer0985designatedweldingmaterialsubstitutionRootViewmodelForm extends Form {
}