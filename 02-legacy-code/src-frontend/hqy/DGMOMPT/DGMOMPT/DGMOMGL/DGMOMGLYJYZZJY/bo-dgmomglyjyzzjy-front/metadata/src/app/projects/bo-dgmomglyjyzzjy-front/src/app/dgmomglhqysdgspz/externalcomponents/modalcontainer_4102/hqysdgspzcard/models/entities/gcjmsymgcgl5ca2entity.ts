
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "Workshop",
    nodeCode: "workshop"
})
export class Modalcontainer4102hqysdgspzcardGCJMSYMGCGL5ca2Entity extends Entity {

    @NgField({
        originalDataField: 'Workshop',
        dataField: 'workshop',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshop.Workshop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    workshop: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'workshop_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshop.Workshop_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    workshop_ID: string;

    @NgField({
        originalDataField: 'MomFactoryCode',
        dataField: 'workshop_MomFactoryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshop.Workshop_MomFactoryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    workshop_MomFactoryCode: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'workshop_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshop.Workshop_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    workshop_MomFactoryName: string;

    @NgField({
        originalDataField: 'MomFactoryShortName',
        dataField: 'workshop_MomFactoryShortName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshop.Workshop_MomFactoryShortName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    workshop_MomFactoryShortName: string;

}