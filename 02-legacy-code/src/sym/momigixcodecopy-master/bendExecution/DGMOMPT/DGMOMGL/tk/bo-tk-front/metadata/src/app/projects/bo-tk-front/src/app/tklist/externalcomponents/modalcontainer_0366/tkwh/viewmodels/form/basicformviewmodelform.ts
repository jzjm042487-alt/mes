
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '题库主表',
    enableValidate: true
})

@Injectable()
export class Modalcontainer0366tkwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'topic_85a678eb_3dis',
        name: "{{modalcontainer_0366_tkwh_topic_85a678eb_3dis}}",
        binding: 'topic',
        updateOn: 'blur',
        defaultI18nValue: '题目',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    topic: FormControl;

    @NgFormControl({
        id: 'topicType_8f080c09_v2df',
        name: "{{modalcontainer_0366_tkwh_topicType_8f080c09_v2df}}",
        binding: 'topicType',
        updateOn: 'blur',
        defaultI18nValue: '题目类型',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    topicType: FormControl;

    @NgFormControl({
        id: 'grade_2256338f_xhhm',
        name: "{{modalcontainer_0366_tkwh_grade_2256338f_xhhm}}",
        binding: 'grade',
        updateOn: 'blur',
        defaultI18nValue: '等级',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    grade: FormControl;

    @NgFormControl({
        id: 'knowledgePoints_514ba33d_f9l3',
        name: "{{modalcontainer_0366_tkwh_knowledgePoints_514ba33d_f9l3}}",
        binding: 'knowledgePoints',
        updateOn: 'blur',
        defaultI18nValue: '知识点',
    })
    knowledgePoints: FormControl;

}