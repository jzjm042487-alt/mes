
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirAreaIn",
    nodeCode: "momReservoirAreaIn"
})
export class Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX65dfEntity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirAreaIn',
        dataField: 'momReservoirAreaIn',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaIn.MomReservoirAreaIn',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaIn: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momReservoirAreaIn_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaIn.MomReservoirAreaIn_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaIn_ID: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaIn_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirAreaIn_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode',
        dataField: 'momReservoirAreaIn_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momReservoirAreaIn_MomReservoirAreaCode: string;

}