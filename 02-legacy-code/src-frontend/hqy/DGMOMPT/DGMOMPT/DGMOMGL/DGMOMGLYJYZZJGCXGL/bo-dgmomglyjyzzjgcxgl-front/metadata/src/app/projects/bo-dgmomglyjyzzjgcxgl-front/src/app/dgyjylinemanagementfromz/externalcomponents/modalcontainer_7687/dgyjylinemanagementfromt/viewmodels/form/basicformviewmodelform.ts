
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '产线管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momLineCode_6bd0d227_ihes',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineCode_6bd0d227_ihes}}",
        binding: 'momLineCode',
        updateOn: 'blur',
        defaultI18nValue: '产线编码',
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
    momLineCode: FormControl;

    @NgFormControl({
        id: 'momLineName_51b34e7a_2afc',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineName_51b34e7a_2afc}}",
        binding: 'momLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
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
    momLineName: FormControl;

    @NgFormControl({
        id: 'momProductionType_ac9bd51a_wah9',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momProductionType_ac9bd51a_wah9}}",
        binding: 'momProductionType',
        updateOn: 'change',
        defaultI18nValue: '生产类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momProductionType: FormControl;

    @NgFormControl({
        id: 'momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m}}",
        binding: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momLineMethod_8a1b0be4_srxe',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineMethod_8a1b0be4_srxe}}",
        binding: 'momLineMethod',
        updateOn: 'change',
        defaultI18nValue: '产线方式',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLineMethod: FormControl;

    @NgFormControl({
        id: 'momFeature_7d19d85e_0ib6',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momFeature_7d19d85e_0ib6}}",
        binding: 'momFeature',
        updateOn: 'change',
        defaultI18nValue: '产线特征信息',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFeature: FormControl;

    @NgFormControl({
        id: 'momIsSawing_20fd8fc7_uq8k',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momIsSawing_20fd8fc7_uq8k}}",
        binding: 'momIsSawing',
        updateOn: 'change',
        defaultI18nValue: '可同时锯切两根',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momIsSawing: FormControl;

    @NgFormControl({
        id: 'momSawingOnelength_0d4d880b_lg0c',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momSawingOnelength_0d4d880b_lg0c}}",
        binding: 'momSawingOnelength',
        updateOn: 'change',
        defaultI18nValue: '是否锯切第一段可允许长度在0.5-1m',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momSawingOnelength: FormControl;

    @NgFormControl({
        id: 'momProductionlinebpan_cb09f20b_kvbp',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momProductionlinebpan_cb09f20b_kvbp}}",
        binding: 'momProductionlinebpan',
        updateOn: 'change',
        defaultI18nValue: '产线所属跨',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momProductionlinebpan: FormControl;

    @NgFormControl({
        id: 'momLineType_da218704_bniv',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momLineType_da218704_bniv}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '产线类型',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph}}",
        binding: 'momStore.momStore_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momStore_MomStore_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'workshopCode_d271f54f_x8a2',
        name: "{{modalcontainer_7687_dgyjylinemanagementfromt_workshopCode_d271f54f_x8a2}}",
        binding: 'workshopCode',
        updateOn: 'change',
        defaultI18nValue: '车间编码',
    })
    workshopCode: FormControl;

}