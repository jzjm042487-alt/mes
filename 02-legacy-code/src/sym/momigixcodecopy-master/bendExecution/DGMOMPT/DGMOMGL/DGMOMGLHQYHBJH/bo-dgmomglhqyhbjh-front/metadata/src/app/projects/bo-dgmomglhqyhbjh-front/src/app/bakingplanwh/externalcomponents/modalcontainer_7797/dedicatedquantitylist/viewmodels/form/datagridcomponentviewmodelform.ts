
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '专用数量虚拟vo',
    enableValidate: false
})

@Injectable()
export class Modalcontainer7797dedicatedquantitylistDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momJobNumber',
        name: "{{modalcontainer_7797_dedicatedquantitylist_momJobNumber_d64b00c7_r660}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momPartDrawingNumber',
        name: "{{modalcontainer_7797_dedicatedquantitylist_momPartDrawingNumber_283f3332_cppk}}",
        binding: 'momPartDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momPartDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momMaterialName',
        name: "{{modalcontainer_7797_dedicatedquantitylist_momMaterialName_4470aded_0ik7}}",
        binding: 'momMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momMaterialName: FormControl;

    @NgFormControl({
        id: 'momBrand',
        name: "{{modalcontainer_7797_dedicatedquantitylist_momBrand_dc134b23_8ut7}}",
        binding: 'momBrand',
        updateOn: 'blur',
        defaultI18nValue: '牌号',
    })
    momBrand: FormControl;

    @NgFormControl({
        id: 'momSpecifications',
        name: "{{modalcontainer_7797_dedicatedquantitylist_momSpecifications_eb499b28_z561}}",
        binding: 'momSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    momSpecifications: FormControl;

    @NgFormControl({
        id: 'momNumber',
        name: "{{modalcontainer_7797_dedicatedquantitylist_momNumber_0d3f4042_yzcp}}",
        binding: 'momNumber',
        updateOn: 'blur',
        defaultI18nValue: '数量',
    })
    momNumber: FormControl;

}