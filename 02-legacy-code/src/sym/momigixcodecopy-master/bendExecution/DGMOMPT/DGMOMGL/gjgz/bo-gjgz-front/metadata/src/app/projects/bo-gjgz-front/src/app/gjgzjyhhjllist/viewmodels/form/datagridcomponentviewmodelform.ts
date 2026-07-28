
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工具工装借用还回记录表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momReplaceReturnState',
        name: "{{momReplaceReturnState_3fd006b7_n9xw}}",
        binding: 'momReplaceReturnState',
        updateOn: 'change',
        defaultI18nValue: '更换还回状态',
    })
    momReplaceReturnState: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialCode',
        name: "{{momToolinaId_MomToolinaId_MomMaterialCode_3093fbc2_jc6w}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码/图号',
    })
    momToolinaId_MomToolinaId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialName',
        name: "{{momToolinaId_MomToolinaId_MomMaterialName_b4d17582_kiw9}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momToolinaId_MomToolinaId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialType',
        name: "{{momToolinaId_MomToolinaId_MomMaterialType_7c9f0d78_f1gz}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialType',
        updateOn: 'blur',
        defaultI18nValue: '物料类型',
    })
    momToolinaId_MomToolinaId_MomMaterialType: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomModelNumber',
        name: "{{momToolinaId_MomToolinaId_MomModelNumber_71b9337a_5a6d}}",
        binding: 'momToolinaId.momToolinaId_MomModelNumber',
        updateOn: 'blur',
        defaultI18nValue: '型号',
    })
    momToolinaId_MomToolinaId_MomModelNumber: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomSpecification',
        name: "{{momToolinaId_MomToolinaId_MomSpecification_52717d5b_04ll}}",
        binding: 'momToolinaId.momToolinaId_MomSpecification',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momToolinaId_MomToolinaId_MomSpecification: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomType',
        name: "{{momToolinaId_MomToolinaId_MomType_eba8e0ef_0m8e}}",
        binding: 'momToolinaId.momToolinaId_MomType',
        updateOn: 'blur',
        defaultI18nValue: '分类',
    })
    momToolinaId_MomToolinaId_MomType: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomUnit',
        name: "{{momToolinaId_MomToolinaId_MomUnit_b6987169_3b9t}}",
        binding: 'momToolinaId.momToolinaId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momToolinaId_MomToolinaId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momReplacementTime',
        name: "{{momReplacementTime_48aa2594_08d5}}",
        binding: 'momReplacementTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '更换时间',
    })
    momReplacementTime: FormControl;

    @NgFormControl({
        id: 'momReplacement',
        name: "{{momReplacement_d8d45e25_mvjr}}",
        binding: 'momReplacement',
        updateOn: 'blur',
        defaultI18nValue: '更换人（库管）',
    })
    momReplacement: FormControl;

    @NgFormControl({
        id: 'momReplaceReason',
        name: "{{momReplaceReason_a90e9630_9axp}}",
        binding: 'momReplaceReason',
        updateOn: 'blur',
        defaultI18nValue: '更换原因',
    })
    momReplaceReason: FormControl;

    @NgFormControl({
        id: 'momReturnTime',
        name: "{{momReturnTime_dae02197_bqkx}}",
        binding: 'momReturnTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '预计还回时间',
    })
    momReturnTime: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_4130c9b2_q5ec}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '更换/还回数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momRealReturnTime',
        name: "{{momRealReturnTime_c338f269_8lb5}}",
        binding: 'momRealReturnTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '实际还回时间',
    })
    momRealReturnTime: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_a961503e_zci7}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation',
        name: "{{momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_6c922d18_gasb}}",
        binding: 'momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_82c41195_v7m4}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '经手人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momPassOrNotPass',
        name: "{{momPassOrNotPass_9adbeda7_z7m7}}",
        binding: 'momPassOrNotPass',
        updateOn: 'blur',
        defaultI18nValue: '是否通过',
    })
    momPassOrNotPass: FormControl;

    @NgFormControl({
        id: 'momWorkShopId',
        name: "{{momWorkShopId_65f6c253_u422}}",
        binding: 'momWorkShopId',
        updateOn: 'blur',
        defaultI18nValue: '所属车间ID',
    })
    momWorkShopId: FormControl;

    @NgFormControl({
        id: 'momProcessType',
        name: "{{momProcessType_6212336e_zgb7}}",
        binding: 'momProcessType',
        updateOn: 'change',
        defaultI18nValue: '处理类型',
    })
    momProcessType: FormControl;

    @NgFormControl({
        id: 'momProcessState',
        name: "{{momProcessState_a0429698_dg5v}}",
        binding: 'momProcessState',
        updateOn: 'change',
        defaultI18nValue: '处理状态',
    })
    momProcessState: FormControl;

    @NgFormControl({
        id: 'billStatus.billState',
        name: "{{billStatus_BillState_f0bf3b7b_zk7y}}",
        binding: 'billStatus.billState',
        updateOn: 'change',
        defaultI18nValue: '状态',
    })
    billStatus_BillState: FormControl;

    @NgFormControl({
        id: 'processInstance.processInstance',
        name: "{{processInstance_ProcessInstance_9295df32_jqr9}}",
        binding: 'processInstance.processInstance',
        updateOn: 'blur',
        defaultI18nValue: '流程实例',
    })
    processInstance_ProcessInstance: FormControl;

    @NgFormControl({
        id: 'beforeReplacementBS',
        name: "{{beforeReplacementBS_083062d8_x0kt}}",
        binding: 'beforeReplacementBS',
        updateOn: 'blur',
        defaultI18nValue: '更换前唯一标识',
    })
    beforeReplacementBS: FormControl;

    @NgFormControl({
        id: 'afterReplacementBS',
        name: "{{afterReplacementBS_556b85c6_76j8}}",
        binding: 'afterReplacementBS',
        updateOn: 'blur',
        defaultI18nValue: '更换后唯一标识',
    })
    afterReplacementBS: FormControl;

}