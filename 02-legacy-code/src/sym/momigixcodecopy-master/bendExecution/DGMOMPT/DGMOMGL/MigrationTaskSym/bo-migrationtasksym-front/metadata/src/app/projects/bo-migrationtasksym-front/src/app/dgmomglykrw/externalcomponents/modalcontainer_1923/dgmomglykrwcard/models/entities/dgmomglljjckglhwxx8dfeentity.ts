
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocationMoveOut",
    nodeCode: "momGoodsAllocationMoveOut"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLHWXX8dfeEntity extends Entity {

    @NgField({
        originalDataField: 'MomGoodsAllocationMoveOut',
        dataField: 'momGoodsAllocationMoveOut',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOut: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGoodsAllocationMoveOut_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOut_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momGoodsAllocationMoveOut_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOut_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaMessage',
        dataField: 'momGoodsAllocationMoveOut_MomReservoirAreaMessage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomReservoirAreaMessage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOut_MomReservoirAreaMessage: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocationMoveOut_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOut.MomGoodsAllocationMoveOut_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocationMoveOut_MomGoodsAllocation: string;

}