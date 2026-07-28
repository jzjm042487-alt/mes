
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirAreaId",
    nodeCode: "momReservoirAreaId"
})
export class DGMOMGLLJJCKGLKQXX3e48Entity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirAreaId',
        dataField: 'momReservoirAreaId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momReservoirAreaId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId_ID: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode',
        dataField: 'momReservoirAreaId_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momReservoirAreaId_MomReservoirAreaCode: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaId_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirAreaId_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaType',
        dataField: 'momReservoirAreaId_MomReservoirAreaType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType',
    })
    momReservoirAreaId_MomReservoirAreaType: any;

}