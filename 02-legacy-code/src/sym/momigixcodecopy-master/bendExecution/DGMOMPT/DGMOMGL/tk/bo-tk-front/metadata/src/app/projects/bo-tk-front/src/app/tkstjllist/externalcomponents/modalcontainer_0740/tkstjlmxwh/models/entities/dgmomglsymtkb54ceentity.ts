
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "tkMainId",
    nodeCode: "tkMainId"
})
export class Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB54ceEntity extends Entity {

    @NgField({
        originalDataField: 'tkMainId',
        dataField: 'tkMainId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkMainId.tkMainId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkMainId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'tkMainId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkMainId.tkMainId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkMainId_ID: string;

    @NgField({
        originalDataField: 'topic',
        dataField: 'tkMainId_topic',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkMainId.tkMainId_topic',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    tkMainId_topic: string;

    @NgField({
        originalDataField: 'topicType',
        dataField: 'tkMainId_topicType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkMainId.tkMainId_topicType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkMainId_topicType: string;

    @NgField({
        originalDataField: 'grade',
        dataField: 'tkMainId_grade',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkMainId.tkMainId_grade',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkMainId_grade: string;

    @NgField({
        originalDataField: 'knowledgePoints',
        dataField: 'tkMainId_knowledgePoints',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkMainId.tkMainId_knowledgePoints',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    tkMainId_knowledgePoints: string;

}