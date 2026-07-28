
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件出入库',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode',
        name: "{{momCode_79bcc219_v8j3}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momManufacturers',
        name: "{{momManufacturers_4831c705_3gbr}}",
        binding: 'momManufacturers',
        updateOn: 'blur',
        defaultI18nValue: '厂商',
    })
    momManufacturers: FormControl;

    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_20dfc0d5_2tts}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momJobNumber',
        name: "{{momProductionPlan_MomProductionPlan_momJobNumber_75c3e28e_w4vc}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingNumber_8502c2fb_o2vd}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingName_ed26be23_bxgk}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_9d5017e4_auba}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momDocumentState',
        name: "{{momDocumentState_590ecb0d_l0kx}}",
        binding: 'momDocumentState',
        updateOn: 'change',
        defaultI18nValue: '单据状态',
    })
    momDocumentState: FormControl;

    @NgFormControl({
        id: 'momPartNumber',
        name: "{{momPartNumber_fc31ee26_icri}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件编号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'momPartName',
        name: "{{momPartName_669128cb_a76x}}",
        binding: 'momPartName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartName: FormControl;

    @NgFormControl({
        id: 'momPartDrawingNumber',
        name: "{{momPartDrawingNumber_02eb92fd_1v5q}}",
        binding: 'momPartDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momPartDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momMaterialQuality',
        name: "{{momMaterialQuality_a80066fc_6atn}}",
        binding: 'momMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momSpecifications',
        name: "{{momSpecifications_87125d34_sim2}}",
        binding: 'momSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSpecifications: FormControl;

    @NgFormControl({
        id: 'momWeight',
        name: "{{momWeight_169b5826_ar5s}}",
        binding: 'momWeight',
        updateOn: 'blur',
        defaultI18nValue: '重量/kg',
    })
    momWeight: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_6dfd5e5b_ntcd}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '入库数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momBoxNo',
        name: "{{momBoxNo_ea690857_2vyb}}",
        binding: 'momBoxNo',
        updateOn: 'blur',
        defaultI18nValue: '箱号',
    })
    momBoxNo: FormControl;

    @NgFormControl({
        id: 'momProcessRoute',
        name: "{{momProcessRoute_9b3388f5_ko6h}}",
        binding: 'momProcessRoute',
        updateOn: 'blur',
        defaultI18nValue: '工艺路线',
    })
    momProcessRoute: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation',
        name: "{{momGoodsAllocation_0fc66b09_v2bw}}",
        binding: 'momGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '入库货位',
    })
    momGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momReservoirArea',
        name: "{{momReservoirArea_a98d49f5_enkx}}",
        binding: 'momReservoirArea',
        updateOn: 'blur',
        defaultI18nValue: '入库库区',
    })
    momReservoirArea: FormControl;

    @NgFormControl({
        id: 'momlnOrOutBoundTime',
        name: "{{momlnOrOutBoundTime_a39a15ee_aht6}}",
        binding: 'momlnOrOutBoundTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '入库时间',
    })
    momlnOrOutBoundTime: FormControl;

    @NgFormControl({
        id: 'momHandledBy.momHandledBy_Name',
        name: "{{momHandledBy_MomHandledBy_Name_6a7b7350_6tn6}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
    })
    momHandledBy_MomHandledBy_Name: FormControl;

}