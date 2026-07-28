
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '合炉规则',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00',
        name: "{{momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00}}",
        binding: 'momHeatNumbePage.momHeatNumbePage_MomNumberPage',
        updateOn: 'blur',
        defaultI18nValue: '热处理典卡号',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHeatNumbePage_MomHeatNumbePage_MomNumberPage: FormControl;

    @NgFormControl({
        id: 'momNode_25ccb2c9_0osh',
        name: "{{momNode_25ccb2c9_0osh}}",
        binding: 'momNode',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNode: FormControl;

    @NgFormControl({
        id: 'momHLHeatNumbePage_8d665b0c_9w0v',
        name: "{{momHLHeatNumbePage_8d665b0c_9w0v}}",
        binding: 'momHLHeatNumbePage',
        updateOn: 'blur',
        defaultI18nValue: '可合炉典卡号',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHLHeatNumbePage: FormControl;

}