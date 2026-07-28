
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '排产基础数据维护明细',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_757c5ff9_vrv1}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_757c5ff9_wup1}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_757c5ff9_jlmx}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_757c5ff9_rq34}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momDiameterUpper',
        name: "{{momDiameterUpper_5bf7bbcb_q5kd}}",
        binding: 'momDiameterUpper',
        updateOn: 'blur',
        defaultI18nValue: '外径上限',
    })
    momDiameterUpper: FormControl;

    @NgFormControl({
        id: 'momDiameterLower',
        name: "{{momDiameterLower_81a72d18_ka7c}}",
        binding: 'momDiameterLower',
        updateOn: 'blur',
        defaultI18nValue: '外径下限',
    })
    momDiameterLower: FormControl;

    @NgFormControl({
        id: 'momWallThicknessUpper',
        name: "{{momWallThicknessUpper_ac38de09_alh6}}",
        binding: 'momWallThicknessUpper',
        updateOn: 'blur',
        defaultI18nValue: '壁厚上限',
    })
    momWallThicknessUpper: FormControl;

    @NgFormControl({
        id: 'momWallThicknessLower',
        name: "{{momWallThicknessLower_0adedf3a_n82y}}",
        binding: 'momWallThicknessLower',
        updateOn: 'blur',
        defaultI18nValue: '壁厚下限',
    })
    momWallThicknessLower: FormControl;

    @NgFormControl({
        id: 'momCorrectionFactor',
        name: "{{momCorrectionFactor_31d502bb_8i6a}}",
        binding: 'momCorrectionFactor',
        updateOn: 'blur',
        defaultI18nValue: '修正系数',
    })
    momCorrectionFactor: FormControl;

    @NgFormControl({
        id: 'momMaterialMW',
        name: "{{momMaterialMW_72fe7621_dbab}}",
        binding: 'momMaterialMW',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialMW: FormControl;

}