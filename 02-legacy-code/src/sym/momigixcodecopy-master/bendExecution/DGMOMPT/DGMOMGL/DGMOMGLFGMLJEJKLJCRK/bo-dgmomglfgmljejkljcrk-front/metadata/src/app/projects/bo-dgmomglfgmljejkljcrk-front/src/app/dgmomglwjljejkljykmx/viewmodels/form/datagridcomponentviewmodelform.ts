
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件移库明细',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTaskId',
        name: "{{momTaskId_76b780bf_38cg}}",
        binding: 'momTaskId',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    momTaskId: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_e0252b04_kmez}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momJobNumber',
        name: "{{momProductionPlan_MomProductionPlan_momJobNumber_9e6bd70e_folj}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingNumber_517829cb_67p9}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingName_fae0a322_67bj}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{momPartList_MomPartList_Drawing_88ccb60c_6h89}}",
        binding: 'momPartList.momPartList_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '图号(零件图)',
    })
    momPartList_MomPartList_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompCode',
        name: "{{momPartList_MomPartList_CompCode_fe8b1727_rtc2}}",
        binding: 'momPartList.momPartList_CompCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
    })
    momPartList_MomPartList_CompCode: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{momPartList_MomPartList_CompName_a3f5de54_316y}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName',
        name: "{{momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_9d9edfc4_v7yj}}",
        binding: 'momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName',
        name: "{{momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_fcf65086_2r7t}}",
        binding: 'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation',
        name: "{{momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_560f0d4e_es9u}}",
        binding: 'momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation',
        name: "{{momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_dfcd8da0_upyn}}",
        binding: 'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momBoxNoOut',
        name: "{{momBoxNoOut_7c13dbc0_y8xs}}",
        binding: 'momBoxNoOut',
        updateOn: 'blur',
        defaultI18nValue: '移出箱号',
    })
    momBoxNoOut: FormControl;

    @NgFormControl({
        id: 'momBoxNoIn',
        name: "{{momBoxNoIn_8f9893a0_vaqf}}",
        binding: 'momBoxNoIn',
        updateOn: 'blur',
        defaultI18nValue: '移入箱号',
    })
    momBoxNoIn: FormControl;

    @NgFormControl({
        id: 'momDataTime',
        name: "{{momDataTime_111a9c4c_w316}}",
        binding: 'momDataTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '移库时间',
    })
    momDataTime: FormControl;

    @NgFormControl({
        id: 'momHandledBy.momHandledBy_Name',
        name: "{{momHandledBy_MomHandledBy_Name_02c5bb1b_d7su}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '名称',
    })
    momHandledBy_MomHandledBy_Name: FormControl;

}