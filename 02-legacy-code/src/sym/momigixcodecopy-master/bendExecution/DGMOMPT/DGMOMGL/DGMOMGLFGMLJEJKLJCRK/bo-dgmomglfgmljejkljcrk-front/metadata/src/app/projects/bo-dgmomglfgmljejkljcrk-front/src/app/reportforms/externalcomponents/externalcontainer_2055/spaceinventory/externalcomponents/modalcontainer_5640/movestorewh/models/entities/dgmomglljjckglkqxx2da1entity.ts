
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirAreaOut",
    nodeCode: "momReservoirAreaOut"
})
export class Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX2da1Entity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirAreaOut',
        dataField: 'momReservoirAreaOut',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaOut.MomReservoirAreaOut',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaOut: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momReservoirAreaOut_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaOut.MomReservoirAreaOut_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaOut_ID: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaOut_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirAreaOut_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode',
        dataField: 'momReservoirAreaOut_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momReservoirAreaOut_MomReservoirAreaCode: string;

}