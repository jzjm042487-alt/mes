
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '103库存预警配置表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momInventoryUpperLimit',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryUpperLimit_a4156454_4iss}}",
        binding: 'momInventoryUpperLimit',
        updateOn: 'blur',
        valueChanged: 'momInventoryUpperLimitFieldValueChanged',
        defaultI18nValue: '库存上限',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            },
            {
                type: 'minValue',
                constraints: [1],
            },
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momInventoryUpperLimit: FormControl;

    @NgFormControl({
        id: 'momInventoryLowerLimit',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryLowerLimit_e3313f8e_wc98}}",
        binding: 'momInventoryLowerLimit',
        updateOn: 'blur',
        valueChanged: 'momInventoryUpperLimitFieldValueChanged',
        defaultI18nValue: '库存下限',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            },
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
    momInventoryLowerLimit: FormControl;

    @NgFormControl({
        id: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momConfigurationState',
        name: "{{modalcontainer_2048_dgmomglhqyckyjpzcard_momConfigurationState_0d819bdc_jf9v}}",
        binding: 'momConfigurationState',
        updateOn: 'change',
        defaultI18nValue: '配置状态',
    })
    momConfigurationState: FormControl;

}