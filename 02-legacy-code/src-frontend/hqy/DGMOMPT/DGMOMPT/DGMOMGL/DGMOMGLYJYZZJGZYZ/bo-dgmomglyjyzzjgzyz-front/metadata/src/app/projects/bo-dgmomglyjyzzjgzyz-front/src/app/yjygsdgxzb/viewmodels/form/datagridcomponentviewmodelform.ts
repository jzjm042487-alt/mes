
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工时大工序',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'processesName',
        name: "{{processesName_67897410_67kl}}",
        binding: 'processesName',
        updateOn: 'blur',
        defaultI18nValue: '大工序名称',
    })
    processesName: FormControl;

    @NgFormControl({
        id: 'workshop.workshop_MomFactoryName',
        name: "{{workshop_Workshop_MomFactoryName_8078e759_9s9n}}",
        binding: 'workshop.workshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    workshop_Workshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momIsProBalance',
        name: "{{momIsProBalance_d4a2ad40_ye8a}}",
        binding: 'momIsProBalance',
        updateOn: 'change',
        defaultI18nValue: '是否工序平衡',
    })
    momIsProBalance: FormControl;

}