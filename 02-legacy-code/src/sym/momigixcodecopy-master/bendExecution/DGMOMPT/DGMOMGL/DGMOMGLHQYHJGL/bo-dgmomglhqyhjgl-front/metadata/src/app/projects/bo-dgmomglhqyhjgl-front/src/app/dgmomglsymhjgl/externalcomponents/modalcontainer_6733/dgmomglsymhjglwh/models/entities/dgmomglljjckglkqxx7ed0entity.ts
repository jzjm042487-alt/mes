
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomReservoirAreaId",
    nodeCode: "momReservoirAreaId"
})
export class Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLKQXX7ed0Entity extends Entity {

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

    @NgField({
        originalDataField: 'MomAssignmentGroup',
        dataField: 'momReservoirAreaId_MomAssignmentGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId_MomAssignmentGroup: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momReservoirAreaId_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId_MomWarehouseName: string;

    @NgField({
        originalDataField: 'Workshopld',
        dataField: 'momReservoirAreaId_Workshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_Workshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momReservoirAreaId_Workshopld: string;

    @NgField({
        originalDataField: 'ID(MomWarehouseName)',
        dataField: 'momReservoirAreaId_MomWarehouseName_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId_MomWarehouseName_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseName)',
        dataField: 'momReservoirAreaId_MomWarehouseName_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momReservoirAreaId_MomWarehouseName_MomWarehouseName: string;

    @NgField({
        originalDataField: 'ID(MomAssignmentGroup)',
        dataField: 'momReservoirAreaId_MomAssignmentGroup_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId_MomAssignmentGroup_ID: string;

    @NgField({
        originalDataField: 'MomTeamName(MomAssignmentGroup)',
        dataField: 'momReservoirAreaId_MomAssignmentGroup_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaId_MomAssignmentGroup_MomTeamName: string;

}