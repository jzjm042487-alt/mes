
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '硬度原始值',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_368dd405_p2f2}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_368dd405_cxd8}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_368dd405_aamg}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_368dd405_wl1p}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momCZGLID.momCZGLID_MomMaterialQuality',
        name: "{{momCZGLID_MomCZGLID_MomMaterialQuality_d155b138_a29l}}",
        binding: 'momCZGLID.momCZGLID_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momCZGLID_MomCZGLID_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momOutsideDiameter',
        name: "{{momOutsideDiameter_57f657d2_ajki}}",
        binding: 'momOutsideDiameter',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momOutsideDiameter: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{momJobNumber_dbc5b32c_6lgg}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momHardnessBc',
        name: "{{momHardnessBc_fb315cf9_0pvr}}",
        binding: 'momHardnessBc',
        updateOn: 'blur',
        defaultI18nValue: '补偿值',
    })
    momHardnessBc: FormControl;

    @NgFormControl({
        id: 'momHardnessTop',
        name: "{{momHardnessTop_5eec2506_yz4t}}",
        binding: 'momHardnessTop',
        updateOn: 'blur',
        defaultI18nValue: '硬度值上限',
    })
    momHardnessTop: FormControl;

    @NgFormControl({
        id: 'momHardnessBot',
        name: "{{momHardnessBot_eed2fb92_llm9}}",
        binding: 'momHardnessBot',
        updateOn: 'blur',
        defaultI18nValue: '硬度值下限',
    })
    momHardnessBot: FormControl;

}