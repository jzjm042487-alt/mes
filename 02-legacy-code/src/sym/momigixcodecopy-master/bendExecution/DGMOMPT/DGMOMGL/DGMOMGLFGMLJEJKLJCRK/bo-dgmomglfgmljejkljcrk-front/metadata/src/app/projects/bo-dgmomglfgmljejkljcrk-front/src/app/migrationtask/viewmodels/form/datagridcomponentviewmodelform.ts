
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
        name: "{{momTaskId_5d20bc03_06qa}}",
        binding: 'momTaskId',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    momTaskId: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_495e6b81_h3cw}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momJobNumber',
        name: "{{momProductionPlan_MomProductionPlan_momJobNumber_d19acfa5_73hw}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingNumber_dcb0154a_n04g}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingName_b0ead1e0_hfk5}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{momPartList_MomPartList_Drawing_340770d4_6z69}}",
        binding: 'momPartList.momPartList_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momPartList_MomPartList_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{momPartList_MomPartList_CompName_418565d3_gbvt}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName',
        name: "{{momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName_544db75f_tkra}}",
        binding: 'momReservoirAreaOut.momReservoirAreaOut_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaOut_MomReservoirAreaOut_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName',
        name: "{{momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_a8dad8ed_x87i}}",
        binding: 'momReservoirAreaIn.momReservoirAreaIn_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation',
        name: "{{momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation_09fd900b_l649}}",
        binding: 'momGoodsAllocationOut.momGoodsAllocationOut_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationOut_MomGoodsAllocationOut_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation',
        name: "{{momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_e2863d81_b3c8}}",
        binding: 'momGoodsAllocationIn.momGoodsAllocationIn_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momBoxNoOut',
        name: "{{momBoxNoOut_a6fa816f_mpxx}}",
        binding: 'momBoxNoOut',
        updateOn: 'blur',
        defaultI18nValue: '移出箱号',
    })
    momBoxNoOut: FormControl;

    @NgFormControl({
        id: 'momBoxNoIn',
        name: "{{momBoxNoIn_c6ccf413_hzj0}}",
        binding: 'momBoxNoIn',
        updateOn: 'blur',
        defaultI18nValue: '移入箱号',
    })
    momBoxNoIn: FormControl;

    @NgFormControl({
        id: 'momDataTime',
        name: "{{momDataTime_cb7be4a9_k265}}",
        binding: 'momDataTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '移库时间',
    })
    momDataTime: FormControl;

    @NgFormControl({
        id: 'momHandledBy.momHandledBy_Name',
        name: "{{momHandledBy_MomHandledBy_Name_a8952ba5_apoq}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '操作人员',
    })
    momHandledBy_MomHandledBy_Name: FormControl;

    @NgFormControl({
        id: 'moveNumber',
        name: "{{moveNumber_9d5f250b_6t1w}}",
        binding: 'moveNumber',
        updateOn: 'blur',
        defaultI18nValue: '移库数量',
    })
    moveNumber: FormControl;

}