
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartOrder",
    nodeCode: "momPartOrder"
})
export class Modalcontainer6964hqyreportwindowComponentBatchOrder8572Entity extends Entity {

    @NgField({
        originalDataField: 'MomPartOrder',
        dataField: 'momPartOrder',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartOrder.MomPartOrder',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartOrder: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momPartOrder_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartOrder.MomPartOrder_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartOrder_ID: string;

}