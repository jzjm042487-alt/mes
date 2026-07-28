
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '厂区管理',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPlantCode_58e91308_a6cb',
        name: "{{momPlantCode_58e91308_a6cb}}",
        binding: 'momPlantCode',
        updateOn: 'blur',
        defaultI18nValue: '厂区编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPlantCode: FormControl;

    @NgFormControl({
        id: 'momPlantName_f65493a1_vdpr',
        name: "{{momPlantName_f65493a1_vdpr}}",
        binding: 'momPlantName',
        updateOn: 'blur',
        defaultI18nValue: '厂区名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPlantName: FormControl;

    @NgFormControl({
        id: 'momPlantType_1046db30_y6th',
        name: "{{momPlantType_1046db30_y6th}}",
        binding: 'momPlantType',
        updateOn: 'blur',
        defaultI18nValue: '厂区类型',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPlantType: FormControl;

    @NgFormControl({
        id: 'momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny',
        name: "{{momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny}}",
        binding: 'momAssociatedFactory.momAssociatedFactory_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAssociatedFactory_MomAssociatedFactory_MomFactoryName: FormControl;

}