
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
export class Modalcontainer2807tqckwhLjslcrkmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7}}",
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
        name: "{{modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg}}",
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
        name: "{{modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMark_b0466668_4z4d}}",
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
        name: "{{modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs}}",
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
        name: "{{modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99}}",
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
        name: "{{modalcontainer_2807_tqckwh_momQuantity_5274269d_9o56}}",
        binding: 'momQuantity',
        updateOn: 'blur',
        defaultI18nValue: '出库数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momQuantity: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        name: "{{modalcontainer_2807_tqckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu}}",
        binding: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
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
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momWorkOrderRemarks',
        name: "{{modalcontainer_2807_tqckwh_momWorkOrderRemarks_2b76e3ac_05ag}}",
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
        name: "{{modalcontainer_2807_tqckwh_momInspectionCode_694b0801_w8m2}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{modalcontainer_2807_tqckwh_momPeriodValidity_653aaf90_jzk8}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momIsSpecialUse',
        name: "{{modalcontainer_2807_tqckwh_momIsSpecialUse_95bb842d_hq27}}",
        binding: 'momIsSpecialUse',
        updateOn: 'change',
        defaultI18nValue: '是否专用',
    })
    momIsSpecialUse: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{modalcontainer_2807_tqckwh_momBakingCount_bd51b3d9_eljk}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momBakingCount: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{modalcontainer_2807_tqckwh_momJobNumber_9749537c_pnhq}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momComponentDrawing',
        name: "{{modalcontainer_2807_tqckwh_momComponentDrawing_d45c6f8a_t3ms}}",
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
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{modalcontainer_2807_tqckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r}}",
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

    @NgFormControl({
        id: 'momBy1',
        name: "{{modalcontainer_2807_tqckwh_momBy1_61742e5d_299j}}",
        binding: 'momBy1',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBy1: FormControl;

}