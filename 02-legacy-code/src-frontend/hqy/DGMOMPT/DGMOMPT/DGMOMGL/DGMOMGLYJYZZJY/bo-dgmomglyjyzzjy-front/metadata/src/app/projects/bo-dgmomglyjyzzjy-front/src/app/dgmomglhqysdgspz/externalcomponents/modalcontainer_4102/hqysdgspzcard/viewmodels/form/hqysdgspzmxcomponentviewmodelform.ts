
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '实动工时配置明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer4102hqysdgspzcardHqysdgspzmxComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'process.process_MomProcessName',
        name: "{{modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessName_117412b1_vzbq}}",
        binding: 'process.process_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    process_Process_MomProcessName: FormControl;

    @NgFormControl({
        id: 'process.process_MomProcessCode',
        name: "{{modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessCode_61dac117_go8m}}",
        binding: 'process.process_MomProcessCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    process_Process_MomProcessCode: FormControl;

    @NgFormControl({
        id: 'process.process_MomProcessContent',
        name: "{{modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessContent_9447948f_zekv}}",
        binding: 'process.process_MomProcessContent',
        updateOn: 'blur',
        defaultI18nValue: '工序内容',
    })
    process_Process_MomProcessContent: FormControl;

    @NgFormControl({
        id: 'coefficient1',
        name: "{{modalcontainer_4102_hqysdgspzcard_coefficient1_d7b975fc_aarz}}",
        binding: 'coefficient1',
        updateOn: 'blur',
        defaultI18nValue: '系数1',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    coefficient1: FormControl;

    @NgFormControl({
        id: 'coefficient2',
        name: "{{modalcontainer_4102_hqysdgspzcard_coefficient2_a7b26477_0c3t}}",
        binding: 'coefficient2',
        updateOn: 'blur',
        defaultI18nValue: '系数2',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    coefficient2: FormControl;

}