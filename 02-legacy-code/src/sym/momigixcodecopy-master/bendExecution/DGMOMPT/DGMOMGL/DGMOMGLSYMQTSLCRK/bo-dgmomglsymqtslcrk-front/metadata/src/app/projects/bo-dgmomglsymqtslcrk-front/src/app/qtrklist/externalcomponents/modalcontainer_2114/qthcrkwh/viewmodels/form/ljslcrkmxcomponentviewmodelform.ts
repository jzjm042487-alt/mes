
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '申领出入库明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2114qthcrkwhLjslcrkmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialCode_d64f6409_1pmi}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMaterialName_510cd790_3cvt}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomMark_a9deeb5f_kb7f}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomSpecifications_cd59270c_l6lh}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomUnit',
        name: "{{modalcontainer_2114_qthcrkwh_momMaterialId_MomMaterialId_MomUnit_5fc14fd2_aaif}}",
        binding: 'momMaterialId.momMaterialId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momQuantity',
        name: "{{modalcontainer_2114_qthcrkwh_momQuantity_77d9f688_rmcq}}",
        binding: 'momQuantity',
        updateOn: 'blur',
        defaultI18nValue: '入库数量',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momQuantity: FormControl;

    @NgFormControl({
        id: 'momWorkOrderRemarks',
        name: "{{modalcontainer_2114_qthcrkwh_momWorkOrderRemarks_22eb2b85_11wa}}",
        binding: 'momWorkOrderRemarks',
        updateOn: 'blur',
        defaultI18nValue: '备注',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWorkOrderRemarks: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{modalcontainer_2114_qthcrkwh_momInspectionCode_a3fa103a_i4la}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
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
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{modalcontainer_2114_qthcrkwh_momPeriodValidity_335754bd_ensv}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momIsSpecialUse',
        name: "{{modalcontainer_2114_qthcrkwh_momIsSpecialUse_5b223a25_xcox}}",
        binding: 'momIsSpecialUse',
        updateOn: 'change',
        defaultI18nValue: '是否专用',
    })
    momIsSpecialUse: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{modalcontainer_2114_qthcrkwh_momBakingCount_2ee298ac_qhrp}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momBakingCount: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{modalcontainer_2114_qthcrkwh_momJobNumber_a4ae188b_xni0}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momComponentDrawing',
        name: "{{modalcontainer_2114_qthcrkwh_momComponentDrawing_4a4c2665_njur}}",
        binding: 'momComponentDrawing',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momComponentDrawing: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_2114_qthcrkwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_77f232f3_73um}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_2114_qthcrkwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_e9b19696_lgrb}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

}