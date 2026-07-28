
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工具工装基础信息表',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialCode',
        name: "{{momMaterialCode_d97eb4f7_8p9x}}",
        binding: 'momMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码/图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialName',
        name: "{{momMaterialName_5fa67ed6_p355}}",
        binding: 'momMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialType',
        name: "{{momMaterialType_a76e6180_6qqk}}",
        binding: 'momMaterialType',
        updateOn: 'blur',
        defaultI18nValue: '物料类型',
    })
    momMaterialType: FormControl;

    @NgFormControl({
        id: 'momModelNumber',
        name: "{{momModelNumber_3171d19a_0nhx}}",
        binding: 'momModelNumber',
        updateOn: 'blur',
        defaultI18nValue: '型号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momModelNumber: FormControl;

    @NgFormControl({
        id: 'momSpecification',
        name: "{{momSpecification_59aaac3d_v2q8}}",
        binding: 'momSpecification',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSpecification: FormControl;

    @NgFormControl({
        id: 'momType',
        name: "{{momType_4e8c28a9_v8b8}}",
        binding: 'momType',
        updateOn: 'blur',
        defaultI18nValue: '分类',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momType: FormControl;

    @NgFormControl({
        id: 'momUnit',
        name: "{{momUnit_21ca7509_we51}}",
        binding: 'momUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momUnit: FormControl;

    @NgFormControl({
        id: 'momTypeNew',
        name: "{{momTypeNew_6487e3e4_qmij}}",
        binding: 'momTypeNew',
        updateOn: 'change',
        defaultI18nValue: '类型',
    })
    momTypeNew: FormControl;

}