
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '申领出入库信息',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2807tqckwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNumber_bf915071_7mth',
        name: "{{modalcontainer_2807_tqckwh_momNumber_bf915071_7mth}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa',
        name: "{{modalcontainer_2807_tqckwh_momWarehouse_MomWarehouse_MomWarehouseName_10075109_wdqa}}",
        binding: 'momWarehouse.momWarehouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWarehouse_MomWarehouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momAssignmentGroup_4fd571d3_biuj',
        name: "{{modalcontainer_2807_tqckwh_momAssignmentGroup_4fd571d3_biuj}}",
        binding: 'momAssignmentGroup',
        updateOn: 'blur',
        defaultI18nValue: '所属作业组',
    })
    momAssignmentGroup: FormControl;

    @NgFormControl({
        id: 'momDocumentType_9ef40d24_p014',
        name: "{{modalcontainer_2807_tqckwh_momDocumentType_9ef40d24_p014}}",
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
        id: 'momNotes_246914f6_be28',
        name: "{{modalcontainer_2807_tqckwh_momNotes_246914f6_be28}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momDocumentTime_a65bac13_u3je',
        name: "{{modalcontainer_2807_tqckwh_momDocumentTime_a65bac13_u3je}}",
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
        id: 'momApplicant_7166b0e7_2hkv',
        name: "{{modalcontainer_2807_tqckwh_momApplicant_7166b0e7_2hkv}}",
        binding: 'momApplicant',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momApplicant: FormControl;

}