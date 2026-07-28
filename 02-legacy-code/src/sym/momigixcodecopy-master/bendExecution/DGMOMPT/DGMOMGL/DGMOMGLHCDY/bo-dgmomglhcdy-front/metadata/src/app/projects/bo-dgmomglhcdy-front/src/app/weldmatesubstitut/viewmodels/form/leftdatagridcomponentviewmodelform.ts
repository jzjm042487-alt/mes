
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '焊材代用',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momSubstituteType',
        name: "{{momSubstituteType_0243ecf6_im7s}}",
        binding: 'momSubstituteType',
        updateOn: 'change',
        defaultI18nValue: '代用类型',
    })
    momSubstituteType: FormControl;

    @NgFormControl({
        id: 'momTime',
        name: "{{momTime_07d8b207_2izu}}",
        binding: 'momTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '新增时间',
    })
    momTime: FormControl;

    @NgFormControl({
        id: 'momNotes',
        name: "{{momNotes_2d5dc748_62qu}}",
        binding: 'momNotes',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNotes: FormControl;

    @NgFormControl({
        id: 'momPartPlanld.momPartPlanld_momJobNumber',
        name: "{{momPartPlanld_MomPartPlanld_momJobNumber_18f11fd9_8azv}}",
        binding: 'momPartPlanld.momPartPlanld_momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momPartPlanld_MomPartPlanld_momJobNumber: FormControl;

    @NgFormControl({
        id: 'momPartPlanld.momPartPlanld_momPartsDrawingName',
        name: "{{momPartPlanld_MomPartPlanld_momPartsDrawingName_8a2fce8f_znca}}",
        binding: 'momPartPlanld.momPartPlanld_momPartsDrawingName',
        updateOn: 'blur',
        defaultI18nValue: '部件名称',
    })
    momPartPlanld_MomPartPlanld_momPartsDrawingName: FormControl;

    @NgFormControl({
        id: 'momPartPlanld.momPartPlanld_momPartsDrawingNumber',
        name: "{{momPartPlanld_MomPartPlanld_momPartsDrawingNumber_6e7d14b2_frec}}",
        binding: 'momPartPlanld.momPartPlanld_momPartsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momPartPlanld_MomPartPlanld_momPartsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momUseCode',
        name: "{{momUseCode_013e4fdd_4opv}}",
        binding: 'momUseCode',
        updateOn: 'blur',
        defaultI18nValue: '代用编码',
    })
    momUseCode: FormControl;

}