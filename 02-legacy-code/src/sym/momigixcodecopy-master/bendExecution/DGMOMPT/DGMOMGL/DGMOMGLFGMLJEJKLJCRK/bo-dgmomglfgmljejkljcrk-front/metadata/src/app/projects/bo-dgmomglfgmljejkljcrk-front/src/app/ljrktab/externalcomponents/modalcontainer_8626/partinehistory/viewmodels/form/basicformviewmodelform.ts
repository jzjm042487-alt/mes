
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
export class Modalcontainer8626partinehistoryBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCode_052c1f61_qx39',
        name: "{{modalcontainer_8626_partinehistory_momCode_052c1f61_qx39}}",
        binding: 'momCode',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCode: FormControl;

    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_0923f460_64c7',
        name: "{{modalcontainer_8626_partinehistory_momWarehouseId_MomWarehouseId_MomWarehouseName_0923f460_64c7}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentType_f77673b0_a3a0',
        name: "{{modalcontainer_8626_partinehistory_momDocumentType_f77673b0_a3a0}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momDocumentTime_8aa5f7af_vyiq',
        name: "{{modalcontainer_8626_partinehistory_momDocumentTime_8aa5f7af_vyiq}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momJobNumber_3fd09d59_qia0',
        name: "{{modalcontainer_8626_partinehistory_momProductionPlan_MomProductionPlan_momJobNumber_3fd09d59_qia0}}",
        binding: 'momProductionPlan.momProductionPlan_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momProductionPlan_MomProductionPlan_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b066c7dc_g1tw',
        name: "{{modalcontainer_8626_partinehistory_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b066c7dc_g1tw}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_ea8dc5ea_l4ei',
        name: "{{modalcontainer_8626_partinehistory_momProductionPlan_MomProductionPlan_momPartsDrawingName_ea8dc5ea_l4ei}}",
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
        id: 'momNotes_a495f77b_zncm',
        name: "{{modalcontainer_8626_partinehistory_momNotes_a495f77b_zncm}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

}