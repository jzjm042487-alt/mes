
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomAssociatedFactory",
    nodeCode: "momAssociatedFactory"
})
export class Modalcontainer7657gcjmsymcqglwhformGCJMSYMGCGL8a60Entity extends Entity {

    @NgField({
        originalDataField: 'MomAssociatedFactory',
        dataField: 'momAssociatedFactory',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedFactory.MomAssociatedFactory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedFactory: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momAssociatedFactory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedFactory.MomAssociatedFactory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedFactory_ID: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momAssociatedFactory_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedFactory.MomAssociatedFactory_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssociatedFactory_MomFactoryName: string;

}