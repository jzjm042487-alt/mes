
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomDispatchOrder",
    nodeCode: "momDispatchOrder"
})
export class Modalcontainer6964hqyreportwindowDispatchOrder239eEntity extends Entity {

    @NgField({
        originalDataField: 'MomDispatchOrder',
        dataField: 'momDispatchOrder',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrder: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momDispatchOrder_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrder_ID: string;

}