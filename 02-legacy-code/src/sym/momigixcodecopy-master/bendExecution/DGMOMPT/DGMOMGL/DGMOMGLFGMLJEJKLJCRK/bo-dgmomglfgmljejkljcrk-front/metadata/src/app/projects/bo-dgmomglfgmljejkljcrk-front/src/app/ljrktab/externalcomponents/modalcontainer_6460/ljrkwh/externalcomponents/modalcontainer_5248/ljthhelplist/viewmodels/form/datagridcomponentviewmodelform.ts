
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '零件帮助vo',
    enableValidate: false
})

@Injectable()
export class Modalcontainer5248ljthhelplistDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'partDrawingNumber',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partDrawingNumber_4e9b5cb2_vp3t}}",
        binding: 'partDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    partDrawingNumber: FormControl;

    @NgFormControl({
        id: 'processRouteLine',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_processRouteLine_96ff9ce9_je36}}",
        binding: 'processRouteLine',
        updateOn: 'blur',
        defaultI18nValue: '工艺路线',
    })
    processRouteLine: FormControl;

    @NgFormControl({
        id: 'partDrawingCode',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partDrawingCode_bb236412_iybk}}",
        binding: 'partDrawingCode',
        updateOn: 'blur',
        defaultI18nValue: '零件编码',
    })
    partDrawingCode: FormControl;

    @NgFormControl({
        id: 'partDrawingName',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partDrawingName_bc36ada7_dxmh}}",
        binding: 'partDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '零件名称',
    })
    partDrawingName: FormControl;

    @NgFormControl({
        id: 'partSpecifications',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partSpecifications_3fb80bc9_3hwx}}",
        binding: 'partSpecifications',
        updateOn: 'blur',
        defaultI18nValue: '零件规格',
    })
    partSpecifications: FormControl;

    @NgFormControl({
        id: 'partNumber',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_partNumber_1da6dfac_mxn6}}",
        binding: 'partNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件数量',
    })
    partNumber: FormControl;

    @NgFormControl({
        id: 'momMaterial',
        name: "{{modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_momMaterial_86594f87_1uh9}}",
        binding: 'momMaterial',
        updateOn: 'blur',
        defaultI18nValue: '材料',
    })
    momMaterial: FormControl;

}