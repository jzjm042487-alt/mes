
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
        id: 'momHJGLId.momHJGLId_MomDryingMachineName',
        name: "{{momHJGLId_MomHJGLId_MomDryingMachineName_7b7e053a_rs10}}",
        binding: 'momHJGLId.momHJGLId_MomDryingMachineName',
        updateOn: 'blur',
        defaultI18nValue: '烘机名称',
    })
    momHJGLId_MomHJGLId_MomDryingMachineName: FormControl;

    @NgFormControl({
        id: 'momEmployeeId.momEmployeeId_Name',
        name: "{{momEmployeeId_MomEmployeeId_Name_74273ca4_bhxa}}",
        binding: 'momEmployeeId.momEmployeeId_Name',
        updateOn: 'blur',
        defaultI18nValue: '操作人',
    })
    momEmployeeId_MomEmployeeId_Name: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation',
        name: "{{momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_b733fefb_hpzm}}",
        binding: 'momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomStartBakingTime',
        name: "{{momInventoryId_MomInventoryId_MomStartBakingTime_2c4e4aeb_94yj}}",
        binding: 'momInventoryId.momInventoryId_MomStartBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '开始烘焙时间',
    })
    momInventoryId_MomInventoryId_MomStartBakingTime: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomEndBakingTime',
        name: "{{momInventoryId_MomInventoryId_MomEndBakingTime_d9d3c7fe_gq17}}",
        binding: 'momInventoryId.momInventoryId_MomEndBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '完成烘焙时间',
    })
    momInventoryId_MomInventoryId_MomEndBakingTime: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomActualMinTemp',
        name: "{{momInventoryId_MomInventoryId_MomActualMinTemp_110019be_4741}}",
        binding: 'momInventoryId.momInventoryId_MomActualMinTemp',
        updateOn: 'blur',
        defaultI18nValue: '实际最低温度',
    })
    momInventoryId_MomInventoryId_MomActualMinTemp: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomActualMaxTemp',
        name: "{{momInventoryId_MomInventoryId_MomActualMaxTemp_4c4d2d18_c116}}",
        binding: 'momInventoryId.momInventoryId_MomActualMaxTemp',
        updateOn: 'blur',
        defaultI18nValue: '实际最高温度',
    })
    momInventoryId_MomInventoryId_MomActualMaxTemp: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomReachTempTime',
        name: "{{momInventoryId_MomInventoryId_MomReachTempTime_effaf34b_p3do}}",
        binding: 'momInventoryId.momInventoryId_MomReachTempTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '达到温度时间',
    })
    momInventoryId_MomInventoryId_MomReachTempTime: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomMaterialId_MomMaterialCode',
        name: "{{momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode_b44c3e8c_l75t}}",
        binding: 'momInventoryId.momInventoryId_MomMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomMaterialId_MomMaterialName',
        name: "{{momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName_278fc16c_tbtp}}",
        binding: 'momInventoryId.momInventoryId_MomMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomMaterialId_MomMark',
        name: "{{momInventoryId_MomInventoryId_MomMaterialId_MomMark_e6bdf0dc_zic1}}",
        binding: 'momInventoryId.momInventoryId_MomMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momInventoryId_MomInventoryId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomMaterialId_MomSpecifications',
        name: "{{momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications_e9042099_cwzt}}",
        binding: 'momInventoryId.momInventoryId_MomMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momInventoryId.momInventoryId_MomMaterialId_MomUnit',
        name: "{{momInventoryId_MomInventoryId_MomMaterialId_MomUnit_1bbd059e_u7n6}}",
        binding: 'momInventoryId.momInventoryId_MomMaterialId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momInventoryId_MomInventoryId_MomMaterialId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{momInspectionCode_a7975dd4_yxox}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momBakingNumber',
        name: "{{momBakingNumber_6b211d32_ko3s}}",
        binding: 'momBakingNumber',
        updateOn: 'blur',
        defaultI18nValue: '烘焙数量',
    })
    momBakingNumber: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{momBakingCount_aa6de294_te3j}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
    })
    momBakingCount: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_5dffa7b5_2kma}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '记录操作时间',
    })
    momCreateEdit_CreatedOn: FormControl;

}