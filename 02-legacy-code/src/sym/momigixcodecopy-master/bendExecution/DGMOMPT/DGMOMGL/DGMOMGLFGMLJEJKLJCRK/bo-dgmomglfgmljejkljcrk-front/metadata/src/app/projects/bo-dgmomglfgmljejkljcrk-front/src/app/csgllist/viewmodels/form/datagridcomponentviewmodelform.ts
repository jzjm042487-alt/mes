
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '厂商管理',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momManufacturer',
        name: "{{momManufacturer_90e25941_5qcn}}",
        binding: 'momManufacturer',
        updateOn: 'blur',
        defaultI18nValue: '厂商',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momManufacturer: FormControl;

    @NgFormControl({
        id: 'momWorkShopID.momWorkShopID_MomFactoryName',
        name: "{{momWorkShopID_MomWorkShopID_MomFactoryName_6276a4ab_wvo2}}",
        binding: 'momWorkShopID.momWorkShopID_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momWorkShopID_MomWorkShopID_MomFactoryName: FormControl;

}