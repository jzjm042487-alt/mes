
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '关键工序管理vo',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'jobNumber',
        name: "{{jobNumber_a80bf06f_x7ki}}",
        binding: 'jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    jobNumber: FormControl;

    @NgFormControl({
        id: 'partDrawNumber',
        name: "{{partDrawNumber_54f551a3_i3i8}}",
        binding: 'partDrawNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件号',
    })
    partDrawNumber: FormControl;

    @NgFormControl({
        id: 'compDrawNumber',
        name: "{{compdrawNumber_c2e1fdb3_iz5y}}",
        binding: 'compDrawNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件号',
    })
    compDrawNumber: FormControl;

    @NgFormControl({
        id: 'processNumber',
        name: "{{processNumber_fa127746_19hr}}",
        binding: 'processNumber',
        updateOn: 'blur',
        defaultI18nValue: '流程号',
    })
    processNumber: FormControl;

    @NgFormControl({
        id: 'workCenter',
        name: "{{workCenter_bc589e7c_rtfe}}",
        binding: 'workCenter',
        updateOn: 'blur',
        defaultI18nValue: '工作中心',
    })
    workCenter: FormControl;

    @NgFormControl({
        id: 'specifications',
        name: "{{specifications_cc10869f_q97i}}",
        binding: 'specifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    specifications: FormControl;

    @NgFormControl({
        id: 'weight',
        name: "{{weight_26e7adfa_z9m1}}",
        binding: 'weight',
        updateOn: 'blur',
        defaultI18nValue: '重量',
    })
    weight: FormControl;

    @NgFormControl({
        id: 'materialQuality',
        name: "{{materialQuality_58e98b24_0mte}}",
        binding: 'materialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    materialQuality: FormControl;

    @NgFormControl({
        id: 'len',
        name: "{{len_c805dc3e_ggcc}}",
        binding: 'len',
        updateOn: 'blur',
        defaultI18nValue: '长度',
    })
    len: FormControl;

    @NgFormControl({
        id: 'cuttingMaterials',
        name: "{{cuttingMaterials_0385076e_6dg4}}",
        binding: 'cuttingMaterials',
        updateOn: 'blur',
        defaultI18nValue: '下料',
    })
    cuttingMaterials: FormControl;

    @NgFormControl({
        id: 'bevelingProcessing',
        name: "{{bevelingProcessing_30b4502f_6c4y}}",
        binding: 'bevelingProcessing',
        updateOn: 'blur',
        defaultI18nValue: '坡口加工',
    })
    bevelingProcessing: FormControl;

    @NgFormControl({
        id: 'splicingWelding',
        name: "{{splicingWelding_31f8d50f_d1qf}}",
        binding: 'splicingWelding',
        updateOn: 'blur',
        defaultI18nValue: '拼焊',
    })
    splicingWelding: FormControl;

    @NgFormControl({
        id: 'drawHoleLines',
        name: "{{drawHoleLines_e967a3b6_h8q1}}",
        binding: 'drawHoleLines',
        updateOn: 'blur',
        defaultI18nValue: '划孔线',
    })
    drawHoleLines: FormControl;

    @NgFormControl({
        id: 'drillBorHoles',
        name: "{{drillBorHoles_f045f6da_fjt9}}",
        binding: 'drillBorHoles',
        updateOn: 'blur',
        defaultI18nValue: '钻镗孔',
    })
    drillBorHoles: FormControl;

    @NgFormControl({
        id: 'circumferentialWeld',
        name: "{{circumferentialWeld_a0173d08_qp9m}}",
        binding: 'circumferentialWeld',
        updateOn: 'blur',
        defaultI18nValue: '环焊',
    })
    circumferentialWeld: FormControl;

    @NgFormControl({
        id: 'installEarPlates',
        name: "{{installEarPlates_d0124f63_y6dz}}",
        binding: 'installEarPlates',
        updateOn: 'blur',
        defaultI18nValue: '装耳板',
    })
    installEarPlates: FormControl;

    @NgFormControl({
        id: 'installLargePipes',
        name: "{{installLargePipes_df93e5c0_ml2b}}",
        binding: 'installLargePipes',
        updateOn: 'blur',
        defaultI18nValue: '装大管',
    })
    installLargePipes: FormControl;

    @NgFormControl({
        id: 'installSmallPipes',
        name: "{{installSmallPipes_0b977464_2a12}}",
        binding: 'installSmallPipes',
        updateOn: 'blur',
        defaultI18nValue: '装小管',
    })
    installSmallPipes: FormControl;

    @NgFormControl({
        id: 'installAccessories',
        name: "{{installAccessories_63419eec_ql4x}}",
        binding: 'installAccessories',
        updateOn: 'blur',
        defaultI18nValue: '装附件',
    })
    installAccessories: FormControl;

    @NgFormControl({
        id: 'installWaterPressureCover',
        name: "{{installWaterPressureCover_225f6c9b_n6wp}}",
        binding: 'installWaterPressureCover',
        updateOn: 'blur',
        defaultI18nValue: '装水压端盖',
    })
    installWaterPressureCover: FormControl;

    @NgFormControl({
        id: 'heatTreatment',
        name: "{{heatTreatment_429b9781_0a9d}}",
        binding: 'heatTreatment',
        updateOn: 'blur',
        defaultI18nValue: '热处理',
    })
    heatTreatment: FormControl;

    @NgFormControl({
        id: 'waterPressureTest',
        name: "{{waterPressureTest_8a977938_oe1v}}",
        binding: 'waterPressureTest',
        updateOn: 'blur',
        defaultI18nValue: '水压实验',
    })
    waterPressureTest: FormControl;

    @NgFormControl({
        id: 'drawMarginLines',
        name: "{{drawMarginLines_36f4db9f_u4b4}}",
        binding: 'drawMarginLines',
        updateOn: 'blur',
        defaultI18nValue: '画余量线',
    })
    drawMarginLines: FormControl;

}