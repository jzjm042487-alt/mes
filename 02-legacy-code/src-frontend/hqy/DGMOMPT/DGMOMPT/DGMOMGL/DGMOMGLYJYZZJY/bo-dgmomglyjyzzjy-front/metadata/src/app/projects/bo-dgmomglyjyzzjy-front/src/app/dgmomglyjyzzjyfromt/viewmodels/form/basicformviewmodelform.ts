
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '制造检验标准',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNotes_39715e01_rvhk',
        name: "{{momNotes_39715e01_rvhk}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momLevelSort_5934ebca_phqz',
        name: "{{momLevelSort_5934ebca_phqz}}",
        binding: 'momLevelSort',
        updateOn: 'change',
        defaultI18nValue: '标准分类',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLevelSort: FormControl;

    @NgFormControl({
        id: 'momLLevelCode_bd969e5c_c516',
        name: "{{momLLevelCode_bd969e5c_c516}}",
        binding: 'momLLevelCode',
        updateOn: 'blur',
        defaultI18nValue: '标准编码',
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
    momLLevelCode: FormControl;

    @NgFormControl({
        id: 'momLevelName_2eed3336_vmyu',
        name: "{{momLevelName_2eed3336_vmyu}}",
        binding: 'momLevelName',
        updateOn: 'blur',
        defaultI18nValue: '标准名称',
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
    momLevelName: FormControl;

    @NgFormControl({
        id: 'momLevelType_ada98b78_4cht',
        name: "{{momLevelType_ada98b78_4cht}}",
        binding: 'momLevelType',
        updateOn: 'blur',
        defaultI18nValue: '标准类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLevelType: FormControl;

}