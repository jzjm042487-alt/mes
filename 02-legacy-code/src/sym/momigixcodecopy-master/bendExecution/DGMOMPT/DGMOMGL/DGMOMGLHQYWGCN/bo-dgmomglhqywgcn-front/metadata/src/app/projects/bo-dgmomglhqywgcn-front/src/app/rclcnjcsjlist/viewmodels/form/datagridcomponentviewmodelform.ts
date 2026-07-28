
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '热处理工序产能',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        name: "{{momMaterialnew_MomMaterialnew_MomMaterialQuality_440d2620_9ttr}}",
        binding: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
        updateOn: 'blur',
        defaultI18nValue: '材质',
    })
    momMaterialnew_MomMaterialnew_MomMaterialQuality: FormControl;

    @NgFormControl({
        id: 'momHotPressureScreenNo',
        name: "{{momHotPressureScreenNo_7587224d_itnz}}",
        binding: 'momHotPressureScreenNo',
        updateOn: 'blur',
        defaultI18nValue: '每日可热处理屏数',
    })
    momHotPressureScreenNo: FormControl;

    @NgFormControl({
        id: 'momWallThicknessRange',
        name: "{{momWallThicknessRange_8b0e50f2_njss}}",
        binding: 'momWallThicknessRange',
        updateOn: 'blur',
        defaultI18nValue: '壁厚范围',
    })
    momWallThicknessRange: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_6733d76c_7vw4}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_6733d76c_aux6}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_6733d76c_ogsi}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_6733d76c_164j}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}