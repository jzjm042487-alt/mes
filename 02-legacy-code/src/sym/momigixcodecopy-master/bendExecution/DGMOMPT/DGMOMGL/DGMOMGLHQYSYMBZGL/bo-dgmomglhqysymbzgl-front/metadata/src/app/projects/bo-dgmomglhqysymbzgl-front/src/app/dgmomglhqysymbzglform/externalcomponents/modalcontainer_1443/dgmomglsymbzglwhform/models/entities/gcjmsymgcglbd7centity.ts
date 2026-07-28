
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomAssociatedFactory",
    nodeCode: "momAssociatedFactory"
})
export class Modalcontainer1443dgmomglsymbzglwhformGCJMSYMGCGLBd7cEntity extends Entity {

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
        dataField: 'momMomAssociatedFactory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedFactory.MomMomAssociatedFactory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMomAssociatedFactory_ID: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momMomAssociatedFactory_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssociatedFactory.MomMomAssociatedFactory_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMomAssociatedFactory_MomFactoryName: string;

}