
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocationMoveOn",
    nodeCode: "momGoodsAllocationMoveOn"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLHWXX6038Entity extends Entity {

    @NgField({
        originalDataField: 'MomGoodsAllocationMoveOn',
        dataField: 'momGoodsAllocationMoveOn',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOn: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGoodsAllocationMoveOn_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOn_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momGoodsAllocationMoveOn_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOn_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaMessage',
        dataField: 'momGoodsAllocationMoveOn_MomReservoirAreaMessage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomReservoirAreaMessage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationMoveOn_MomReservoirAreaMessage: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocationMoveOn_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationMoveOn.MomGoodsAllocationMoveOn_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocationMoveOn_MomGoodsAllocation: string;

}