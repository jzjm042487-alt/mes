
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomAuditUser",
    nodeCode: "momAuditUser"
})
export class GspUser76ecEntity extends Entity {

    @NgField({
        originalDataField: 'MomAuditUser',
        dataField: 'momAuditUser',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAuditUser.MomAuditUser',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAuditUser: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momAuditUser_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAuditUser.MomAuditUser_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAuditUser_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momAuditUser_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAuditUser.MomAuditUser_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAuditUser_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momAuditUser_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAuditUser.MomAuditUser_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAuditUser_Name: string;

}