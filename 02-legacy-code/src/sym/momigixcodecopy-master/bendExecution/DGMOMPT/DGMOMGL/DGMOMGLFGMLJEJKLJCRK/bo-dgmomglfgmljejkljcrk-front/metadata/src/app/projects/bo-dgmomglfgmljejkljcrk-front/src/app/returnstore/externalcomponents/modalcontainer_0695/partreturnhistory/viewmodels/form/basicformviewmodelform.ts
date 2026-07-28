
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
export class Modalcontainer0695partreturnhistoryBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_4b809263_nmfm',
        name: "{{modalcontainer_0695_partreturnhistory_momWarehouseId_MomWarehouseId_MomWarehouseName_4b809263_nmfm}}",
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
        id: 'momDocumentType_47104feb_5u47',
        name: "{{modalcontainer_0695_partreturnhistory_momDocumentType_47104feb_5u47}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momDocumentTime_fb0a75f4_hv2s',
        name: "{{modalcontainer_0695_partreturnhistory_momDocumentTime_fb0a75f4_hv2s}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momProductionPlan_MomProductionPlan_momJobNumber_3db262b4_dhvf',
        name: "{{modalcontainer_0695_partreturnhistory_momProductionPlan_MomProductionPlan_momJobNumber_3db262b4_dhvf}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_c0d93620_izxx',
        name: "{{modalcontainer_0695_partreturnhistory_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_c0d93620_izxx}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_945103c4_1veu',
        name: "{{modalcontainer_0695_partreturnhistory_momProductionPlan_MomProductionPlan_momPartsDrawingName_945103c4_1veu}}",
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
        id: 'momReturnNumber_f6d94b0d_qhd1',
        name: "{{modalcontainer_0695_partreturnhistory_momReturnNumber_f6d94b0d_qhd1}}",
        binding: 'momReturnNumber',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momReturnNumber: FormControl;

    @NgFormControl({
        id: 'momHandledBy_MomHandledBy_Name_f0d980f4_wnj1',
        name: "{{modalcontainer_0695_partreturnhistory_momHandledBy_MomHandledBy_Name_f0d980f4_wnj1}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHandledBy_MomHandledBy_Name: FormControl;

}