
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocationOut",
    nodeCode: "momGoodsAllocationOut"
})
export class Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX5d14Entity extends Entity {

    @NgField({
        originalDataField: 'MomGoodsAllocationOut',
        dataField: 'momGoodsAllocationOut',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationOut.MomGoodsAllocationOut',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationOut: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGoodsAllocationOut_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationOut.MomGoodsAllocationOut_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationOut_ID: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocationOut_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocationOut_MomGoodsAllocation: string;

}