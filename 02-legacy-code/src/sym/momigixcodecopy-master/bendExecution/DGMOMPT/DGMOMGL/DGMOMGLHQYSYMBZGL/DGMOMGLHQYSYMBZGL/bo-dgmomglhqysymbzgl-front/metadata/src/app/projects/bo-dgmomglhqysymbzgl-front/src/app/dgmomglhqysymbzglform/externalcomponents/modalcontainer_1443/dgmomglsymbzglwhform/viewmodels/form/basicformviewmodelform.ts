
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1443dgmomglsymbzglwhformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momTeamCode_85d0ccf4_aqf2',
        name: "{{modalcontainer_1443_dgmomglsymbzglwhform_momTeamCode_85d0ccf4_aqf2}}",
        binding: 'momTeamCode',
        updateOn: 'blur',
        defaultI18nValue: '班组编码',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTeamCode: FormControl;

    @NgFormControl({
        id: 'momTeamName_480aa200_a2jj',
        name: "{{modalcontainer_1443_dgmomglsymbzglwhform_momTeamName_480aa200_a2jj}}",
        binding: 'momTeamName',
        updateOn: 'blur',
        defaultI18nValue: '班组名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTeamName: FormControl;

    @NgFormControl({
        id: 'momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr',
        name: "{{modalcontainer_1443_dgmomglsymbzglwhform_momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr}}",
        binding: 'momAssociatedFactory.momMomAssociatedFactory_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu',
        name: "{{modalcontainer_1443_dgmomglsymbzglwhform_momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu}}",
        binding: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv',
        name: "{{modalcontainer_1443_dgmomglsymbzglwhform_momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv}}",
        binding: 'momProductionLine.momProductionLine_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
    })
    momProductionLine_MomProductionLine_MomLineName: FormControl;

    @NgFormControl({
        id: 'workshopCode_fd62e8f9_1ulq',
        name: "{{modalcontainer_1443_dgmomglsymbzglwhform_workshopCode_fd62e8f9_1ulq}}",
        binding: 'workshopCode',
        updateOn: 'change',
        defaultI18nValue: '车间编码',
    })
    workshopCode: FormControl;

}