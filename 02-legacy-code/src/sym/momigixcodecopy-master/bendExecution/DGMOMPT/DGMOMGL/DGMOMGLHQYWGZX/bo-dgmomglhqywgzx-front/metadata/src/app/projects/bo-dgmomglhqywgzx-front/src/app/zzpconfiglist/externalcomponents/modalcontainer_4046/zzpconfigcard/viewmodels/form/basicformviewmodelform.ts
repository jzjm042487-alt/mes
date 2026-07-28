
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '在制品配置表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer4046zzpconfigcardBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8',
        name: "{{modalcontainer_4046_zzpconfigcard_momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8}}",
        binding: 'momComponentCategory.momComponentCategory_MomComponentTypeName',
        updateOn: 'blur',
        defaultI18nValue: '零件类别',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momComponentCategory_MomComponentCategory_MomComponentTypeName: FormControl;

    @NgFormControl({
        id: 'momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx',
        name: "{{modalcontainer_4046_zzpconfigcard_momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx}}",
        binding: 'momPartCategory.momPartCategory_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momPartCategory_MomPartCategory_MomPartType: FormControl;

    @NgFormControl({
        id: 'momProcessType_a5b13326_fyuv',
        name: "{{modalcontainer_4046_zzpconfigcard_momProcessType_a5b13326_fyuv}}",
        binding: 'momProcessType',
        updateOn: 'change',
        defaultI18nValue: '工序类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momProcessType: FormControl;

    @NgFormControl({
        id: 'momZZPForm_48f896ed_9xmq',
        name: "{{modalcontainer_4046_zzpconfigcard_momZZPForm_48f896ed_9xmq}}",
        binding: 'momZZPForm',
        updateOn: 'change',
        defaultI18nValue: '在制品形式',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momZZPForm: FormControl;

    @NgFormControl({
        id: 'momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9',
        name: "{{modalcontainer_4046_zzpconfigcard_momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9}}",
        binding: 'momStandardProcessId.momStandardProcessId_MomProcessCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momStandardProcessId_MomStandardProcessId_MomProcessCode: FormControl;

    @NgFormControl({
        id: 'momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie',
        name: "{{modalcontainer_4046_zzpconfigcard_momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie}}",
        binding: 'momStandardProcessId.momStandardProcessId_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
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
    momStandardProcessId_MomStandardProcessId_MomProcessName: FormControl;

    @NgFormControl({
        id: 'momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp',
        name: "{{modalcontainer_4046_zzpconfigcard_momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp}}",
        binding: 'momFactoryId.momFactoryId_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFactoryId_MomFactoryId_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge',
        name: "{{modalcontainer_4046_zzpconfigcard_momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge}}",
        binding: 'momQualityInspectionFormId.momQualityInspectionForm_name',
        updateOn: 'blur',
        defaultI18nValue: '模板名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momQualityInspectionFormId_MomQualityInspectionForm_name: FormControl;

}