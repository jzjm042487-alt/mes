
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '移库任务明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1923dgmomglykrwcardDgmomglykrwmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation_b383a9f0_dja6}}",
        binding: 'momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '移出货位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momGoodsAllocationMoveOut_MomGoodsAllocationMoveOut_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation_e6ec9102_il1p}}",
        binding: 'momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '移入货位',
    })
    momGoodsAllocationMoveOn_MomGoodsAllocationMoveOn_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName_7799cabf_91lo}}",
        binding: 'momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '移出库区',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReservoirAreaMoveOut_MomReservoirAreaMoveOut_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName_9fff5152_i8gx}}",
        binding: 'momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '移入库区',
    })
    momReservoirAreaMoveOn_MomReservoirAreaMoveOn_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomMaterialCode',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialCode_32196e32_1qjz}}",
        binding: 'momBasicData.momBasicData_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momBasicData_MomBasicData_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomMaterialName',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMaterialName_f0076405_ayqf}}",
        binding: 'momBasicData.momBasicData_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBasicData_MomBasicData_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomMark',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomMark_2dcb0e0c_qe57}}",
        binding: 'momBasicData.momBasicData_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBasicData_MomBasicData_MomMark: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomSpecifications',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomSpecifications_d8f71468_k65h}}",
        binding: 'momBasicData.momBasicData_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBasicData_MomBasicData_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity_6f930b29_b36b}}",
        binding: 'momlnventory.momlnventory_MomMaterialId_MomPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momlnventory_Momlnventory_MomMaterialId_MomPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momBasicData.momBasicData_MomUnit',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momBasicData_MomBasicData_MomUnit_1f0b4105_eyej}}",
        binding: 'momBasicData.momBasicData_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momBasicData_MomBasicData_MomUnit: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momNumber_f15316a3_e0jb}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '移库数量',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'minValue',
                constraints: [0.01],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momlnventory.momlnventory_MomPhysicallnventory',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momlnventory_Momlnventory_MomPhysicallnventory_feab0da8_luq5}}",
        binding: 'momlnventory.momlnventory_MomPhysicallnventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momlnventory_Momlnventory_MomPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momInspectionCode_f7a8e763_aw7c}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momJobNumber_d3a5c708_ds9z}}",
        binding: 'momProductionOrderId.momProductionOrderId_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionOrderId_MomProductionOrderId_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        name: "{{modalcontainer_1923_dgmomglykrwcard_momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber_050d2e6d_ih8z}}",
        binding: 'momProductionOrderId.momProductionOrderId_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProductionOrderId_MomProductionOrderId_momPartsDrawingNumber: FormControl;

}