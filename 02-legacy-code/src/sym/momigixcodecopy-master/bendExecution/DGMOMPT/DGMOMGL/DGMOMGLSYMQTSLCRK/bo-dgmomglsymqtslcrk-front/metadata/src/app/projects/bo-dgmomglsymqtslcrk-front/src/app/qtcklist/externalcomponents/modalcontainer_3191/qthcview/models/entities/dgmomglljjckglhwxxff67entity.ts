
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomTranshipmentHW",
    nodeCode: "momTranshipmentHW"
})
export class Modalcontainer3191qthcviewDGMOMGLLJJCKGLHWXXFF67Entity extends Entity {

    @NgField({
        originalDataField: 'MomTranshipmentHW',
        dataField: 'momTranshipmentHW',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTranshipmentHW.MomTranshipmentHW',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTranshipmentHW: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momTranshipmentHW_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTranshipmentHW.MomTranshipmentHW_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTranshipmentHW_ID: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momTranshipmentHW_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTranshipmentHW.MomTranshipmentHW_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momTranshipmentHW_MomGoodsAllocation: string;

}