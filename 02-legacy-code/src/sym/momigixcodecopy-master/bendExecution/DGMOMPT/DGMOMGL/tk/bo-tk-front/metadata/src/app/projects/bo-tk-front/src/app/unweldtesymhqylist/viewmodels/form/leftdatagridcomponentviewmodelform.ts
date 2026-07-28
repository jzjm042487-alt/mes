
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '非常规焊缝模板',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_37b6aca6_1q2b}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_37b6aca6_zt7o}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_37b6aca6_7kni}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_37b6aca6_neai}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momPartType.momPartType_MomPartType',
        name: "{{momPartType_MomPartType_MomPartType_43037e75_n87p}}",
        binding: 'momPartType.momPartType_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
    })
    momPartType_MomPartType_MomPartType: FormControl;

    @NgFormControl({
        id: 'momWorkShop.momWorkShop_MomFactoryName',
        name: "{{momWorkShop_MomWorkShop_MomFactoryName_ffa8e7f2_xdi2}}",
        binding: 'momWorkShop.momWorkShop_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '车间名称',
    })
    momWorkShop_MomWorkShop_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momMakeStandard.momMakeStandard_MomLevelName',
        name: "{{momMakeStandard_MomMakeStandard_MomLevelName_e2f772b3_dec9}}",
        binding: 'momMakeStandard.momMakeStandard_MomLevelName',
        updateOn: 'blur',
        defaultI18nValue: '标准名称',
    })
    momMakeStandard_MomMakeStandard_MomLevelName: FormControl;

    @NgFormControl({
        id: 'momFormInfo',
        name: "{{momFormInfo_91a96864_t8dg}}",
        binding: 'momFormInfo',
        updateOn: 'blur',
        defaultI18nValue: '表单名称',
    })
    momFormInfo: FormControl;

}