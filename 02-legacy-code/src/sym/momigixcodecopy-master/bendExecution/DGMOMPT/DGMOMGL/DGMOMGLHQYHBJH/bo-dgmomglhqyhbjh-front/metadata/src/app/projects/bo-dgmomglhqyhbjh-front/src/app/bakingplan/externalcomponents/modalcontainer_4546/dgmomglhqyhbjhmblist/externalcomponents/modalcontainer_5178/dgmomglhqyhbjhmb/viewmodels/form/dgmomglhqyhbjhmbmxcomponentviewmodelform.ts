
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划模板明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer5178dgmomglhqyhbjhmbDgmomglhqyhbjhmbmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMaterialCode_171653d9_d0vk}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMaterialName_ade569fe_9qgt}}",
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
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomMark_763fa0e0_rtwy}}",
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
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momMaterialId_MomMaterialId_MomSpecifications_71f393b8_nsp5}}",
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
        id: 'momSafetyStock',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_momSafetyStock_dbb9665e_mrlg}}",
        binding: 'momSafetyStock',
        updateOn: 'blur',
        defaultI18nValue: '安全库存',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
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
    momSafetyStock: FormControl;

}