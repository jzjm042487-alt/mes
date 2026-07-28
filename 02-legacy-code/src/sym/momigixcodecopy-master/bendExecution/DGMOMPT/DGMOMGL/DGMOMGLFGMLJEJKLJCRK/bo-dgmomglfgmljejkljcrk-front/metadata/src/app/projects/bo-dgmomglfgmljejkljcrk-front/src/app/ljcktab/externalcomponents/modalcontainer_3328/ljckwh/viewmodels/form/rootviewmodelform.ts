
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件出入库',
    enableValidate: false
})

@Injectable()
export class Modalcontainer3328ljckwhRootViewmodelForm extends Form {
    @NgFormControl({
        name: "{{modalcontainer_3328_ljckwh_undefined}}",
        binding: 'id',
        updateOn: 'blur',
    })
    id: FormControl;

}