
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '实动工时配置',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'processName',
        name: "{{processName_e951dade_pn4p}}",
        binding: 'processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    processName: FormControl;

    @NgFormControl({
        id: 'processCode',
        name: "{{processCode_04f46bf0_qziw}}",
        binding: 'processCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
    })
    processCode: FormControl;

    @NgFormControl({
        id: 'workshop.workshop_MomFactoryName',
        name: "{{workshop_Workshop_MomFactoryName_0ff893b1_56vs}}",
        binding: 'workshop.workshop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    workshop_Workshop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'type',
        name: "{{type_2cc45e74_1zal}}",
        binding: 'type',
        updateOn: 'change',
        defaultI18nValue: '类型',
    })
    type: FormControl;

    @NgFormControl({
        id: 'workingDays',
        name: "{{workingDays_633a999e_rf1r}}",
        binding: 'workingDays',
        updateOn: 'blur',
        defaultI18nValue: '工作天数',
    })
    workingDays: FormControl;

    @NgFormControl({
        id: 'numberOfWorkers',
        name: "{{numberOfWorkers_73aa5f3d_i3o0}}",
        binding: 'numberOfWorkers',
        updateOn: 'blur',
        defaultI18nValue: '作业人数',
    })
    numberOfWorkers: FormControl;

    @NgFormControl({
        id: 'dailyWorkingHours',
        name: "{{dailyWorkingHours_2592cc77_etyr}}",
        binding: 'dailyWorkingHours',
        updateOn: 'blur',
        defaultI18nValue: '每日工时',
    })
    dailyWorkingHours: FormControl;

    @NgFormControl({
        id: 'coefficient1',
        name: "{{coefficient1_3b8fc0fe_k6vh}}",
        binding: 'coefficient1',
        updateOn: 'blur',
        defaultI18nValue: '系数1',
    })
    coefficient1: FormControl;

    @NgFormControl({
        id: 'coefficient2',
        name: "{{coefficient2_28735d05_t6m5}}",
        binding: 'coefficient2',
        updateOn: 'blur',
        defaultI18nValue: '系数2',
    })
    coefficient2: FormControl;

    @NgFormControl({
        id: 'coefficient3',
        name: "{{coefficient3_5e1b40d7_sfp9}}",
        binding: 'coefficient3',
        updateOn: 'blur',
        defaultI18nValue: '系数3',
    })
    coefficient3: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_a921d269_zipa}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_a921d269_b6wk}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_a921d269_wlmz}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_a921d269_qph4}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'processGroup',
        name: "{{processGroup_438f03f6_78bo}}",
        binding: 'processGroup',
        updateOn: 'blur',
        defaultI18nValue: '工序分组',
    })
    processGroup: FormControl;

}