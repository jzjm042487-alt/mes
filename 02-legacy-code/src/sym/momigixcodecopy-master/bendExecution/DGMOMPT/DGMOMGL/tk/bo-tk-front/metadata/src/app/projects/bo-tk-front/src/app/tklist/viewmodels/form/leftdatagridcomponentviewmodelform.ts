
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '题库主表',
    enableValidate: false
})

@Injectable()
export class LeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'topic',
        name: "{{topic_8d6f15d7_4ohj}}",
        binding: 'topic',
        updateOn: 'blur',
        defaultI18nValue: '题目',
    })
    topic: FormControl;

    @NgFormControl({
        id: 'topicType',
        name: "{{topicType_d3f43423_u1pp}}",
        binding: 'topicType',
        updateOn: 'blur',
        defaultI18nValue: '题目类型',
    })
    topicType: FormControl;

    @NgFormControl({
        id: 'grade',
        name: "{{grade_2bfcb3e6_6vhy}}",
        binding: 'grade',
        updateOn: 'blur',
        defaultI18nValue: '等级',
    })
    grade: FormControl;

    @NgFormControl({
        id: 'knowledgePoints',
        name: "{{knowledgePoints_5ecad578_l2v2}}",
        binding: 'knowledgePoints',
        updateOn: 'blur',
        defaultI18nValue: '知识点',
    })
    knowledgePoints: FormControl;

}