
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomStore",
    nodeCode: "momStore"
})
export class Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity extends Entity {

    @NgField({
        originalDataField: 'MomStore',
        dataField: 'momStore',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStore.MomStore',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStore: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momStore_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStore.MomStore_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStore_ID: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momStore_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStore.MomStore_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momStore_MomReservoirAreaName: string;

}