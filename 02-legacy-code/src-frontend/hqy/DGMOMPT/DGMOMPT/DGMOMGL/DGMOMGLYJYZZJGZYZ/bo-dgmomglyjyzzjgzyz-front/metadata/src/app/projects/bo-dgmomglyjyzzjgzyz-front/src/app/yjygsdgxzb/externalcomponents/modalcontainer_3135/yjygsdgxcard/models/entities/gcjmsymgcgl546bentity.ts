
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "Workshop",
    nodeCode: "workshop"
})
export class Modalcontainer3135yjygsdgxcardGCJMSYMGCGL546bEntity extends Entity {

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

}