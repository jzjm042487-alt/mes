
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodSalLocationId",
    nodeCode: "momGoodSalLocationId"
})
export class DGMOMGLLJJCKGLHWXXD062Entity extends Entity {

    @NgField({
        originalDataField: 'MomGoodSalLocationId',
        dataField: 'momGoodSalLocationId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodSalLocationId.MomGoodSalLocationId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodSalLocationId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGoodSalLocationId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodSalLocationId.MomGoodSalLocationId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodSalLocationId_ID: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodSalLocationId_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodSalLocationId_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momGoodSalLocationId_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodSalLocationId_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaMessage',
        dataField: 'momGoodSalLocationId_MomReservoirAreaMessage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodSalLocationId_MomReservoirAreaMessage: string;

}