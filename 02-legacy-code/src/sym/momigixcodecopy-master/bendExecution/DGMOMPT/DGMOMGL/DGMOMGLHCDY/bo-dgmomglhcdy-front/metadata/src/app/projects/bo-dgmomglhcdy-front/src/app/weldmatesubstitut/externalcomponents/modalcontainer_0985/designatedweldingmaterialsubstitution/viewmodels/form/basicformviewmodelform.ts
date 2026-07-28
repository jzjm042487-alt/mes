
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊材代用',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momSubstituteType_af30ab90_rxv1',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteType_af30ab90_rxv1}}",
        binding: 'momSubstituteType',
        updateOn: 'change',
        defaultI18nValue: '代用类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momSubstituteType: FormControl;

    @NgFormControl({
        id: 'momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6}}",
        binding: 'momPartPlanld.momPartPlanld_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momPartPlanld_MomPartPlanld_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d}}",
        binding: 'momPartPlanld.momPartPlanld_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartPlanld_MomPartPlanld_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik}}",
        binding: 'momPartPlanld.momPartPlanld_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momPartPlanld_MomPartPlanld_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momTime_75d4f601_3h9s',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momTime_75d4f601_3h9s}}",
        binding: 'momTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '新增时间',
    })
    momTime: FormControl;

    @NgFormControl({
        id: 'momNotes_8beebaf5_p06z',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momNotes_8beebaf5_p06z}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momUseCode_8bec3ee2_i5yn',
        name: "{{modalcontainer_0985_designatedweldingmaterialsubstitution_momUseCode_8bec3ee2_i5yn}}",
        binding: 'momUseCode',
        updateOn: 'blur',
        defaultI18nValue: '代用编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momUseCode: FormControl;

}