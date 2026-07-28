
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组派工单报工',
    enableValidate: true
})

@Injectable()
export class Modalcontainer6964hqyreportwindowBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCompletedQuantNo_9e98d080_snh0',
        name: "{{modalcontainer_6964_hqyreportwindow_momCompletedQuantNo_9e98d080_snh0}}",
        binding: 'momCompletedQuantNo',
        updateOn: 'blur',
        valueChanged: 'basicformviewmodelmomCompletedQuantNoFieldValueChanged21',
        defaultI18nValue: '完工数量',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCompletedQuantNo: FormControl;

    @NgFormControl({
        id: 'momEndTime_55b720f1_awr7',
        name: "{{modalcontainer_6964_hqyreportwindow_momEndTime_55b720f1_awr7}}",
        binding: 'momEndTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '完工时间',
    })
    momEndTime: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_353dce02_t7ba',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_353dce02_t7ba}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_ca500285_bhup',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_ca500285_bhup}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_fb409526_g5c2',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_fb409526_g5c2}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_da0dd217_czf5',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_da0dd217_czf5}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification_91c8779c_w0al',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification_91c8779c_w0al}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification_MomSpecification',
        updateOn: 'blur',
        defaultI18nValue: '规格材质',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName_0eee1599_ofr2',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName_0eee1599_ofr2}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent_7e83c436_08t2',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent_7e83c436_08t2}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processContent',
        updateOn: 'blur',
        defaultI18nValue: '工序内容',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber_5b07ccd0_k70w',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber_5b07ccd0_k70w}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processSerialNumber',
        updateOn: 'blur',
        defaultI18nValue: '工序序号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour_bd02a2ed_i1o6',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour_bd02a2ed_i1o6}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_singleManHour',
        updateOn: 'blur',
        defaultI18nValue: '单件工时',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour_bb0f5a91_gknv',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour_bb0f5a91_gknv}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_quasiManHour',
        updateOn: 'blur',
        defaultI18nValue: '准结工时',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour_36421430_u29d',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour_36421430_u29d}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_baseTotalManHour',
        updateOn: 'blur',
        defaultI18nValue: '总工时',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_planDate_b60c24fb_nqgt',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_planDate_b60c24fb_nqgt}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_planDate',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '计划日期',
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_planDate: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName_940c4b45_wghz',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName_940c4b45_wghz}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_teamId_MomTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName: FormControl;

    @NgFormControl({
        id: 'momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_ca7024e6_e01j',
        name: "{{modalcontainer_6964_hqyreportwindow_momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_ca7024e6_e01j}}",
        binding: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo',
        updateOn: 'blur',
        defaultI18nValue: '批次号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo: FormControl;

    @NgFormControl({
        id: 'momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq',
        name: "{{modalcontainer_6964_hqyreportwindow_momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq}}",
        binding: 'momClassesId.momClassesId_MomClassesName',
        updateOn: 'blur',
        defaultI18nValue: '班次名称',
    })
    momClassesId_MomClassesId_MomClassesName: FormControl;

}