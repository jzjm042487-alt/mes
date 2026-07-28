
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
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_0553d39d_v25m}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '退库仓库',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentType_99524d13_qis8',
        name: "{{momDocumentType_99524d13_qis8}}",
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
        id: 'momDocumentTime_28ec3128_18v6',
        name: "{{momDocumentTime_28ec3128_18v6}}",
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
        id: 'momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si',
        name: "{{momProductionPlan_MomProductionPlan_momJobNumber_fcfc14d7_l9si}}",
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

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingNumber_df7b4855_615j}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x',
        name: "{{momProductionPlan_MomProductionPlan_momPartsDrawingName_6b8fc3bf_vk4x}}",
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
        id: 'momNotes_f812212d_c9ri',
        name: "{{momNotes_f812212d_c9ri}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momReturnNumber_8091463d_h74t',
        name: "{{momReturnNumber_8091463d_h74t}}",
        binding: 'momReturnNumber',
        updateOn: 'blur',
        defaultI18nValue: '退库编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReturnNumber: FormControl;

    @NgFormControl({
        id: 'momHandledBy_MomHandledBy_Name_a2d776bf_mbkw',
        name: "{{momHandledBy_MomHandledBy_Name_a2d776bf_mbkw}}",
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
        id: 'momTotalNumber_912b73d1_pa7w',
        name: "{{momTotalNumber_912b73d1_pa7w}}",
        binding: 'momTotalNumber',
        updateOn: 'blur',
        defaultI18nValue: '库存总数',
    })
    momTotalNumber: FormControl;

}