
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '备料产能',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momSingleProcessingTime',
        name: "{{momSingleProcessingTime_6a478298_lmjp}}",
        binding: 'momSingleProcessingTime',
        updateOn: 'blur',
        defaultI18nValue: '单根加工时间（s）',
    })
    momSingleProcessingTime: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_0b2d673d_w4bv}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_0b2d673d_fdz6}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_0b2d673d_qi9e}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '更新人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_0b2d673d_f500}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '更新时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momWallThicknessRange',
        name: "{{momWallThicknessRange_7c31044c_63bs}}",
        binding: 'momWallThicknessRange',
        updateOn: 'blur',
        defaultI18nValue: '壁厚范围',
    })
    momWallThicknessRange: FormControl;

    @NgFormControl({
        id: 'momCapacity',
        name: "{{momCapacity_38c9981c_7ink}}",
        binding: 'momCapacity',
        updateOn: 'blur',
        defaultI18nValue: '备料线能力（根）',
    })
    momCapacity: FormControl;

    @NgFormControl({
        id: 'momLineType',
        name: "{{momLineType_ad4372d9_r1ni}}",
        binding: 'momLineType',
        updateOn: 'change',
        defaultI18nValue: '线别',
    })
    momLineType: FormControl;

    @NgFormControl({
        id: 'momProcessingType',
        name: "{{momProcessingType_a6fe8c52_1gdo}}",
        binding: 'momProcessingType',
        updateOn: 'change',
        defaultI18nValue: '加工类别',
    })
    momProcessingType: FormControl;

    @NgFormControl({
        id: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        name: "{{momMaterialnew_MomMaterialnew_MomMaterialQuality_991374c5_1z33}}",
        binding: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialnew_MomMaterialnew_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momMaterialnew.momMaterialnew',
        name: "{{momMaterialnew_aa363bc2_jbs9}}",
        binding: 'momMaterialnew.momMaterialnew',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialnew: FormControl;

}