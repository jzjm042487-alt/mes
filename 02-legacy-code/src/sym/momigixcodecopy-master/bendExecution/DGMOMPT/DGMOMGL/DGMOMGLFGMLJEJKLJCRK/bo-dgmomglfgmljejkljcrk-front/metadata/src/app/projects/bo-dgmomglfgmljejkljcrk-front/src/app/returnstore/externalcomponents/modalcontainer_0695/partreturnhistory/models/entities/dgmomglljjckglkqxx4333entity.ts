
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirArea",
    nodeCode: "momReservoirArea"
})
export class Modalcontainer0695partreturnhistoryDGMOMGLLJJCKGLKQXX4333Entity extends Entity {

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
        originalDataField: 'MomWarehouseName',
        dataField: 'momReservoirArea_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea_MomWarehouseName: string;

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

    @NgField({
        originalDataField: 'MomAssignmentGroup',
        dataField: 'momReservoirArea_MomAssignmentGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomAssignmentGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea_MomAssignmentGroup: string;

    @NgField({
        originalDataField: 'ID(MomWarehouseName)',
        dataField: 'momReservoirArea_MomWarehouseName_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomWarehouseName_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea_MomWarehouseName_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseName)',
        dataField: 'momReservoirArea_MomWarehouseName_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomWarehouseName_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirArea_MomWarehouseName_MomWarehouseName: string;

    @NgField({
        originalDataField: 'ID(MomAssignmentGroup)',
        dataField: 'momReservoirArea_MomAssignmentGroup_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomAssignmentGroup_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea_MomAssignmentGroup_ID: string;

    @NgField({
        originalDataField: 'MomTeamName(MomAssignmentGroup)',
        dataField: 'momReservoirArea_MomAssignmentGroup_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirArea.MomReservoirArea_MomAssignmentGroup_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirArea_MomAssignmentGroup_MomTeamName: string;

}