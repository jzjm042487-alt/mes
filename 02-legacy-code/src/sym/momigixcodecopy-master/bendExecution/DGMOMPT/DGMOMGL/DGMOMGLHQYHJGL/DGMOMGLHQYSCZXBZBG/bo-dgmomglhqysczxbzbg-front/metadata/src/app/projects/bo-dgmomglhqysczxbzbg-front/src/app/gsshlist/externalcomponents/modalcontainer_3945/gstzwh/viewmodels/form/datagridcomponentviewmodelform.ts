
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '班组派工单派工',
    enableValidate: true
})

@Injectable()
export class Modalcontainer3945gstzwhDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'jobNumber',
        name: "{{modalcontainer_3945_gstzwh_jobNumber_875a0fda_q4lc}}",
        binding: 'jobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    jobNumber: FormControl;

    @NgFormControl({
        id: 'partsDrawingNumber',
        name: "{{modalcontainer_3945_gstzwh_partsDrawingNumber_d8b46e3b_qmeu}}",
        binding: 'partsDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    partsDrawingNumber: FormControl;

    @NgFormControl({
        id: 'componentDrawingNumber',
        name: "{{modalcontainer_3945_gstzwh_componentDrawingNumber_df733ad2_tc2n}}",
        binding: 'componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'processName',
        name: "{{modalcontainer_3945_gstzwh_processName_0c73fd36_zzyw}}",
        binding: 'processName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    processName: FormControl;

    @NgFormControl({
        id: 'processNo',
        name: "{{modalcontainer_3945_gstzwh_processNo_0d619d23_pcu7}}",
        binding: 'processNo',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    processNo: FormControl;

    @NgFormControl({
        id: 'baseTotalManHour',
        name: "{{modalcontainer_3945_gstzwh_baseTotalManHour_7491b9bf_j26j}}",
        binding: 'baseTotalManHour',
        updateOn: 'blur',
        defaultI18nValue: '原工时（min）',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            },
            {
                type: 'minValue',
                constraints: [-1.7976931348623157e+308],
            }
        ]
    })
    baseTotalManHour: FormControl;

    @NgFormControl({
        id: 'momCodeNumber',
        name: "{{modalcontainer_3945_gstzwh_momCodeNumber_3b683989_0gcd}}",
        binding: 'momCodeNumber',
        updateOn: 'blur',
        defaultI18nValue: '流程号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momCodeNumber: FormControl;

    @NgFormControl({
        id: 'momActualHour',
        name: "{{modalcontainer_3945_gstzwh_momActualHour_c88e7e27_g51i}}",
        binding: 'momActualHour',
        updateOn: 'blur',
        defaultI18nValue: '调整工时(min)',
        validRules: [
            {
                type: 'maxValue',
                constraints: [1.7976931348623157e+308],
            }
        ]
    })
    momActualHour: FormControl;

}