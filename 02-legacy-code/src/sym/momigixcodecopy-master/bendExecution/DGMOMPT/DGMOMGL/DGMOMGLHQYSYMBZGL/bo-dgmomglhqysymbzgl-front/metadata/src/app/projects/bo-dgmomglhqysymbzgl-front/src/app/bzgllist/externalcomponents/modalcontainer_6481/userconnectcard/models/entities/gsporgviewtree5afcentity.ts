
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "sysorgid",
    nodeCode: "sysorgid"
})
export class Modalcontainer6481userconnectcardGspOrgViewTree5afcEntity extends Entity {

    @NgField({
        originalDataField: 'sysorgid',
        dataField: 'sysorgid',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'sysorgid.sysorgid',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    sysorgid: string;

    @NgField({
        originalDataField: 'id',
        dataField: 'sysorgid_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'sysorgid.sysorgid_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    sysorgid_ID: string;

    @NgField({
        originalDataField: 'code',
        dataField: 'sysorgid_code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'sysorgid.sysorgid_code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    sysorgid_code: string;

    @NgField({
        originalDataField: 'name',
        dataField: 'sysorgid_name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'sysorgid.sysorgid_name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    sysorgid_name: string;

}