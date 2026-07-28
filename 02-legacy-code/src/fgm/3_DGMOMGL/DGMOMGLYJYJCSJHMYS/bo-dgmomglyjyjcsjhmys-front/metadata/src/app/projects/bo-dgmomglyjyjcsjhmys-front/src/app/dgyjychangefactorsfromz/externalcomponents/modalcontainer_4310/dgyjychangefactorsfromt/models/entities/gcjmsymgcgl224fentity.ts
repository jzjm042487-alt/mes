
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomFactoryName",
    nodeCode: "momFactoryName"
})
export class Modalcontainer4310dgyjychangefactorsfromtGCJMSYMGCGL224fEntity extends Entity {

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momFactoryName',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryName.MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryName: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momFactoryName_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryName.MomFactoryName_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryName_MomFactoryName: string;

}