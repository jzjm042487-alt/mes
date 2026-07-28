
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
export class Modalcontainer6460ljrkwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momManufacturers_7fd9872b_yzbh',
        name: "{{modalcontainer_6460_ljrkwh_momManufacturers_7fd9872b_yzbh}}",
        binding: 'momManufacturers',
        updateOn: 'blur',
        defaultI18nValue: '厂商',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momManufacturers: FormControl;

    @NgFormControl({
        id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib',
        name: "{{modalcontainer_6460_ljrkwh_momWarehouseId_MomWarehouseId_MomWarehouseName_34f3e880_u9ib}}",
        binding: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWarehouseId_MomWarehouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDocumentType_d10633e0_yc2w',
        name: "{{modalcontainer_6460_ljrkwh_momDocumentType_d10633e0_yc2w}}",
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
        id: 'momDocumentTime_e41db02d_1h1d',
        name: "{{modalcontainer_6460_ljrkwh_momDocumentTime_e41db02d_1h1d}}",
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
        id: 'momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox',
        name: "{{modalcontainer_6460_ljrkwh_momProductionPlan_MomProductionPlan_momJobNumber_b26c013f_4lox}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3',
        name: "{{modalcontainer_6460_ljrkwh_momProductionPlan_MomProductionPlan_momPartsDrawingNumber_17372374_gte3}}",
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
        id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1',
        name: "{{modalcontainer_6460_ljrkwh_momProductionPlan_MomProductionPlan_momPartsDrawingName_eb5e27e6_8rv1}}",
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
        id: 'momNotes_4f4e0ae2_8w8i',
        name: "{{modalcontainer_6460_ljrkwh_momNotes_4f4e0ae2_8w8i}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momHandledBy_MomHandledBy_Name_3eed1d08_1rll',
        name: "{{modalcontainer_6460_ljrkwh_momHandledBy_MomHandledBy_Name_3eed1d08_1rll}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
    })
    momHandledBy_MomHandledBy_Name: FormControl;

    @NgFormControl({
        id: 'momTotalNumber_f7752510_czbi',
        name: "{{modalcontainer_6460_ljrkwh_momTotalNumber_f7752510_czbi}}",
        binding: 'momTotalNumber',
        updateOn: 'blur',
        defaultI18nValue: '库存总数',
    })
    momTotalNumber: FormControl;

}