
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
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_7731cc9b_kfis}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '出库仓库',
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentTime',
        name: "{{momDocumentTime_8df074cb_gcle}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momJobNumber',
        name: "{{momProductionPlan_MomProductionPlan_momJobNumber_8f643978_4rzc}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b0492c93_jo7v}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingName_e79daf77_gvoh}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momDocumentState',
        name: "{{momDocumentState_620964b3_b86u}}",
        binding: 'momDocumentState',
        updateOn: 'change',
        defaultI18nValue: '单据状态',
    })
    momDocumentState: FormControl;

    @NgFormControl({
        id: 'momOutCode',
        name: "{{momOutCode_88bff518_n9ly}}",
        binding: 'momOutCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
    })
    momOutCode: FormControl;

    @NgFormControl({
        id: 'momPartNumber',
        name: "{{momPartNumber_de27d2b0_qfr6}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件编号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'momPartName',
        name: "{{momPartName_c642cf8c_nc9v}}",
        binding: 'momPartName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    momPartName: FormControl;

    @NgFormControl({
        id: 'momPartDrawingNumber',
        name: "{{momPartDrawingNumber_a54c533b_rq2n}}",
        binding: 'momPartDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momPartDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momMaterialQuality',
        name: "{{momMaterialQuality_fc715f9c_iecd}}",
        binding: 'momMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momSpecifications',
        name: "{{momSpecifications_1563fea8_dyq0}}",
        binding: 'momSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSpecifications: FormControl;

    @NgFormControl({
        id: 'momWeight',
        name: "{{momWeight_696213a8_q2xo}}",
        binding: 'momWeight',
        updateOn: 'blur',
        defaultI18nValue: '重量',
    })
    momWeight: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_a5215cc9_nz5x}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '出库数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocation',
        name: "{{momGoodsAllocation_545a01e9_9nkn}}",
        binding: 'momGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '出库货位',
    })
    momGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_338eaacc_4gu1}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momHandledBy.momHandledBy_Name',
        name: "{{momHandledBy_MomHandledBy_Name_29bb4aa5_y6gk}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '经办人',
    })
    momHandledBy_MomHandledBy_Name: FormControl;

    @NgFormControl({
        id: 'momlnOrOutBoundTime',
        name: "{{momlnOrOutBoundTime_a1050108_x07x}}",
        binding: 'momlnOrOutBoundTime',
        updateOn: 'blur',
        defaultI18nValue: '出库时间',
    })
    momlnOrOutBoundTime: FormControl;

}