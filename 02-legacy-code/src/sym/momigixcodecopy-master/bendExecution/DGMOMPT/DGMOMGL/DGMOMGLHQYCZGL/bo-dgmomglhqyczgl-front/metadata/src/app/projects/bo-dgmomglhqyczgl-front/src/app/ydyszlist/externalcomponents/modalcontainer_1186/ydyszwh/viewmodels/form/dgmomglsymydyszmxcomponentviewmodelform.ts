
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '硬度原始值明细表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1186ydyszwhDgmomglsymydyszmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEquipmentName',
        name: "{{modalcontainer_1186_ydyszwh_momEquipmentName_ea58a912_8mr0}}",
        binding: 'momEquipmentName',
        updateOn: 'blur',
        defaultI18nValue: '设备名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momEquipmentName: FormControl;

    @NgFormControl({
        id: 'momOriginalValue',
        name: "{{modalcontainer_1186_ydyszwh_momOriginalValue_f8699d4f_h5ij}}",
        binding: 'momOriginalValue',
        updateOn: 'blur',
        defaultI18nValue: '原始值',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momOriginalValue: FormControl;

}