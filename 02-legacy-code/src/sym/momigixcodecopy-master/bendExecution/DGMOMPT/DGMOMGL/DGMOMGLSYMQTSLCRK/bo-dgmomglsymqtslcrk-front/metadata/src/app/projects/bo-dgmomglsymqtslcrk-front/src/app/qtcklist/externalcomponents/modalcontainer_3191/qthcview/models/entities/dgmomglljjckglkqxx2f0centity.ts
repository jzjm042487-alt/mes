
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomTranshipmentKQ",
    nodeCode: "momTranshipmentKQ"
})
export class Modalcontainer3191qthcviewDGMOMGLLJJCKGLKQXX2f0cEntity extends Entity {

    @NgField({
        originalDataField: 'MomTranshipmentKQ',
        dataField: 'momTranshipmentKQ',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTranshipmentKQ.MomTranshipmentKQ',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTranshipmentKQ: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momTranshipmentKQ_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTranshipmentKQ.MomTranshipmentKQ_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTranshipmentKQ_ID: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momTranshipmentKQ_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTranshipmentKQ.MomTranshipmentKQ_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momTranshipmentKQ_MomReservoirAreaName: string;

}