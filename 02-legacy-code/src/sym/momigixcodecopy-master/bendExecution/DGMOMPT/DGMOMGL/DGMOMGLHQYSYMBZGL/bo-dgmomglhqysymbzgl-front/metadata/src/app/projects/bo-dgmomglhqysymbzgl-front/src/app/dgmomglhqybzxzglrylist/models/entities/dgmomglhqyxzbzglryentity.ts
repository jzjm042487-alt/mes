
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { GspUserB68aEntity } from './gspuserb68aentity';

@NgEntity({
    originalCode: "DGMOMGLHQYXZBZGLRY",
    nodeCode: "dgmomglhqyxzbzglrys",
    allowEmpty: true
})
export class DGMOMGLHQYXZBZGLRYEntity extends Entity {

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
        originalDataField: 'MomPosition',
        dataField: 'momPosition',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPosition',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPosition: string;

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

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

    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: GspUserB68aEntity
    })
    momEmployeeId: GspUserB68aEntity;
}