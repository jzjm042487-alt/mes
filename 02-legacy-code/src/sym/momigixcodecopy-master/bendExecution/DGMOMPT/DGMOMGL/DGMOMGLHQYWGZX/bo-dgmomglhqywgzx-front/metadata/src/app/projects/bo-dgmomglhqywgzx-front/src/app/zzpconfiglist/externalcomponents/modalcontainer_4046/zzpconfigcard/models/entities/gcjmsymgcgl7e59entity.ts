
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomFactoryId",
    nodeCode: "momFactoryId"
})
export class Modalcontainer4046zzpconfigcardGCJMSYMGCGL7e59Entity extends Entity {

    @NgField({
        originalDataField: 'MomFactoryId',
        dataField: 'momFactoryId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryId.MomFactoryId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momFactoryId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryId.MomFactoryId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryId_ID: string;

    @NgField({
        originalDataField: 'MomFactoryCode',
        dataField: 'momFactoryId_MomFactoryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryId.MomFactoryId_MomFactoryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryId_MomFactoryCode: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momFactoryId_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryId.MomFactoryId_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryId_MomFactoryName: string;

    @NgField({
        originalDataField: 'MomFactoryShortName',
        dataField: 'momFactoryId_MomFactoryShortName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryId.MomFactoryId_MomFactoryShortName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryId_MomFactoryShortName: string;

    @NgField({
        originalDataField: 'MomFactoryType',
        dataField: 'momFactoryId_MomFactoryType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryId.MomFactoryId_MomFactoryType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryId_MomFactoryType: string;

}