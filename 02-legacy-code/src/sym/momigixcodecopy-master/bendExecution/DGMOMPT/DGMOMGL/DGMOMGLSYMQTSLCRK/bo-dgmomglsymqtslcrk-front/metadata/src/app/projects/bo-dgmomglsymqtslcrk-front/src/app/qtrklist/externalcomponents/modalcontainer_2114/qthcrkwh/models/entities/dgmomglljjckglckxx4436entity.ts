
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWarehouse",
    nodeCode: "momWarehouse"
})
export class Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLCKXX4436Entity extends Entity {

    @NgField({
        originalDataField: 'MomWarehouse',
        dataField: 'momWarehouse',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouse.MomWarehouse',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouse: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momWarehouse_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouse.MomWarehouse_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouse_MomWarehouseName: string;

}