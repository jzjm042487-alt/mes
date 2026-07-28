
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWarehouseId",
    nodeCode: "momWarehouseId"
})
export class Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLCKXX2f2dEntity extends Entity {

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

}