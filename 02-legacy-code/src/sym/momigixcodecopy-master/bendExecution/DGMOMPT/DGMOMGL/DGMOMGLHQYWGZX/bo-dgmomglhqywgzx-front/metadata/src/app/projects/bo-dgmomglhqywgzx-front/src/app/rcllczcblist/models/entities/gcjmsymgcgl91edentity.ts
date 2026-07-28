
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkShopId",
    nodeCode: "momWorkShopId"
})
export class GCJMSYMGCGL91edEntity extends Entity {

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
        originalDataField: 'MomFactoryCode',
        dataField: 'momWorkShopId_MomFactoryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId.MomWorkShopId_MomFactoryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopId_MomFactoryCode: string;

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

}