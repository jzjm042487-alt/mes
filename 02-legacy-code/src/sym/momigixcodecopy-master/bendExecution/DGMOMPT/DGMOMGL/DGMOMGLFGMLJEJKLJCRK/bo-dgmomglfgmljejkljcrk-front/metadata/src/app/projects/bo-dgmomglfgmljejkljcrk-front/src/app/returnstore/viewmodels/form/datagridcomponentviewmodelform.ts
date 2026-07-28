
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
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_4532776d_o9w0}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentTime',
        name: "{{momDocumentTime_1f3bc044_eldx}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_ddd592ca_n0uu}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momReturnNumber',
        name: "{{momReturnNumber_e84b3570_0zou}}",
        binding: 'momReturnNumber',
        updateOn: 'blur',
        defaultI18nValue: '退库单据编号',
    })
    momReturnNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momJobNumber',
        name: "{{momProductionPlan_MomProductionPlan_momJobNumber_7ddb9fbe_clwv}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingNumber_5f25e3d3_rymx}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingName_b970d9cf_iean}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momTotalNumber',
        name: "{{momTotalNumber_b372f88d_o00l}}",
        binding: 'momTotalNumber',
        updateOn: 'blur',
        defaultI18nValue: '库存总数',
    })
    momTotalNumber: FormControl;

    @NgFormControl({
        id: 'momlnOrOutBoundTime',
        name: "{{momlnOrOutBoundTime_a75f9db1_x74u}}",
        binding: 'momlnOrOutBoundTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '退库时间',
    })
    momlnOrOutBoundTime: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_9b63578f_pe07}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '退库数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momWeight',
        name: "{{momWeight_831f33d1_iz5q}}",
        binding: 'momWeight',
        updateOn: 'blur',
        defaultI18nValue: '重量',
    })
    momWeight: FormControl;

    @NgFormControl({
        id: 'momMaterialQuality',
        name: "{{momMaterialQuality_0599b250_zngw}}",
        binding: 'momMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momPartDrawingNumber',
        name: "{{momPartDrawingNumber_29f63b71_yhf9}}",
        binding: 'momPartDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momPartDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momPartName',
        name: "{{momPartName_055a25b1_3nqc}}",
        binding: 'momPartName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartName: FormControl;

    @NgFormControl({
        id: 'momPartNumber',
        name: "{{momPartNumber_aea0d2a5_c9yi}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件编号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'momDocumentState',
        name: "{{momDocumentState_8944bbbb_cnsv}}",
        binding: 'momDocumentState',
        updateOn: 'change',
        defaultI18nValue: '单据状态',
    })
    momDocumentState: FormControl;

    @NgFormControl({
        id: 'momHandledBy.momHandledBy_Name',
        name: "{{momHandledBy_MomHandledBy_Name_93b4d836_juq3}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '名称',
    })
    momHandledBy_MomHandledBy_Name: FormControl;

}