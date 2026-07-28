
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊材代用明细',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode',
        name: "{{momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_63433809_cbm0}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName',
        name: "{{momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_b2e8fd29_1f2g}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMark',
        name: "{{momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_f357c9e3_vpdv}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomMark: FormControl;

    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications',
        name: "{{momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_764c4f5b_agv5}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momTime',
        name: "{{momTime_3527360a_bv5n}}",
        binding: 'momTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '新增时间',
    })
    momTime: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_ada00360_m3ru}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

}