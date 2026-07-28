
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '大工序明细工序关联表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'standardProcessName',
        name: "{{modalcontainer_3135_yjygsdgxcard_standardProcessName_2e18a58c_ffrl}}",
        binding: 'standardProcessName',
        updateOn: 'blur',
        defaultI18nValue: '标准工序名称',
    })
    standardProcessName: FormControl;

    @NgFormControl({
        id: 'distributionRatio',
        name: "{{modalcontainer_3135_yjygsdgxcard_distributionRatio_c539a896_c642}}",
        binding: 'distributionRatio',
        updateOn: 'blur',
        defaultI18nValue: '分配比例',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    distributionRatio: FormControl;

    @NgFormControl({
        id: 'standardProcessCode',
        name: "{{modalcontainer_3135_yjygsdgxcard_standardProcessCode_89488133_1x76}}",
        binding: 'standardProcessCode',
        updateOn: 'blur',
        defaultI18nValue: '标准工序编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    standardProcessCode: FormControl;

}