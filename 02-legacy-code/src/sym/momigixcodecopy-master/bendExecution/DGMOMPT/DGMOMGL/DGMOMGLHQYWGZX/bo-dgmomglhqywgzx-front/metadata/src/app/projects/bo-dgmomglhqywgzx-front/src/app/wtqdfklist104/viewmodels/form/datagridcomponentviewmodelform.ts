
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '104问题清单反馈表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'billStatus.billState',
        name: "{{billStatus_BillState_e88eb2cf_ewhc}}",
        binding: 'billStatus.billState',
        updateOn: 'change',
        defaultI18nValue: '状态',
    })
    billStatus_BillState: FormControl;

    @NgFormControl({
        id: 'momWorkshopId.momWorkshopId_MomFactoryName',
        name: "{{momWorkshopId_MomWorkshopId_MomFactoryName_80d5d2ce_n193}}",
        binding: 'momWorkshopId.momWorkshopId_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '责任部门',
    })
    momWorkshopId_MomWorkshopId_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momCodeNumber',
        name: "{{momCodeNumber_6a981bc7_vi30}}",
        binding: 'momCodeNumber',
        updateOn: 'blur',
        defaultI18nValue: '质量问题编号',
    })
    momCodeNumber: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{momJobNumber_39190e99_3my3}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momPartNumber',
        name: "{{momPartNumber_7036a745_2166}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'inspectionProcess',
        name: "{{inspectionProcess_e8c47333_xs6s}}",
        binding: 'inspectionProcess',
        updateOn: 'blur',
        defaultI18nValue: '检查工序',
    })
    inspectionProcess: FormControl;

    @NgFormControl({
        id: 'problemDescription',
        name: "{{problemDescription_1e81b520_ojro}}",
        binding: 'problemDescription',
        updateOn: 'blur',
        defaultI18nValue: '问题描述',
    })
    problemDescription: FormControl;

    @NgFormControl({
        id: 'momChecker',
        name: "{{momChecker_30d8b174_xzp7}}",
        binding: 'momChecker',
        updateOn: 'blur',
        defaultI18nValue: '检查员',
    })
    momChecker: FormControl;

    @NgFormControl({
        id: 'momCheckTime',
        name: "{{momCheckTime_084a6342_ayay}}",
        binding: 'momCheckTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '检查时间',
    })
    momCheckTime: FormControl;

    @NgFormControl({
        id: 'rectificationMeasures',
        name: "{{rectificationMeasures_69b9a914_5h9y}}",
        binding: 'rectificationMeasures',
        updateOn: 'blur',
        defaultI18nValue: '整改措施',
    })
    rectificationMeasures: FormControl;

    @NgFormControl({
        id: 'handlingSituation',
        name: "{{handlingSituation_453fbb3a_i183}}",
        binding: 'handlingSituation',
        updateOn: 'blur',
        defaultI18nValue: '处理情况',
    })
    handlingSituation: FormControl;

}