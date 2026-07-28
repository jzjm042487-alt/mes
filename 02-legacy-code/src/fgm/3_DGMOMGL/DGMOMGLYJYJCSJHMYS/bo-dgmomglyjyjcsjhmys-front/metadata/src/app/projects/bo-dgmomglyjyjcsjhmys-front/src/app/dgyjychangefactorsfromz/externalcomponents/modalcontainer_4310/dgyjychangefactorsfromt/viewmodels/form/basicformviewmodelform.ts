
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '换模因素',
    enableValidate: true
})

@Injectable()
export class Modalcontainer4310dgyjychangefactorsfromtBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl',
        name: "{{modalcontainer_4310_dgyjychangefactorsfromt_momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl}}",
        binding: 'momFactoryName.momFactoryName_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momFactoryName_MomFactoryName_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy',
        name: "{{modalcontainer_4310_dgyjychangefactorsfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy}}",
        binding: 'momWorkCenterName.momWorkCenterName_MomWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momChangeFactors_8571a0b8_aqoa',
        name: "{{modalcontainer_4310_dgyjychangefactorsfromt_momChangeFactors_8571a0b8_aqoa}}",
        binding: 'momChangeFactors',
        updateOn: 'blur',
        defaultI18nValue: '换模因素',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momChangeFactors: FormControl;

    @NgFormControl({
        id: 'momChangeTimes_8cd808a2_uv4f',
        name: "{{modalcontainer_4310_dgyjychangefactorsfromt_momChangeTimes_8cd808a2_uv4f}}",
        binding: 'momChangeTimes',
        updateOn: 'blur',
        defaultI18nValue: '换模时间(h)',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'minValue',
                constraints: [0.01],
            }
        ]
    })
    momChangeTimes: FormControl;

    @NgFormControl({
        id: 'momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19',
        name: "{{modalcontainer_4310_dgyjychangefactorsfromt_momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19}}",
        binding: 'momLineManagemen.momLineManagemen_MomLineName',
        updateOn: 'blur',
        defaultI18nValue: '产线名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momLineManagemen_MomLineManagemen_MomLineName: FormControl;

}