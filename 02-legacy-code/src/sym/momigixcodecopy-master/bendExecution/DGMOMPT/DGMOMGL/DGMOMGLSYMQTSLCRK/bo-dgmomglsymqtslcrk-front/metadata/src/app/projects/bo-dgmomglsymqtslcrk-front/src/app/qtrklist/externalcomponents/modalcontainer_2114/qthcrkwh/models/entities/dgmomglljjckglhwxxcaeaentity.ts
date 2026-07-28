
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocation",
    nodeCode: "momGoodsAllocation"
})
export class Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXCaeaEntity extends Entity {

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

}