
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "tkChildId",
    nodeCode: "tkChildId"
})
export class Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB9bfdEntity extends Entity {

    @NgField({
        originalDataField: 'tkChildId',
        dataField: 'tkChildId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkChildId.tkChildId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkChildId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'tkChildId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkChildId.tkChildId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkChildId_ID: string;

    @NgField({
        originalDataField: 'MomOption',
        dataField: 'tkChildId_MomOption',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkChildId.tkChildId_MomOption',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    tkChildId_MomOption: string;

    @NgField({
        originalDataField: 'correctAnswer',
        dataField: 'tkChildId_correctAnswer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkChildId.tkChildId_correctAnswer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    tkChildId_correctAnswer: string;

    @NgField({
        originalDataField: 'analysis',
        dataField: 'tkChildId_analysis',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'tkChildId.tkChildId_analysis',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    tkChildId_analysis: string;

}