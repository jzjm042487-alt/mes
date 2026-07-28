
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
        name: "{{momReplaceReturnState_68fe6892_kc7o}}",
        binding: 'momReplaceReturnState',
        updateOn: 'change',
        defaultI18nValue: '更换还回状态',
    })
    momReplaceReturnState: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialCode',
        name: "{{momToolinaId_MomToolinaId_MomMaterialCode_818670c2_ovvu}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码/图号',
    })
    momToolinaId_MomToolinaId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialName',
        name: "{{momToolinaId_MomToolinaId_MomMaterialName_acd08c61_s7nd}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momToolinaId_MomToolinaId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomMaterialType',
        name: "{{momToolinaId_MomToolinaId_MomMaterialType_4109cd00_lnn1}}",
        binding: 'momToolinaId.momToolinaId_MomMaterialType',
        updateOn: 'blur',
        defaultI18nValue: '物料类型',
    })
    momToolinaId_MomToolinaId_MomMaterialType: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomModelNumber',
        name: "{{momToolinaId_MomToolinaId_MomModelNumber_16f49e07_x4t1}}",
        binding: 'momToolinaId.momToolinaId_MomModelNumber',
        updateOn: 'blur',
        defaultI18nValue: '型号',
    })
    momToolinaId_MomToolinaId_MomModelNumber: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomSpecification',
        name: "{{momToolinaId_MomToolinaId_MomSpecification_ef05ba3b_ukvx}}",
        binding: 'momToolinaId.momToolinaId_MomSpecification',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momToolinaId_MomToolinaId_MomSpecification: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomType',
        name: "{{momToolinaId_MomToolinaId_MomType_1c4c6ead_sgg3}}",
        binding: 'momToolinaId.momToolinaId_MomType',
        updateOn: 'blur',
        defaultI18nValue: '分类',
    })
    momToolinaId_MomToolinaId_MomType: FormControl;

    @NgFormControl({
        id: 'momToolinaId.momToolinaId_MomUnit',
        name: "{{momToolinaId_MomToolinaId_MomUnit_14529932_g5gi}}",
        binding: 'momToolinaId.momToolinaId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momToolinaId_MomToolinaId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momReplacementTime',
        name: "{{momReplacementTime_d0011838_cla7}}",
        binding: 'momReplacementTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '更换时间',
    })
    momReplacementTime: FormControl;

    @NgFormControl({
        id: 'momReplacement',
        name: "{{momReplacement_94e47059_e4d5}}",
        binding: 'momReplacement',
        updateOn: 'blur',
        defaultI18nValue: '更换人（库管）',
    })
    momReplacement: FormControl;

    @NgFormControl({
        id: 'momReplaceReason',
        name: "{{momReplaceReason_3c6d6a8a_bdsx}}",
        binding: 'momReplaceReason',
        updateOn: 'blur',
        defaultI18nValue: '更换原因',
    })
    momReplaceReason: FormControl;

    @NgFormControl({
        id: 'momReturnTime',
        name: "{{momReturnTime_50dd3d72_v6ny}}",
        binding: 'momReturnTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '预计还回时间',
    })
    momReturnTime: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{momNumber_e4fd2d38_emuu}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '更换/还回数量',
    })
    momNumber: FormControl;

    @NgFormControl({
        id: 'momRealReturnTime',
        name: "{{momRealReturnTime_168b656a_zede}}",
        binding: 'momRealReturnTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '实际还回时间',
    })
    momRealReturnTime: FormControl;

    @NgFormControl({
        id: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        name: "{{momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_42a8e00e_ej1a}}",
        binding: 'momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName: FormControl;

    @NgFormControl({
        id: 'momGoodSalLocationId.momGoodSalLocationId_MomWarehouseName',
        name: "{{momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName_044c4868_syua}}",
        binding: 'momGoodSalLocationId.momGoodSalLocationId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momGoodSalLocationId_MomGoodSalLocationId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momPassOrNotPass',
        name: "{{momPassOrNotPass_9f23b5cb_lduh}}",
        binding: 'momPassOrNotPass',
        updateOn: 'blur',
        defaultI18nValue: '是否通过（0：通过 1：不通过）',
    })
    momPassOrNotPass: FormControl;

    @NgFormControl({
        id: 'momProcessType',
        name: "{{momProcessType_1934aedb_pfhf}}",
        binding: 'momProcessType',
        updateOn: 'blur',
        defaultI18nValue: '处理类型（0：报废 1：维修）',
    })
    momProcessType: FormControl;

    @NgFormControl({
        id: 'momProcessState',
        name: "{{momProcessState_a24759a8_ycqy}}",
        binding: 'momProcessState',
        updateOn: 'change',
        defaultI18nValue: '处理状态',
    })
    momProcessState: FormControl;

    @NgFormControl({
        id: 'momProcessUser.momProcessUser_Name',
        name: "{{momProcessUser_MomProcessUser_Name_5fdf273d_6ehb}}",
        binding: 'momProcessUser.momProcessUser_Name',
        updateOn: 'blur',
        defaultI18nValue: '名称',
    })
    momProcessUser_MomProcessUser_Name: FormControl;

}