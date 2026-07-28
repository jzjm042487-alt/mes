
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '大工序管理页面Vo',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momFactoryArea',
        name: "{{momFactoryArea_9789d702_dx64}}",
        binding: 'momFactoryArea',
        updateOn: 'blur',
        defaultI18nValue: '厂区',
    })
    momFactoryArea: FormControl;

    @NgFormControl({
        id: 'momJobNumber',
        name: "{{momJobNumber_9a65946f_ebwu}}",
        binding: 'momJobNumber',
        updateOn: 'blur',
        defaultI18nValue: '工号',
    })
    momJobNumber: FormControl;

    @NgFormControl({
        id: 'momProcessNumber',
        name: "{{momProcessNumber_f918fee3_fsrw}}",
        binding: 'momProcessNumber',
        updateOn: 'blur',
        defaultI18nValue: '流程号',
    })
    momProcessNumber: FormControl;

    @NgFormControl({
        id: 'momPartDrawingNumber',
        name: "{{momPartDrawingNumber_f70600bd_vb00}}",
        binding: 'momPartDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '部件图号',
    })
    momPartDrawingNumber: FormControl;

    @NgFormControl({
        id: 'componentDrawingNumber',
        name: "{{componentDrawingNumber_3446c320_mlvi}}",
        binding: 'componentDrawingNumber',
        updateOn: 'blur',
        defaultI18nValue: '零件图号',
    })
    componentDrawingNumber: FormControl;

    @NgFormControl({
        id: 'momProcessesCount',
        name: "{{momProcessesCount_1c762653_lxcw}}",
        binding: 'momProcessesCount',
        updateOn: 'blur',
        defaultI18nValue: '工序数量',
    })
    momProcessesCount: FormControl;

    @NgFormControl({
        id: 'momIssuedCount',
        name: "{{momIssuedCount_71c760f1_moft}}",
        binding: 'momIssuedCount',
        updateOn: 'blur',
        defaultI18nValue: '已下发数量',
    })
    momIssuedCount: FormControl;

    @NgFormControl({
        id: 'currentProcessDetails',
        name: "{{currentProcessDetails_5ac206ca_99bg}}",
        binding: 'currentProcessDetails',
        updateOn: 'blur',
        defaultI18nValue: '当前工序明细',
    })
    currentProcessDetails: FormControl;

    @NgFormControl({
        id: 'planTime',
        name: "{{partPlanTime_fa748c29_pekb}}",
        binding: 'planTime',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '部件计划时间',
    })
    planTime: FormControl;

    @NgFormControl({
        id: 'totalWorkingHours',
        name: "{{totalWorkingHours_cc85c780_ezrj}}",
        binding: 'totalWorkingHours',
        updateOn: 'blur',
        defaultI18nValue: '总工时',
    })
    totalWorkingHours: FormControl;

    @NgFormControl({
        id: 'submitWorkingHours',
        name: "{{submitWorkingHours_1c5ea021_j4zj}}",
        binding: 'submitWorkingHours',
        updateOn: 'blur',
        defaultI18nValue: '提交工时',
    })
    submitWorkingHours: FormControl;

}