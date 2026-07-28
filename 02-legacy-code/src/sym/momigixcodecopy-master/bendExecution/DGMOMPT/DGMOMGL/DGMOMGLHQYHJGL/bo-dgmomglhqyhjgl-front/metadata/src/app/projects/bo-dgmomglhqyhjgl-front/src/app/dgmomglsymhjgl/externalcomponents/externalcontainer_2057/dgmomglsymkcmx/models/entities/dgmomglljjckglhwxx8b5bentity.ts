
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGoodsAllocationId",
    nodeCode: "momGoodsAllocationId"
})
export class Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLHWXX8b5bEntity extends Entity {

    @NgField({
        originalDataField: 'MomGoodsAllocationId',
        dataField: 'momGoodsAllocationId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationId.MomGoodsAllocationId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocationId: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationId.MomGoodsAllocation_MomGoodsAllocation',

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
        path: 'MomGoodsAllocationId.MomGoodsAllocation_MomNotes',
    })
    momGoodsAllocation_MomNotes: any;

}