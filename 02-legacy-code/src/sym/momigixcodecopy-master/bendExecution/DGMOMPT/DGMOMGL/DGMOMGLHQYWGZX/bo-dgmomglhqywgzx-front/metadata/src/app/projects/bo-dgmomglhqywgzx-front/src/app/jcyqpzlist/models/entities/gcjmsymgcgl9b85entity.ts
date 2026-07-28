
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "workshop",
    nodeCode: "workshop"
})
export class GCJMSYMGCGL9b85Entity extends Entity {

    @NgField({
        originalDataField: 'workshop',
        dataField: 'workshop',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'workshop.workshop',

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
        path: 'workshop.workshop_ID',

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
        path: 'workshop.workshop_MomFactoryCode',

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
        path: 'workshop.workshop_MomFactoryName',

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