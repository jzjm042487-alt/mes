
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirArea",
    nodeCode: "momReservoirArea"
})
export class Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLKQXX2d02Entity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirArea',
        dataField: 'momReservoirArea',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momReservoirArea_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea_ID: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode',
        dataField: 'momReservoirArea_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momReservoirArea_MomReservoirAreaCode: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirArea_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirArea_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaType',
        dataField: 'momReservoirArea_MomReservoirAreaType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReservoirArea.MomReservoirArea_MomReservoirAreaType',
    })
    momReservoirArea_MomReservoirAreaType: any;

}