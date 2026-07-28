
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocation",
    nodeCode: "momGoodsAllocation"
})
export class Modalcontainer0695partreturnhistoryDGMOMGLLJJCKGLHWXX9de4Entity extends Entity {

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocation',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGoodsAllocation_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momGoodsAllocation_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaMessage',
        dataField: 'momGoodsAllocation_MomReservoirAreaMessage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation_MomReservoirAreaMessage: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocation_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momGoodsAllocation_MomNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomNotes',
    })
    momGoodsAllocation_MomNotes: any;

    @NgField({
        originalDataField: 'ID(MomWarehouseName)',
        dataField: 'momGoodsAllocation_MomWarehouseName_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation_MomWarehouseName_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseName)',
        dataField: 'momGoodsAllocation_MomWarehouseName_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomWarehouseName_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocation_MomWarehouseName_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaCode(MomReservoirAreaMessage)',
        dataField: 'momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaCode: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName(MomReservoirAreaMessage)',
        dataField: 'momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaType(MomReservoirAreaMessage)',
        dataField: 'momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType',
    })
    momGoodsAllocation_MomReservoirAreaMessage_MomReservoirAreaType: any;

    @NgField({
        originalDataField: 'ID(MomReservoirAreaMessage)',
        dataField: 'momGoodsAllocation_MomReservoirAreaMessage_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation.MomGoodsAllocation_MomReservoirAreaMessage_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation_MomReservoirAreaMessage_ID: string;

}