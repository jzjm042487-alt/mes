
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Externalcontainer4890aboutuserslistGspUser85a6Entity } from './gspuser85a6entity';

@NgEntity({
    originalCode: "AboutUsers",
    nodeCode: "aboutUserss",
    allowEmpty: true
})
export class Externalcontainer4890aboutuserslistAboutUsersEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomUserCode',
        dataField: 'momUserCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomUserCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momUserCode: string;

    @NgField({
        originalDataField: 'MomUserName',
        dataField: 'momUserName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomUserName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momUserName: string;

    @NgField({
        originalDataField: 'MomPostName',
        dataField: 'momPostName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPostName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momPostName: string;

    @NgField({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy2: string;

    @NgField({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy3: string;

    @NgField({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy4',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy4: string;

    @NgField({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy5',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy5: string;

    @NgField({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy6',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy6: string;

    @NgField({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy7',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy7: string;

    @NgField({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy8',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy8: string;

    @NgField({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy9',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy9: string;

    @NgField({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy10',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy10: string;

    @NgField({
        originalDataField: 'MomCreateEdit_CreatedBy',
        dataField: 'momCreateEdit_CreatedBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit_CreatedBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    momCreateEdit_CreatedBy: string;

    @NgField({
        originalDataField: 'MomCreateEdit_CreatedOn',
        dataField: 'momCreateEdit_CreatedOn',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCreateEdit_CreatedOn',
        enableTimeZone: true,
    })
    momCreateEdit_CreatedOn: string;

    @NgField({
        originalDataField: 'MomCreateEdit_LastChangedBy',
        dataField: 'momCreateEdit_LastChangedBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit_LastChangedBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    momCreateEdit_LastChangedBy: string;

    @NgField({
        originalDataField: 'MomCreateEdit_LastChangedOn',
        dataField: 'momCreateEdit_LastChangedOn',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCreateEdit_LastChangedOn',
        enableTimeZone: true,
    })
    momCreateEdit_LastChangedOn: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlsAbandon',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlsAbandon: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDataState',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1],
                message: '最大长度为1',
            }
        ]
    })
    momDataState: string;

    @NgField({
        originalDataField: 'MomIsTeamLeader',
        dataField: 'momIsTeamLeader',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsTeamLeader',
    })
    momIsTeamLeader: any;

    @NgField({
        originalDataField: 'MomIsForman',
        dataField: 'momIsForman',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsForman',
    })
    momIsForman: any;

    @NgObject({
        dataField: 'momEmployeeID',
        originalDataField: 'MomEmployeeID',
        type: Externalcontainer4890aboutuserslistGspUser85a6Entity
    })
    momEmployeeID: Externalcontainer4890aboutuserslistGspUser85a6Entity;
}