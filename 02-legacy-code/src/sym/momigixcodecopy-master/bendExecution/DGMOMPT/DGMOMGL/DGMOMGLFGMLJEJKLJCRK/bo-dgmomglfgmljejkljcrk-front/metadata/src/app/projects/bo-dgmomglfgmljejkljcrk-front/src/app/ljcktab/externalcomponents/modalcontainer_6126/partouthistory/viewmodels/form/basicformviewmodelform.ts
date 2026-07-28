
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
export class Modalcontainer6126partouthistoryBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_15b3493a_1kor',
        name: "{{modalcontainer_6126_partouthistory_momWarehouseId_MomWarehouseId_MomWarehouseName_15b3493a_1kor}}",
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
        id: 'momDocumentType_64892d15_4lpx',
        name: "{{modalcontainer_6126_partouthistory_momDocumentType_64892d15_4lpx}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momHandledBy_MomHandledBy_Name_9503d16d_gs6r',
        name: "{{modalcontainer_6126_partouthistory_momHandledBy_MomHandledBy_Name_9503d16d_gs6r}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHandledBy_MomHandledBy_Name: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momJobNumber_870ce1bb_rr2u',
        name: "{{modalcontainer_6126_partouthistory_momProductionPlan_MomProductionPlan_momJobNumber_870ce1bb_rr2u}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_01b74012_to9r',
        name: "{{modalcontainer_6126_partouthistory_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_01b74012_to9r}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_d6541448_cftt',
        name: "{{modalcontainer_6126_partouthistory_momProductionPlan_MomProductionPlan_momPartsDrawingName_d6541448_cftt}}",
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
        id: 'momNotes_fb2b3bc9_ns8d',
        name: "{{modalcontainer_6126_partouthistory_momNotes_fb2b3bc9_ns8d}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momOutCode_d591f2ca_0xyv',
        name: "{{modalcontainer_6126_partouthistory_momOutCode_d591f2ca_0xyv}}",
        binding: 'momOutCode',
        updateOn: 'blur',
        defaultI18nValue: '出库单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momOutCode: FormControl;

}