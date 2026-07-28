
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer6481userconnectcardGspOrgViewTree5afcEntity } from './gsporgviewtree5afcentity';

@NgEntity({
    originalCode: "GspUserWithOrgName",
    nodeCode: "gspUserWithOrgNames",
    allowEmpty: true
})
export class Modalcontainer6481userconnectcardGspUserWithOrgNameEntity extends Entity {

    @NgField({
        originalDataField: 'id',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'code',
        dataField: 'code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [120],
                message: '最大长度为120',
            }
        ]
    })
    code: string;

    @NgField({
        originalDataField: 'name',
        dataField: 'name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [120],
                message: '最大长度为120',
            }
        ]
    })
    name: string;

    @NgField({
        originalDataField: 'usergroup',
        dataField: 'usergroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'usergroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    usergroup: string;

    @NgField({
        originalDataField: 'tenantid',
        dataField: 'tenantid',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'tenantid',
    })
    tenantid: any;

    @NgField({
        originalDataField: 'seclevel',
        dataField: 'seclevel',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'seclevel',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    seclevel: string;

    @NgField({
        originalDataField: 'usertype',
        dataField: 'usertype',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'usertype',
    })
    usertype: any;

    @NgField({
        originalDataField: 'LastLoginTime',
        dataField: 'lastLoginTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'LastLoginTime',
        enableTimeZone: true,
    })
    lastLoginTime: string;

    @NgField({
        originalDataField: 'OrgIdPath',
        dataField: 'orgIdPath',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'OrgIdPath',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    orgIdPath: string;

    @NgField({
        originalDataField: 'createdtime',
        dataField: 'createdtime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'createdtime',
        enableTimeZone: true,

        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    createdtime: string;

    @NgField({
        originalDataField: 'lastmodifier',
        dataField: 'lastmodifier',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'lastmodifier',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    lastmodifier: string;

    @NgField({
        originalDataField: 'lastmodifiedtime',
        dataField: 'lastmodifiedtime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'lastmodifiedtime',
        enableTimeZone: true,
    })
    lastmodifiedtime: string;

    @NgField({
        originalDataField: 'sex',
        dataField: 'sex',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'sex',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1],
                message: '最大长度为1',
            }
        ]
    })
    sex: string;

    @NgField({
        originalDataField: 'ordernum',
        dataField: 'ordernum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ordernum',
    })
    ordernum: any;

    @NgField({
        originalDataField: 'topGroup',
        dataField: 'topGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'topGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    topGroup: string;

    @NgField({
        originalDataField: 'curGroup',
        dataField: 'curGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'curGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    curGroup: string;

    @NgField({
        originalDataField: 'orgName',
        dataField: 'orgName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'orgName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    orgName: string;

    @NgObject({
        dataField: 'sysorgid',
        originalDataField: 'sysorgid',
        type: Modalcontainer6481userconnectcardGspOrgViewTree5afcEntity
    })
    sysorgid: Modalcontainer6481userconnectcardGspOrgViewTree5afcEntity;
}