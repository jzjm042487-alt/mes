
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
export class Modalcontainer2735qthcviewBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNumber_eb1d41d6_y7r1',
        name: "{{modalcontainer_2735_qthcview_momNumber_eb1d41d6_y7r1}}",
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
        id: 'momDocumentTime_c4f73591_tnah',
        name: "{{modalcontainer_2735_qthcview_momDocumentTime_c4f73591_tnah}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momWarehouse_MomWarehouse_MomWarehouseName_824183ac_ccmt',
        name: "{{modalcontainer_2735_qthcview_momWarehouse_MomWarehouse_MomWarehouseName_824183ac_ccmt}}",
        binding: 'momWarehouse.momWarehouse_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momWarehouse_MomWarehouse_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momHandledBy_7e8cb9df_ie8s',
        name: "{{modalcontainer_2735_qthcview_momHandledBy_7e8cb9df_ie8s}}",
        binding: 'momHandledBy',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHandledBy: FormControl;

    @NgFormControl({
        id: 'momApplicant_aa975653_4q6u',
        name: "{{modalcontainer_2735_qthcview_momApplicant_aa975653_4q6u}}",
        binding: 'momApplicant',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momApplicant: FormControl;

    @NgFormControl({
        id: 'momAssignmentGroup_56ccd1f8_wsnf',
        name: "{{modalcontainer_2735_qthcview_momAssignmentGroup_56ccd1f8_wsnf}}",
        binding: 'momAssignmentGroup',
        updateOn: 'blur',
        defaultI18nValue: '所属作业组',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momAssignmentGroup: FormControl;

}