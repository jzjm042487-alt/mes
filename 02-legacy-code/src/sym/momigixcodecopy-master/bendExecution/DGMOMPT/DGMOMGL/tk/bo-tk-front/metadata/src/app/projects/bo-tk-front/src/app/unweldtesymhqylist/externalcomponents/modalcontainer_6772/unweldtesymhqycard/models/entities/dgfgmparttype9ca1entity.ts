
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartType",
    nodeCode: "momPartType"
})
export class Modalcontainer6772unweldtesymhqycardDgFgmPartType9ca1Entity extends Entity {

    @NgField({
        originalDataField: 'MomPartType',
        dataField: 'momPartType',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartType.MomPartType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momPartType: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momPartType_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartType.MomPartType_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartType_ID: string;

    @NgField({
        originalDataField: 'MomPartType',
        dataField: 'momPartType_MomPartType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartType.MomPartType_MomPartType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartType_MomPartType: string;

}