
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙记录卡',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'id',
        name: "{{id_dc2ec69a_55sw}}",
        binding: 'id',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    id: FormControl;

    @NgFormControl({
        id: 'version',
        name: "{{version_66949638_iajm}}",
        binding: 'version',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '版本',
    })
    version: FormControl;

    @NgFormControl({
        id: 'momHJGLId.momHJGLId',
        name: "{{momHJGLId_1a02c1b9_zruz}}",
        binding: 'momHJGLId.momHJGLId',
        updateOn: 'blur',
        defaultI18nValue: '烘机管理id',
    })
    momHJGLId: FormControl;

    @NgFormControl({
        id: 'momHJGLId.momHJGLId_ID',
        name: "{{momHJGLId_MomHJGLId_ID_eb4788b8_23ce}}",
        binding: 'momHJGLId.momHJGLId_ID',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    momHJGLId_MomHJGLId_ID: FormControl;

    @NgFormControl({
        id: 'momHJGLId.momHJGLId_MomDryingMachineNumber',
        name: "{{momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79}}",
        binding: 'momHJGLId.momHJGLId_MomDryingMachineNumber',
        updateOn: 'blur',
        defaultI18nValue: '烘机编号',
    })
    momHJGLId_MomHJGLId_MomDryingMachineNumber: FormControl;

    @NgFormControl({
        id: 'momHJGLId.momHJGLId_MomDryingMachineName',
        name: "{{momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb}}",
        binding: 'momHJGLId.momHJGLId_MomDryingMachineName',
        updateOn: 'blur',
        defaultI18nValue: '烘机名称',
    })
    momHJGLId_MomHJGLId_MomDryingMachineName: FormControl;

    @NgFormControl({
        id: 'momHJGLId.momHJGLId_MomDryingMachineType',
        name: "{{momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44}}",
        binding: 'momHJGLId.momHJGLId_MomDryingMachineType',
        updateOn: 'change',
        defaultI18nValue: '烘机类型',
    })
    momHJGLId_MomHJGLId_MomDryingMachineType: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId',
        name: "{{momInventoryId_794967ec_wtlf}}",
        binding: 'momInventoryId.momInventoryId',
        updateOn: 'blur',
        defaultI18nValue: '库存明细id',
    })
    momInventoryId: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_ID',
        name: "{{momInventoryId_MomInventoryId_ID_22f10d7e_spst}}",
        binding: 'momInventoryId.momInventoryId_ID',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    momInventoryId_MomInventoryId_ID: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomPhysicallnventory',
        name: "{{momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz}}",
        binding: 'momInventoryId.momInventoryId_MomPhysicallnventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
    })
    momInventoryId_MomInventoryId_MomPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomMaterialId',
        name: "{{momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm}}",
        binding: 'momInventoryId.momInventoryId_MomMaterialId',
        updateOn: 'blur',
        defaultI18nValue: '物料信息id',
    })
    momInventoryId_MomInventoryId_MomMaterialId: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomGoodsAllocationId',
        name: "{{momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5}}",
        binding: 'momInventoryId.momInventoryId_MomGoodsAllocationId',
        updateOn: 'blur',
        defaultI18nValue: '货位id',
    })
    momInventoryId_MomInventoryId_MomGoodsAllocationId: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomInspectionCode',
        name: "{{momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna}}",
        binding: 'momInventoryId.momInventoryId_MomInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInventoryId_MomInventoryId_MomInspectionCode: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomPeriodValidity',
        name: "{{momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k}}",
        binding: 'momInventoryId.momInventoryId_MomPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momInventoryId_MomInventoryId_MomPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',
        name: "{{momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf}}",
        binding: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',
        name: "{{momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh}}",
        binding: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark',
        name: "{{momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li}}",
        binding: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',
        name: "{{momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f}}",
        binding: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit',
        name: "{{momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l}}",
        binding: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation',
        name: "{{momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r}}",
        binding: 'momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomStartBakingTime',
        name: "{{momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81}}",
        binding: 'momInventoryId.momInventoryId_MomStartBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '开始烘焙时间',
    })
    momInventoryId_MomInventoryId_MomStartBakingTime: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomEndBakingTime',
        name: "{{momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk}}",
        binding: 'momInventoryId.momInventoryId_MomEndBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '完成烘焙时间',
    })
    momInventoryId_MomInventoryId_MomEndBakingTime: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomActualMinTemp',
        name: "{{momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h}}",
        binding: 'momInventoryId.momInventoryId_MomActualMinTemp',
        updateOn: 'blur',
        defaultI18nValue: '实际最低温度',
    })
    momInventoryId_MomInventoryId_MomActualMinTemp: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomActualMaxTemp',
        name: "{{momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux}}",
        binding: 'momInventoryId.momInventoryId_MomActualMaxTemp',
        updateOn: 'blur',
        defaultI18nValue: '实际最高温度',
    })
    momInventoryId_MomInventoryId_MomActualMaxTemp: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomReachTempTime',
        name: "{{momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm}}",
        binding: 'momInventoryId.momInventoryId_MomReachTempTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '达到温度时间',
    })
    momInventoryId_MomInventoryId_MomReachTempTime: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId',
        name: "{{momEmployeeId_6f2af5fd_jkld}}",
        binding: 'momEmployeeId.momEmployeeId',
        updateOn: 'blur',
        defaultI18nValue: '操作人',
    })
    momEmployeeId: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_ID',
        name: "{{momEmployeeId_MomEmployeeId_ID_1e847470_bwac}}",
        binding: 'momEmployeeId.momEmployeeId_ID',
        updateOn: 'blur',
        defaultI18nValue: 'ID',
    })
    momEmployeeId_MomEmployeeId_ID: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Code',
        name: "{{momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3}}",
        binding: 'momEmployeeId.momEmployeeId_Code',
        updateOn: 'blur',
        defaultI18nValue: '编号',
    })
    momEmployeeId_MomEmployeeId_Code: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Name',
        name: "{{momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia}}",
        binding: 'momEmployeeId.momEmployeeId_Name',
        updateOn: 'blur',
        defaultI18nValue: '名称',
    })
    momEmployeeId_MomEmployeeId_Name: FormControl;

    @NgFormControl({
        id: 'momCreateEdit',
        name: "{{momCreateEdit_9b7d73e4_2xcs}}",
        binding: 'momCreateEdit',
        updateOn: 'blur',
        defaultI18nValue: '数据新增和更新的人和时间',
    })
    momCreateEdit: FormControl;

    @NgFormControl({
        id: 'momDataState',
        name: "{{momDataState_05b9b511_s22g}}",
        binding: 'momDataState',
        updateOn: 'change',
        defaultI18nValue: '数据状态(0:有效，1:无效)',
    })
    momDataState: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId',
        name: "{{momMigrationTaskId_6b44afb3_h4zh}}",
        binding: 'momMigrationTaskId.momMigrationTaskId',
        updateOn: 'blur',
        defaultI18nValue: '移库任务主表Id',
    })
    momMigrationTaskId: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_ID',
        name: "{{momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_ID',
        updateOn: 'blur',
        defaultI18nValue: '主键',
    })
    momMigrationTaskId_MomMigrationTaskId_ID: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomExecutionStatus',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomExecutionStatus',
        updateOn: 'change',
        defaultI18nValue: '执行状态 (0: 未开始 1：执行中 2：已完成）',
    })
    momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomTansferTime',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomTansferTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '移库时间',
    })
    momMigrationTaskId_MomMigrationTaskId_MomTansferTime: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomTaskTime',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomTaskTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '任务时间',
    })
    momMigrationTaskId_MomMigrationTaskId_MomTaskTime: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomEmployeeld',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomEmployeeld',
        updateOn: 'blur',
        defaultI18nValue: '申请人',
    })
    momMigrationTaskId_MomMigrationTaskId_MomEmployeeld: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomGenerationMethod',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomGenerationMethod',
        updateOn: 'change',
        defaultI18nValue: '生成方式 (0: 手动生成 1：自动生成）',
    })
    momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomTaskNumber',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomTaskNumber',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    momMigrationTaskId_MomMigrationTaskId_MomTaskNumber: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomWarehouseId',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomWarehouseId',
        updateOn: 'blur',
        defaultI18nValue: '作业仓库',
    })
    momMigrationTaskId_MomMigrationTaskId_MomWarehouseId: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomBakingTime',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomBakingTime',
        updateOn: 'blur',
        defaultI18nValue: '烘焙时间',
    })
    momMigrationTaskId_MomMigrationTaskId_MomBakingTime: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomBakingTemperature',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomBakingTemperature',
        updateOn: 'blur',
        defaultI18nValue: '烘焙温度',
    })
    momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume',
        updateOn: 'blur',
        defaultI18nValue: '总烘焙量',
    })
    momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume',
        updateOn: 'blur',
        defaultI18nValue: '待烘焙量',
    })
    momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume: FormControl;

    @NgFormControl({
        id: 'momMigrationTaskId.momMigrationTaskId_MomBakingDetails',
        name: "{{momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo}}",
        binding: 'momMigrationTaskId.momMigrationTaskId_MomBakingDetails',
        updateOn: 'blur',
        defaultI18nValue: '烘焙明细',
    })
    momMigrationTaskId_MomMigrationTaskId_MomBakingDetails: FormControl;

    @NgFormControl({
        id: 'momBakingStatus',
        name: "{{momBakingStatus_a66717e1_6khh}}",
        binding: 'momBakingStatus',
        updateOn: 'change',
        defaultI18nValue: '烘焙状态（郭老板，烘焙执行app用）',
    })
    momBakingStatus: FormControl;

    @NgFormControl({
        id: 'momBakingStartTime',
        name: "{{momBakingStartTime_f665732b_7pvm}}",
        binding: 'momBakingStartTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '烘焙开始时间（郭老板，烘焙执行app用）',
    })
    momBakingStartTime: FormControl;

    @NgFormControl({
        id: 'momBakingEndTime',
        name: "{{momBakingEndTime_a17aa565_bqtu}}",
        binding: 'momBakingEndTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '烘焙结束时间（郭老板，烘焙执行app用）',
    })
    momBakingEndTime: FormControl;

    @NgFormControl({
        id: 'momBWStartTime',
        name: "{{momBWStartTime_5b2f7a2d_zve0}}",
        binding: 'momBWStartTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '保温开始时间（郭老板，烘焙执行app用）',
    })
    momBWStartTime: FormControl;

    @NgFormControl({
        id: 'momMaxBWTime',
        name: "{{momMaxBWTime_7977ac46_golj}}",
        binding: 'momMaxBWTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最大保温时间（郭老板，烘焙执行app用）',
    })
    momMaxBWTime: FormControl;

    @NgFormControl({
        id: 'momMaxFurnacesNum',
        name: "{{momMaxFurnacesNum_09009124_wq7m}}",
        binding: 'momMaxFurnacesNum',
        updateOn: 'blur',
        defaultI18nValue: '最大装炉量（郭老板，烘焙执行app用）',
    })
    momMaxFurnacesNum: FormControl;

    @NgFormControl({
        id: 'momActualFurnacesNum',
        name: "{{momActualFurnacesNum_39c43cd9_isu3}}",
        binding: 'momActualFurnacesNum',
        updateOn: 'blur',
        defaultI18nValue: '实际装炉量（郭老板，烘焙执行app用）',
    })
    momActualFurnacesNum: FormControl;

    @NgFormControl({
        id: 'momType',
        name: "{{momType_ad7d6a3e_i78x}}",
        binding: 'momType',
        updateOn: 'blur',
        defaultI18nValue: '数据区分（列表过滤用-----正常烘焙）',
    })
    momType: FormControl;

}