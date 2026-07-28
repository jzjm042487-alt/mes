
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomProcessUser",
    nodeCode: "momProcessUser"
})
export class GspUser07b8Entity extends Entity {

    @NgField({
        originalDataField: 'MomProcessUser',
        dataField: 'momProcessUser',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessUser.MomProcessUser',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessUser: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momProcessUser_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessUser.MomProcessUser_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessUser_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momProcessUser_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessUser.MomProcessUser_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessUser_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momProcessUser_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessUser.MomProcessUser_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessUser_Name: string;

}