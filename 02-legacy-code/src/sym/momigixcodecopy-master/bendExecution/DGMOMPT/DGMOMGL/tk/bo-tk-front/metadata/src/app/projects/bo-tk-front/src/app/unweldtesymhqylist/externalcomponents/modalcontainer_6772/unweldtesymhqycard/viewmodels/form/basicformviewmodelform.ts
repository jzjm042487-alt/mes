
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '非常规焊缝模板',
    enableValidate: true
})

@Injectable()
export class Modalcontainer6772unweldtesymhqycardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartType_MomPartType_MomPartType_a14f459c_jpq2',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momPartType_MomPartType_MomPartType_a14f459c_jpq2}}",
        binding: 'momPartType.momPartType_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
    })
    momPartType_MomPartType_MomPartType: FormControl;

    @NgFormControl({
        id: 'momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk}}",
        binding: 'momWorkShop.momWorkShop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '车间名称',
    })
    momWorkShop_MomWorkShop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb}}",
        binding: 'momMakeStandard.momMakeStandard_MomLevelName',
        updateOn: 'blur',
        defaultI18nValue: '制造标准',
    })
    momMakeStandard_MomMakeStandard_MomLevelName: FormControl;

    @NgFormControl({
        id: 'momFormInfo_5d069d0e_0xp3',
        name: "{{modalcontainer_6772_unweldtesymhqycard_momFormInfo_5d069d0e_0xp3}}",
        binding: 'momFormInfo',
        updateOn: 'blur',
        defaultI18nValue: '表单名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momFormInfo: FormControl;

}