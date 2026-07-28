
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '库存明细',
    enableValidate: false
})

@Injectable()
export class Externalcontainer2057dgmomglsymkcmxDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomMaterialCode_bab598da_s8fy}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomMaterialName_fdbf8a89_kcbw}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomSpecifications_13417c10_28h9}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomMark_4ab52713_aaze}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomUnit',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momMaterialId_MomMaterialId_MomUnit_00ef83a8_omb1}}",
        binding: 'momMaterialId.momMaterialId_MomUnit',
        updateOn: 'blur',
        defaultI18nValue: '单位',
    })
    momMaterialId_MomMaterialId_MomUnit: FormControl;

    @NgFormControl({
        id: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_72fcc8c2_fj7b}}",
        binding: 'momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation',
        updateOn: 'blur',
        defaultI18nValue: '货位',
    })
    momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation: FormControl;

    @NgFormControl({
        id: 'momStartBakingTime',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momStartBakingTime_dd27dd06_4k2w}}",
        binding: 'momStartBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '开始烘焙时间',
    })
    momStartBakingTime: FormControl;

    @NgFormControl({
        id: 'momEndBakingTime',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momEndBakingTime_9b9169c5_9xwm}}",
        binding: 'momEndBakingTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '完成烘焙时间',
    })
    momEndBakingTime: FormControl;

    @NgFormControl({
        id: 'momPhysicallnventory',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momPhysicallnventory_3ad243b1_cl8r}}",
        binding: 'momPhysicallnventory',
        updateOn: 'blur',
        defaultI18nValue: '实物库存',
    })
    momPhysicallnventory: FormControl;

    @NgFormControl({
        id: 'momInspectionCode',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momInspectionCode_3ff0796e_2ro8}}",
        binding: 'momInspectionCode',
        updateOn: 'blur',
        defaultI18nValue: '检验编码',
    })
    momInspectionCode: FormControl;

    @NgFormControl({
        id: 'momPeriodValidity',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momPeriodValidity_8dc4efe1_1ija}}",
        binding: 'momPeriodValidity',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '有效期',
    })
    momPeriodValidity: FormControl;

    @NgFormControl({
        id: 'momBakingCount',
        name: "{{externalcontainer_2057_dgmomglsymkcmx_momBakingCount_3933c652_5irt}}",
        binding: 'momBakingCount',
        updateOn: 'blur',
        defaultI18nValue: '烘焙次数',
    })
    momBakingCount: FormControl;

}