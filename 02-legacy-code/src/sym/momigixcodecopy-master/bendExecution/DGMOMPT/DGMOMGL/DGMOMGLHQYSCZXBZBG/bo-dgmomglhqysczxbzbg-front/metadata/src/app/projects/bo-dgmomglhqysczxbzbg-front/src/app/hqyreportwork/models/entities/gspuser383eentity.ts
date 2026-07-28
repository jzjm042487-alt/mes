
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "dispatchWorkerId",
    nodeCode: "dispatchWorkerId"
})
export class GspUser383eEntity extends Entity {

    @NgField({
        originalDataField: 'dispatchWorkerId',
        dataField: 'dispatchWorkerId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchWorkerId.dispatchWorkerId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    dispatchWorkerId: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'dispatchWorkerId_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchWorkerId.dispatchWorkerId_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    dispatchWorkerId_Name: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'dispatchWorkerId_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchWorkerId.dispatchWorkerId_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    dispatchWorkerId_Code: string;

}