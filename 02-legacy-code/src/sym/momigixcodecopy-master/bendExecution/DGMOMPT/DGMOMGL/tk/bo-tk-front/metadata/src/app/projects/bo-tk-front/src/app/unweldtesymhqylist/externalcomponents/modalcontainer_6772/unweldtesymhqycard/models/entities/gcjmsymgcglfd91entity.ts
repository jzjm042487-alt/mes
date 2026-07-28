
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkShop",
    nodeCode: "momWorkShop"
})
export class Modalcontainer6772unweldtesymhqycardGCJMSYMGCGLFd91Entity extends Entity {

    @NgField({
        originalDataField: 'MomWorkShop',
        dataField: 'momWorkShop',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShop.MomWorkShop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWorkShop: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWorkShop_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShop.MomWorkShop_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShop_ID: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momWorkShop_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShop.MomWorkShop_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShop_MomFactoryName: string;

}