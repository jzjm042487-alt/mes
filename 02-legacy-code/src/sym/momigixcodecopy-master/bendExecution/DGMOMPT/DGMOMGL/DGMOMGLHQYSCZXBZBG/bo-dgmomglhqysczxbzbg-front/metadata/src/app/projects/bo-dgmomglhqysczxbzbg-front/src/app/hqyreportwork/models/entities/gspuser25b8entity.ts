
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "reporterId",
    nodeCode: "reporterId"
})
export class GspUser25b8Entity extends Entity {

    @NgField({
        originalDataField: 'reporterId',
        dataField: 'reporterId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'reporterId.reporterId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    reporterId: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'reporterId_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'reporterId.reporterId_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    reporterId_Name: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'reporterId_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'reporterId.reporterId_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    reporterId_Code: string;

}