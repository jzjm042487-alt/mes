
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '区域管理',
    enableValidate: true
})

@Injectable()
export class Modalcontainer1817gcjmsymqyglwhformBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momRegionCode_f1c345f8_hzwl',
        name: "{{modalcontainer_1817_gcjmsymqyglwhform_momRegionCode_f1c345f8_hzwl}}",
        binding: 'momRegionCode',
        updateOn: 'blur',
        defaultI18nValue: '区域编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momRegionCode: FormControl;

    @NgFormControl({
        id: 'momAreaName_eb226c02_1bf8',
        name: "{{modalcontainer_1817_gcjmsymqyglwhform_momAreaName_eb226c02_1bf8}}",
        binding: 'momAreaName',
        updateOn: 'blur',
        defaultI18nValue: '区域名称',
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
    momAreaName: FormControl;

    @NgFormControl({
        id: 'momHead_3641ac1b_pncn',
        name: "{{modalcontainer_1817_gcjmsymqyglwhform_momHead_3641ac1b_pncn}}",
        binding: 'momHead',
        updateOn: 'blur',
        defaultI18nValue: '负责人',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momHead: FormControl;

    @NgFormControl({
        id: 'momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw',
        name: "{{modalcontainer_1817_gcjmsymqyglwhform_momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw}}",
        binding: 'momAssociatedPlant.momAssociatedPlant_MomPlantName',
        updateOn: 'blur',
        defaultI18nValue: '所属厂区',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momAssociatedPlant_MomAssociatedPlant_MomPlantName: FormControl;

}