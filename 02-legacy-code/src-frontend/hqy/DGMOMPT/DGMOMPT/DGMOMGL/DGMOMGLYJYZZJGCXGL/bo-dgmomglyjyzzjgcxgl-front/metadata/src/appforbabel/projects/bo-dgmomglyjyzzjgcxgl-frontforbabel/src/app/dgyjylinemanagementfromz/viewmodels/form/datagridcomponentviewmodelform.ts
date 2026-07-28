
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '产线管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLineCode',
        name: "{{momLineCode_f29e48f8_ekcs}}",
        binding: 'momLineCode',
        updateOn: 'blur',
        defaultI18nValue: '产线编码',
    })
    momLineCode: FormControl;

    @NgFormControl({
        id: 'momLineName',
        name: "{{momLineName_9f47adb9_97jc}}",
        binding: 'momLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
    })
    momLineName: FormControl;

    @NgFormControl({
        id: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
        name: "{{momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m}}",
        binding: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
    })
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_0409b66a_2fb7}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_0409b66a_tx89}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_0409b66a_5uen}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_0409b66a_ct0j}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momProductionType',
        name: "{{momProductionType_ef01a8c8_rjlm}}",
        binding: 'momProductionType',
        updateOn: 'change',
        defaultI18nValue: '生产类型',
    })
    momProductionType: FormControl;

    @NgFormControl({
        id: 'momLineMethod',
        name: "{{momLineMethod_59b60582_svhg}}",
        binding: 'momLineMethod',
        updateOn: 'change',
        defaultI18nValue: '产线方式',
    })
    momLineMethod: FormControl;

    @NgFormControl({
        id: 'momLineState',
        name: "{{momLineState_ff0258a7_8hy0}}",
        binding: 'momLineState',
        updateOn: 'change',
        defaultI18nValue: '产线状态',
    })
    momLineState: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_17ba2809_7puc}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '产线类型',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momXBK.momXBK_MomReservoirAreaName',
        name: "{{momXBK_MomXBK_MomReservoirAreaName_bdc313c5_2quu}}",
        binding: 'momXBK.momXBK_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '线边库',
    })
    momXBK_MomXBK_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momStore.momStore_MomReservoirAreaName',
        name: "{{momStore_MomStore_MomReservoirAreaName_23668c84_1630}}",
        binding: 'momStore.momStore_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momStore_MomStore_MomReservoirAreaName: FormControl;

}