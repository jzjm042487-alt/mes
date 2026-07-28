
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWareHouse",
    nodeCode: "momWareHouse"
})
export class DGMOMGLLJJCKGLCKXXB8c1Entity extends Entity {

    @NgField({
        originalDataField: 'MomWareHouse',
        dataField: 'momWareHouse',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouse.MomWareHouse',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWareHouse: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWareHouse_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouse.MomWareHouse_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWareHouse_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momWareHouse_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouse.MomWareHouse_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWareHouse_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomWarehouseCode',
        dataField: 'momWareHouse_MomWarehouseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouse.MomWareHouse_MomWarehouseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momWareHouse_MomWarehouseCode: string;

}