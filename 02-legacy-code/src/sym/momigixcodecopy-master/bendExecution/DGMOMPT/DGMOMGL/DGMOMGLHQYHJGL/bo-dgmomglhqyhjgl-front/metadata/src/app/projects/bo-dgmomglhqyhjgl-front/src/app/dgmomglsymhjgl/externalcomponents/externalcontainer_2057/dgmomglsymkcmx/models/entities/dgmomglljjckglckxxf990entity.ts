
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWarehouseId",
    nodeCode: "momWarehouseId"
})
export class Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLCKXXF990Entity extends Entity {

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
        originalDataField: 'MomWarehouseName',
        dataField: 'momWarehouse_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouse_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouse_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomWarehouseCode',
        dataField: 'momWarehouse_MomWarehouseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouse_MomWarehouseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momWarehouse_MomWarehouseCode: string;

    @NgField({
        originalDataField: 'MomWarehouseHead',
        dataField: 'momWarehouse_MomWarehouseHead',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouse_MomWarehouseHead',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouse_MomWarehouseHead: string;

    @NgField({
        originalDataField: 'MomAffiliatedFactory',
        dataField: 'momWarehouse_MomAffiliatedFactory',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseId.MomWarehouse_MomAffiliatedFactory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouse_MomAffiliatedFactory: string;

}