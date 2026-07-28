
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomCompleteEmployeeId",
    nodeCode: "momCompleteEmployeeId"
})
export class GspUser9abdEntity extends Entity {

    @NgField({
        originalDataField: 'MomCompleteEmployeeId',
        dataField: 'momCompleteEmployeeId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompleteEmployeeId.MomCompleteEmployeeId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCompleteEmployeeId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momCompleteEmployeeId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompleteEmployeeId.MomCompleteEmployeeId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCompleteEmployeeId_ID: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momCompleteEmployeeId_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompleteEmployeeId.MomCompleteEmployeeId_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCompleteEmployeeId_Name: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momCompleteEmployeeId_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompleteEmployeeId.MomCompleteEmployeeId_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCompleteEmployeeId_Code: string;

}