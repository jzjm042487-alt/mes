
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirAreaMoveOn",
    nodeCode: "momReservoirAreaMoveOn"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLKQXX7915Entity extends Entity {

    @NgField({
        originalDataField: 'MomReservoirAreaMoveOn',
        dataField: 'momReservoirAreaMoveOn',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOn: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momReservoirAreaMoveOn_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOn_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momReservoirAreaMoveOn_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOn_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode',
        dataField: 'momReservoirAreaMoveOn_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momReservoirAreaMoveOn_MomReservoirAreaCode: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaMoveOn_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirAreaMoveOn_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaType',
        dataField: 'momReservoirAreaMoveOn_MomReservoirAreaType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomReservoirAreaType',
    })
    momReservoirAreaMoveOn_MomReservoirAreaType: any;

    @NgField({
        originalDataField: 'MomAssignmentGroup',
        dataField: 'momReservoirAreaMoveOn_MomAssignmentGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaMoveOn.MomReservoirAreaMoveOn_MomAssignmentGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaMoveOn_MomAssignmentGroup: string;

}