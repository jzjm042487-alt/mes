
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划模板明细',
    enableValidate: false
})

@Injectable()
export class Modalcontainer4546dgmomglhqyhbjhmblistRightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialCode',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomMaterialCode_2defeb8e_5qep}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momMaterialId_MomMaterialId_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMaterialName',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomMaterialName_b5257bdf_alu6}}",
        binding: 'momMaterialId.momMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialId_MomMaterialId_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomMark',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomMark_6e350dee_769n}}",
        binding: 'momMaterialId.momMaterialId_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momMaterialId_MomMaterialId_MomMark: FormControl;

    @NgFormControl({
        id: 'momMaterialId.momMaterialId_MomSpecifications',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momMaterialId_MomMaterialId_MomSpecifications_fa3a6d3b_nyvu}}",
        binding: 'momMaterialId.momMaterialId_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momMaterialId_MomMaterialId_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momSafetyStock',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momSafetyStock_579cf91b_x7w5}}",
        binding: 'momSafetyStock',
        updateOn: 'blur',
        defaultI18nValue: '安全库存',
    })
    momSafetyStock: FormControl;

}