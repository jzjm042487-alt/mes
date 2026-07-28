
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkShopId",
    nodeCode: "momWorkShopId"
})
export class Modalcontainer3678pcsjwhGCJMSYMGCGLBea6Entity extends Entity {

    @NgField({
        originalDataField: 'MomWorkShopId',
        dataField: 'momWorkShopId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId.MomWorkShopId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWorkShopId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId.MomWorkShopId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopId_ID: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momWorkShopId_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId.MomWorkShopId_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopId_MomFactoryName: string;

    @NgField({
        originalDataField: 'MomFactoryShortName',
        dataField: 'momWorkShopId_MomFactoryShortName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId.MomWorkShopId_MomFactoryShortName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopId_MomFactoryShortName: string;

    @NgField({
        originalDataField: 'MomFactoryType',
        dataField: 'momWorkShopId_MomFactoryType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId.MomWorkShopId_MomFactoryType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopId_MomFactoryType: string;

}