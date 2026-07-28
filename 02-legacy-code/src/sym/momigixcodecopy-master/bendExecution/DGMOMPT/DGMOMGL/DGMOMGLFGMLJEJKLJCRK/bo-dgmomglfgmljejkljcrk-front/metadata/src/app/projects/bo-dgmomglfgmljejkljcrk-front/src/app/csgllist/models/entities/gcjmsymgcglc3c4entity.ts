
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWorkShopID",
    nodeCode: "momWorkShopID"
})
export class GCJMSYMGCGLC3C4Entity extends Entity {

    @NgField({
        originalDataField: 'MomWorkShopID',
        dataField: 'momWorkShopID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopID.MomWorkShopID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWorkShopID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopID.MomWorkShopID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopID_ID: string;

    @NgField({
        originalDataField: 'MomFactoryCode',
        dataField: 'momWorkShopID_MomFactoryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopID.MomWorkShopID_MomFactoryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopID_MomFactoryCode: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momWorkShopID_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopID.MomWorkShopID_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkShopID_MomFactoryName: string;

}