
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '绩效配置',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'externalDiameter',
        name: "{{externalDiameter_fa5a8fb4_7klp}}",
        binding: 'externalDiameter',
        updateOn: 'blur',
        defaultI18nValue: '外径',
    })
    externalDiameter: FormControl;

    @NgFormControl({
        id: 'wallThickness',
        name: "{{wallThickness_030df97c_8cwt}}",
        binding: 'wallThickness',
        updateOn: 'blur',
        defaultI18nValue: '壁厚',
    })
    wallThickness: FormControl;

    @NgFormControl({
        id: 'specifications',
        name: "{{specifications_7482e385_cmjd}}",
        binding: 'specifications',
        updateOn: 'blur',
        defaultI18nValue: '规格',
    })
    specifications: FormControl;

    @NgFormControl({
        id: 'processCorrelation.processCorrelation_MomProcessName',
        name: "{{processCorrelation_ProcessCorrelation_MomProcessName_3873f982_ddfp}}",
        binding: 'processCorrelation.processCorrelation_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '大工序(工序关联)',
    })
    processCorrelation_ProcessCorrelation_MomProcessName: FormControl;

    @NgFormControl({
        id: 'standardProcess.standardProcess_MomProcessName',
        name: "{{standardProcess_StandardProcess_MomProcessName_8c79f897_18os}}",
        binding: 'standardProcess.standardProcess_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '标准工序',
    })
    standardProcess_StandardProcess_MomProcessName: FormControl;

    @NgFormControl({
        id: 'coefficient1',
        name: "{{coefficient1_6fa49272_cal7}}",
        binding: 'coefficient1',
        updateOn: 'blur',
        defaultI18nValue: '系数1',
    })
    coefficient1: FormControl;

    @NgFormControl({
        id: 'coefficient2',
        name: "{{coefficient2_71e7954f_xm7h}}",
        binding: 'coefficient2',
        updateOn: 'blur',
        defaultI18nValue: '系数2',
    })
    coefficient2: FormControl;

    @NgFormControl({
        id: 'momLength',
        name: "{{momLength_1bf828ec_v6jj}}",
        binding: 'momLength',
        updateOn: 'blur',
        defaultI18nValue: '长度',
    })
    momLength: FormControl;

    @NgFormControl({
        id: 'momWidth',
        name: "{{momWidth_cfe35711_31et}}",
        binding: 'momWidth',
        updateOn: 'blur',
        defaultI18nValue: '宽度',
    })
    momWidth: FormControl;

    @NgFormControl({
        id: 'momHeight',
        name: "{{momHeight_fd507a19_z0fe}}",
        binding: 'momHeight',
        updateOn: 'blur',
        defaultI18nValue: '高度',
    })
    momHeight: FormControl;

}