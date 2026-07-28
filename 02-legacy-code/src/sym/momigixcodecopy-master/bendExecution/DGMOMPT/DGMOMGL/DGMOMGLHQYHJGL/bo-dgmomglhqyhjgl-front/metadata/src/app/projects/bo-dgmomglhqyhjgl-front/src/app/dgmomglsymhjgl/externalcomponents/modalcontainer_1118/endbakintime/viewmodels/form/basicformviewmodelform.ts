
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '库存明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1118endbakintimeBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momActualMinTemp_a0d0a560_33so',
        name: "{{modalcontainer_1118_endbakintime_momActualMinTemp_a0d0a560_33so}}",
        binding: 'momActualMinTemp',
        updateOn: 'blur',
        defaultI18nValue: '实际最低温度',
    })
    momActualMinTemp: FormControl;

    @NgFormControl({
        id: 'momActualMaxTemp_4e68cc33_htqq',
        name: "{{modalcontainer_1118_endbakintime_momActualMaxTemp_4e68cc33_htqq}}",
        binding: 'momActualMaxTemp',
        updateOn: 'blur',
        defaultI18nValue: '实际最高温度',
    })
    momActualMaxTemp: FormControl;

    @NgFormControl({
        id: 'momReachTempTime_e134f12b_4cb6',
        name: "{{modalcontainer_1118_endbakintime_momReachTempTime_e134f12b_4cb6}}",
        binding: 'momReachTempTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '达到温度时间',
    })
    momReachTempTime: FormControl;

    @NgFormControl({
        id: 'momEndBakingTime_7bc64821_izpf',
        name: "{{modalcontainer_1118_endbakintime_momEndBakingTime_7bc64821_izpf}}",
        binding: 'momEndBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '完成烘焙时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momEndBakingTime: FormControl;

}