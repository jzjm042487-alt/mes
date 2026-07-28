
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirAreaMoveOut",
    nodeCode: "momReservoirAreaMoveOut"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLKQXX8e76Entity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirAreaMoveOut',
        dataField: 'momReservoirAreaMoveOut',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOut: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momReservoirAreaMoveOut_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOut_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momReservoirAreaMoveOut_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOut_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode',
        dataField: 'momReservoirAreaMoveOut_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momReservoirAreaMoveOut_MomReservoirAreaCode: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaMoveOut_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirAreaMoveOut_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaType',
        dataField: 'momReservoirAreaMoveOut_MomReservoirAreaType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomReservoirAreaType',
    })
    momReservoirAreaMoveOut_MomReservoirAreaType: any;

    @NgField({
        originalDataField: 'MomAssignmentGroup',
        dataField: 'momReservoirAreaMoveOut_MomAssignmentGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOut.MomReservoirAreaMoveOut_MomAssignmentGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOut_MomAssignmentGroup: string;

}