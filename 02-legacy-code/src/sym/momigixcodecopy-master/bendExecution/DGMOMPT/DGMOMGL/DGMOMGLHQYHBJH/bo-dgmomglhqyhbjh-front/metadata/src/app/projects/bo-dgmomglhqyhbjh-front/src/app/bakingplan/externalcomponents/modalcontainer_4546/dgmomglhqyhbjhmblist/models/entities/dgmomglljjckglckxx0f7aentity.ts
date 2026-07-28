
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWareHouseId",
    nodeCode: "momWareHouseId"
})
export class Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLCKXX0f7aEntity extends Entity {

    @NgField({
        originalDataField: 'MomWareHouseId',
        dataField: 'momWareHouseId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouseId.MomWareHouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWareHouseId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWareHouseId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouseId.MomWareHouseId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWareHouseId_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momWareHouseId_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouseId.MomWareHouseId_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWareHouseId_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomWarehouseCode',
        dataField: 'momWareHouseId_MomWarehouseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouseId.MomWareHouseId_MomWarehouseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momWareHouseId_MomWarehouseCode: string;

}