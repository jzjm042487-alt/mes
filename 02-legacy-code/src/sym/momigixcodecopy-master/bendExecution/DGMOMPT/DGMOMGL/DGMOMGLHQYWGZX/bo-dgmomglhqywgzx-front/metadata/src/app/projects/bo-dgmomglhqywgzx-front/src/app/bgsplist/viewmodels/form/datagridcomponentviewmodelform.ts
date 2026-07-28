
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '表单审批',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'billStatus.billState',
        name: "{{billStatus_BillState_493ecd1a_ogyl}}",
        binding: 'billStatus.billState',
        updateOn: 'change',
        defaultI18nValue: '审批状态',
    })
    billStatus_BillState: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{momJobNumber_ae54ca2e_jctl}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momPartNumber',
        name: "{{momPartNumber_bd818e52_q3xu}}",
        binding: 'momPartNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件号',
    })
    momPartNumber: FormControl;

    @NgFormControl({
        id: 'momComponentNum',
        name: "{{momComponentNum_284f8835_vsdy}}",
        binding: 'momComponentNum',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    momComponentNum: FormControl;

    @NgFormControl({
        id: 'momProcessNumber',
        name: "{{momProcessNumber_35deaaef_gbvu}}",
        binding: 'momProcessNumber',
        updateOn: 'blur',
        defaultI18nValue: '工序序号',
    })
    momProcessNumber: FormControl;

    @NgFormControl({
        id: 'momChecker',
        name: "{{momChecker_95d2af71_y01r}}",
        binding: 'momChecker',
        updateOn: 'blur',
        defaultI18nValue: '检查人员',
    })
    momChecker: FormControl;

    @NgFormControl({
        id: 'momCheckTime',
        name: "{{momCheckTime_a76bf455_9uyi}}",
        binding: 'momCheckTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '检查时间',
    })
    momCheckTime: FormControl;

    @NgFormControl({
        id: 'momFormName',
        name: "{{momFormName_43437af2_35bi}}",
        binding: 'momFormName',
        updateOn: 'blur',
        defaultI18nValue: '表单名称',
    })
    momFormName: FormControl;

    @NgFormControl({
        id: 'momConfirmBy',
        name: "{{momConfirmBy_4cf88a00_6s62}}",
        binding: 'momConfirmBy',
        updateOn: 'blur',
        defaultI18nValue: '确认人',
    })
    momConfirmBy: FormControl;

    @NgFormControl({
        id: 'momConfirmTime',
        name: "{{momConfirmTime_6df6a297_pdqf}}",
        binding: 'momConfirmTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '确认时间',
    })
    momConfirmTime: FormControl;

}