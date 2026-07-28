
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartType",
    nodeCode: "momPartType"
})
export class Modalcontainer3678pcsjwhDgFgmPartType55cfEntity extends Entity {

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
                constraints: [36],
                message: '最大长度为36',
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

    @NgField({
        originalDataField: 'MomWorkshop',
        dataField: 'momPartType_MomWorkshop',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartType.MomPartType_MomWorkshop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartType_MomWorkshop: string;

}