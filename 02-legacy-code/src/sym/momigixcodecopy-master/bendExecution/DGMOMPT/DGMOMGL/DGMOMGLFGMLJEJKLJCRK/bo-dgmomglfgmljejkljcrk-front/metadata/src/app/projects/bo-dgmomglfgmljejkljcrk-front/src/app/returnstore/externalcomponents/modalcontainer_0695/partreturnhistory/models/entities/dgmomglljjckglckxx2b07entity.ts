
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWarehouseId",
    nodeCode: "momWarehouseId"
})
export class Modalcontainer0695partreturnhistoryDGMOMGLLJJCKGLCKXX2b07Entity extends Entity {

    @NgField({
        originalDataField: 'MomWarehouseId',
        dataField: 'momWarehouseId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouseId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWarehouseId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouseId_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momWarehouseId_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouseId_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomWarehouseCode',
        dataField: 'momWarehouseId_MomWarehouseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomWarehouseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momWarehouseId_MomWarehouseCode: string;

    @NgField({
        originalDataField: 'MomWarehouseHead',
        dataField: 'momWarehouseId_MomWarehouseHead',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomWarehouseHead',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouseId_MomWarehouseHead: string;

    @NgField({
        originalDataField: 'MomAffiliatedFactory',
        dataField: 'momWarehouseId_MomAffiliatedFactory',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomAffiliatedFactory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouseId_MomAffiliatedFactory: string;

    @NgField({
        originalDataField: 'ID(MomWarehouseHead)',
        dataField: 'momWarehouseId_MomWarehouseHead_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouseId_MomWarehouseHead_ID: string;

    @NgField({
        originalDataField: 'Name(MomWarehouseHead)',
        dataField: 'momWarehouseId_MomWarehouseHead_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouseId_MomWarehouseHead_Name: string;

    @NgField({
        originalDataField: 'ID(MomAffiliatedFactory)',
        dataField: 'momWarehouseId_MomAffiliatedFactory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouseId_MomAffiliatedFactory_ID: string;

    @NgField({
        originalDataField: 'MomFactoryName(MomAffiliatedFactory)',
        dataField: 'momWarehouseId_MomAffiliatedFactory_MomFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouseId_MomAffiliatedFactory_MomFactoryName: string;

    @NgField({
        originalDataField: 'Workshopld',
        dataField: 'momWarehouseId_Workshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouseId_Workshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWarehouseId_Workshopld: string;

}