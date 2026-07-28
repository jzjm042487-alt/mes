
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工具工装出入库表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'id',
        name: "{{id_4efb3d65_fipi}}",
        binding: 'id',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    id: FormControl;

    @NgFormControl({
        id: 'version',
        name: "{{version_9cf5ada2_ulnu}}",
        binding: 'version',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '版本',
    })
    version: FormControl;

    @NgFormControl({
        id: 'momApplicant',
        name: "{{momApplicant_1f2c4c93_h10y}}",
        binding: 'momApplicant',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
    })
    momApplicant: FormControl;

    @NgFormControl({
        id: 'momAssignmentGroup',
        name: "{{momAssignmentGroup_ad510733_00cc}}",
        binding: 'momAssignmentGroup',
        updateOn: 'blur',
        defaultI18nValue: '所属作业组',
    })
    momAssignmentGroup: FormControl;

    @NgFormControl({
        id: 'momDocumentStatus',
        name: "{{momDocumentStatus_e509b989_1s1d}}",
        binding: 'momDocumentStatus',
        updateOn: 'change',
        defaultI18nValue: '单据状态',
    })
    momDocumentStatus: FormControl;

    @NgFormControl({
        id: 'momDocumentTime',
        name: "{{momDocumentTime_4a0ea59b_2ot1}}",
        binding: 'momDocumentTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '单据时间',
    })
    momDocumentTime: FormControl;

    @NgFormControl({
        id: 'momDocumentType',
        name: "{{momDocumentType_c223ff15_arfd}}",
        binding: 'momDocumentType',
        updateOn: 'change',
        defaultI18nValue: '单据类型',
    })
    momDocumentType: FormControl;

    @NgFormControl({
        id: 'momHandledBy',
        name: "{{momHandledBy_da8f8545_0n29}}",
        binding: 'momHandledBy',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
    })
    momHandledBy: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_dbd33155_ur1x}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '单据编号',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momProcessName',
        name: "{{momProcessName_006344d5_ctgg}}",
        binding: 'momProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    momProcessName: FormControl;

    @NgFormControl({
        id: 'momWareHouseID',
        name: "{{momWareHouseID_b5867b1a_isz8}}",
        binding: 'momWareHouseID',
        updateOn: 'blur',
        defaultI18nValue: '出入库仓库(仓库信息 的ID)',
    })
    momWareHouseID: FormControl;

    @NgFormControl({
        id: 'momWorkShopId',
        name: "{{momWorkShopId_54830d37_g9vf}}",
        binding: 'momWorkShopId',
        updateOn: 'blur',
        defaultI18nValue: '数据所属车间',
    })
    momWorkShopId: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_f48c12fe_1co7}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momIssuedBy',
        name: "{{momIssuedBy_cece8d38_6aes}}",
        binding: 'momIssuedBy',
        updateOn: 'blur',
        defaultI18nValue: '发放人',
    })
    momIssuedBy: FormControl;

    @NgFormControl({
        id: 'momWareHouseName',
        name: "{{momWareHouseName_99af2225_dfy2}}",
        binding: 'momWareHouseName',
        updateOn: 'blur',
        defaultI18nValue: '出入库仓库名称',
    })
    momWareHouseName: FormControl;

    @NgFormControl({
        id: 'momDataState',
        name: "{{momDataState_5c90a7cb_ro7n}}",
        binding: 'momDataState',
        updateOn: 'change',
        defaultI18nValue: '数据状态(0:有效，1:无效)',
    })
    momDataState: FormControl;

    @NgFormControl({
        id: 'momReviewer',
        name: "{{momReviewer_69fbbf5f_3ffs}}",
        binding: 'momReviewer',
        updateOn: 'blur',
        defaultI18nValue: '审核人',
    })
    momReviewer: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_1b1b6357_49kb}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_1b1b6357_qe2o}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_1b1b6357_nwpe}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_1b1b6357_o0y1}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momType',
        name: "{{momType_095d2771_qprh}}",
        binding: 'momType',
        updateOn: 'change',
        defaultI18nValue: '类型（0：工具工装 1：劳保）',
    })
    momType: FormControl;

    @NgFormControl({
        id: 'billStatus.billState',
        name: "{{billStatus_BillState_f519107a_zwwu}}",
        binding: 'billStatus.billState',
        updateOn: 'change',
        defaultI18nValue: '状态',
    })
    billStatus_BillState: FormControl;

    @NgFormControl({
        id: 'processInstance.processInstance',
        name: "{{processInstance_ProcessInstance_3ae1f902_75t3}}",
        binding: 'processInstance.processInstance',
        updateOn: 'blur',
        defaultI18nValue: '流程实例',
    })
    processInstance_ProcessInstance: FormControl;

}