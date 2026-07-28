
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '排产基础数据维护',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3678pcsjwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momPartType_MomPartType_MomPartType_4b43e657_80zp',
        name: "{{modalcontainer_3678_pcsjwh_momPartType_MomPartType_MomPartType_4b43e657_80zp}}",
        binding: 'momPartType.momPartType_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momPartType_MomPartType_MomPartType: FormControl;

    @NgFormControl({
        id: 'momProcessName_5eadaf40_yftr',
        name: "{{modalcontainer_3678_pcsjwh_momProcessName_5eadaf40_yftr}}",
        binding: 'momProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProcessName: FormControl;

    @NgFormControl({
        id: 'momProductTime_9ce4cbdd_lwu5',
        name: "{{modalcontainer_3678_pcsjwh_momProductTime_9ce4cbdd_lwu5}}",
        binding: 'momProductTime',
        updateOn: 'blur',
        defaultI18nValue: '生产时间',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProductTime: FormControl;

    @NgFormControl({
        id: 'momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp',
        name: "{{modalcontainer_3678_pcsjwh_momStartProcess_MomStartProcess_MomProcessName_964482b4_e8hp}}",
        binding: 'momStartProcess.momStartProcess_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '开始工序',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momStartProcess_MomStartProcess_MomProcessName: FormControl;

    @NgFormControl({
        id: 'momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo',
        name: "{{modalcontainer_3678_pcsjwh_momEndProcess_MomEndProcess_MomProcessName_b4c6b216_6mzo}}",
        binding: 'momEndProcess.momEndProcess_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '结束工序',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momEndProcess_MomEndProcess_MomProcessName: FormControl;

    @NgFormControl({
        id: 'momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8',
        name: "{{modalcontainer_3678_pcsjwh_momWorkShopId_MomWorkShopId_MomFactoryName_a6911a83_p0v8}}",
        binding: 'momWorkShopId.momWorkShopId_MomFactoryName',
        updateOn: 'blur',
        valueChanged: 'momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged',
        defaultI18nValue: '所属工厂',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWorkShopId_MomWorkShopId_MomFactoryName: FormControl;

}