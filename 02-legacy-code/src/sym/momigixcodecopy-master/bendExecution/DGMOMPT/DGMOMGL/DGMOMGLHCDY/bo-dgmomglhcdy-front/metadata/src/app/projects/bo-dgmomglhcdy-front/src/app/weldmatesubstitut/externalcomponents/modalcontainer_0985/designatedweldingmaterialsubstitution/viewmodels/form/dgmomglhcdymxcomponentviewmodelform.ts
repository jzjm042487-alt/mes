
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊材代用明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode',
        updateOn: 'blur',
        defaultI18nValue: '物料编码',
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode: FormControl;

    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName: FormControl;

    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMark',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMark',
        updateOn: 'blur',
        defaultI18nValue: '物料牌号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomMark: FormControl;

    @NgFormControl({
        id: 'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42}}",
        binding: 'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '物料规格',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momNotes_08ac6116_s66x}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momTime',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momTime_9cc0c11d_595e}}",
        binding: 'momTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '新增时间',
    })
    momTime: FormControl;

}