
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工作中心管理',
    enableValidate: true
})

@Injectable()
export class BasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWorkCenterCode_f19a80cd_qamy',
        name: "{{momWorkCenterCode_f19a80cd_qamy}}",
        binding: 'momWorkCenterCode',
        updateOn: 'blur',
        defaultI18nValue: '工作中心编码',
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
    momWorkCenterCode: FormControl;

    @NgFormControl({
        id: 'momWorkCenterName_7c3132bd_fh6z',
        name: "{{momWorkCenterName_7c3132bd_fh6z}}",
        binding: 'momWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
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
    momWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momWorkCenterType_acf15b79_fybo',
        name: "{{momWorkCenterType_acf15b79_fybo}}",
        binding: 'momWorkCenterType',
        updateOn: 'change',
        defaultI18nValue: '工作中心类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWorkCenterType: FormControl;

    @NgFormControl({
        id: 'momMaterialPreparationCenter_dcf8fad6_kne7',
        name: "{{momMaterialPreparationCenter_dcf8fad6_kne7}}",
        binding: 'momMaterialPreparationCenter',
        updateOn: 'change',
        defaultI18nValue: '备料中心',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMaterialPreparationCenter: FormControl;

    @NgFormControl({
        id: 'momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7',
        name: "{{momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7}}",
        binding: 'momMomAssociatedArea.momMomAssociatedArea_MomAreaName',
        updateOn: 'blur',
        defaultI18nValue: '所属区域',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momMomAssociatedArea_MomMomAssociatedArea_MomAreaName: FormControl;

}