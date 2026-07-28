
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件借用还回记录表',
    enableValidate: true
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWarehouseId.momWarehouseId_MomWarehouseName',
        name: "{{momWarehouseId_MomWarehouseId_MomWarehouseName_d2fd2538_a678}}",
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
        id: 'momJCProductionPlanID.momJCProductionPlanID_momJobNumber',
        name: "{{momJCProductionPlanID_MomJCProductionPlanID_momJobNumber_46d04ccf_lqv8}}",
        binding: 'momJCProductionPlanID.momJCProductionPlanID_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '借出工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momJCProductionPlanID_MomJCProductionPlanID_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingNumber',
        name: "{{momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber_083ce436_1p6a}}",
        binding: 'momJCProductionPlanID.momJCProductionPlanID_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '借出部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momJCProductionPlanID_MomJCProductionPlanID_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momJRProductionPlanID.momJRProductionPlanID_momJobNumber',
        name: "{{momJRProductionPlanID_MomJRProductionPlanID_momJobNumber_cd053dd6_pahe}}",
        binding: 'momJRProductionPlanID.momJRProductionPlanID_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '借用工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momJRProductionPlanID_MomJRProductionPlanID_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingNumber',
        name: "{{momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber_b4099a82_okao}}",
        binding: 'momJRProductionPlanID.momJRProductionPlanID_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '借用部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momJRProductionPlanID_MomJRProductionPlanID_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_Drawing',
        name: "{{momPartList_MomPartList_Drawing_8c67a16f_7vvs}}",
        binding: 'momPartList.momPartList_Drawing',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_Drawing: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompCode',
        name: "{{momPartList_MomPartList_CompCode_ac8fc1ac_yv0i}}",
        binding: 'momPartList.momPartList_CompCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_CompCode: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_CompName',
        name: "{{momPartList_MomPartList_CompName_96a3a23e_3ixw}}",
        binding: 'momPartList.momPartList_CompName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_CompName: FormControl;

    @NgFormControl({
        id: 'momJCNumber',
        name: "{{momJCNumber_f713fdbd_zy51}}",
        binding: 'momJCNumber',
        updateOn: 'blur',
        defaultI18nValue: '借用数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momJCNumber: FormControl;

    @NgFormControl({
        id: 'momJRNumber',
        name: "{{momJRNumber_0b2f3d07_36ee}}",
        binding: 'momJRNumber',
        updateOn: 'blur',
        defaultI18nValue: '已还回数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momJRNumber: FormControl;

    @NgFormControl({
        id: 'momJLStatus',
        name: "{{momJLStatus_a0689aba_foxn}}",
        binding: 'momJLStatus',
        updateOn: 'change',
        defaultI18nValue: '借出借入状态',
    })
    momJLStatus: FormControl;

    @NgFormControl({
        id: 'momHandledBy.momHandledBy_Name',
        name: "{{momHandledBy_MomHandledBy_Name_baa4752d_0fb3}}",
        binding: 'momHandledBy.momHandledBy_Name',
        updateOn: 'blur',
        defaultI18nValue: '借用人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momHandledBy_MomHandledBy_Name: FormControl;

    @NgFormControl({
        id: 'momJCTime',
        name: "{{momJCTime_2baf7dd3_k75r}}",
        binding: 'momJCTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '借出时间',
    })
    momJCTime: FormControl;

    @NgFormControl({
        id: 'momHHTime',
        name: "{{momHHTime_b0b29d54_ppf9}}",
        binding: 'momHHTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '还回时间',
    })
    momHHTime: FormControl;

    @NgFormControl({
        id: 'momPartList.momPartList_SeqNo',
        name: "{{momPartList_MomPartList_SeqNo_8b25da9f_hgzx}}",
        binding: 'momPartList.momPartList_SeqNo',
        updateOn: 'blur',
        defaultI18nValue: '序号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartList_MomPartList_SeqNo: FormControl;

    @NgFormControl({
        id: 'momNotNumber',
        name: "{{momNotNumber_ff20bfd7_m31c}}",
        binding: 'momNotNumber',
        updateOn: 'blur',
        defaultI18nValue: '未还回数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    momNotNumber: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_776e189f_ogo2}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '本次还回数量',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momReturnNumber',
        name: "{{momReturnNumber_4773a0d5_s37u}}",
        binding: 'momReturnNumber',
        updateOn: 'blur',
        defaultI18nValue: '本次还回数量',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momReturnNumber: FormControl;

    @NgFormControl({
        id: 'momTeamId.momTeamId_MomTeamName',
        name: "{{momTeamId_MomTeamId_MomTeamName_526f9bb8_mgen}}",
        binding: 'momTeamId.momTeamId_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '领用班组',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTeamId_MomTeamId_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momRecipient.momRecipient_Name',
        name: "{{momRecipient_MomRecipient_Name_cb59d396_wpnx}}",
        binding: 'momRecipient.momRecipient_Name',
        updateOn: 'blur',
        defaultI18nValue: '领用人',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momRecipient_MomRecipient_Name: FormControl;

}