
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件出入库',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3328ljckwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momDocumentTime_db28df15_fguk',
        name: "{{modalcontainer_3328_ljckwh_momDocumentTime_db28df15_fguk}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09',
        name: "{{modalcontainer_3328_ljckwh_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_3e37d7e6_cc09}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero',
        name: "{{modalcontainer_3328_ljckwh_momProductionPlan_MomProductionPlan_momPartsDrawingName_de81687e_wero}}",
        binding: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProductionPlan_MomProductionPlan_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momOutCode_f2eb51de_fiyp',
        name: "{{modalcontainer_3328_ljckwh_momOutCode_f2eb51de_fiyp}}",
        binding: 'momOutCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momOutCode: FormControl;

    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu',
        name: "{{modalcontainer_3328_ljckwh_momWarehouseId_MomWarehouseId_MomWarehouseName_b031b221_8nqu}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        valueChanged: 'basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameClear1',
        defaultI18nValue: '出库仓库',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momNotes_eb102186_axar',
        name: "{{modalcontainer_3328_ljckwh_momNotes_eb102186_axar}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momHandledBy_MomHandledBy_Name_c1219947_5ohh',
        name: "{{modalcontainer_3328_ljckwh_momHandledBy_MomHandledBy_Name_c1219947_5ohh}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHandledBy_MomHandledBy_Name: FormControl;

    @NgFormControl({
        id: 'momDocumentType_42b3c8fb_0kk1',
        name: "{{modalcontainer_3328_ljckwh_momDocumentType_42b3c8fb_0kk1}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm',
        name: "{{modalcontainer_3328_ljckwh_momProductionPlan_MomProductionPlan_momJobNumber_1a70566c_4udm}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

}