
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocationIn",
    nodeCode: "momGoodsAllocationIn"
})
export class Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX9950Entity extends Entity {

    @NgField({
        originalDataField: 'MomGoodsAllocationIn',
        dataField: 'momGoodsAllocationIn',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationIn.MomGoodsAllocationIn',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationIn: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGoodsAllocationIn_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationIn.MomGoodsAllocationIn_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationIn_ID: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocationIn_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momGoodsAllocationIn_MomGoodsAllocation: string;

}