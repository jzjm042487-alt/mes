
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2550ljpdmxlistDgFgmComponent04ffEntity } from './dgfgmcomponent04ffentity';
import { Modalcontainer2550ljpdmxlistGspUser3883Entity } from './gspuser3883entity';
import { Modalcontainer2550ljpdmxlistDGMOMGLSYMLJCRKBBA334Entity } from './dgmomglsymljcrkbba334entity';

@NgEntity({
    originalCode: "DGMOMGLLJPDSYMMX",
    nodeCode: "dgmomglljpdsymmxs",
    allowEmpty: true
})
export class Modalcontainer2550ljpdmxlistDGMOMGLLJPDSYMMXEntity extends Entity {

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
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomYKNumber',
        dataField: 'momYKNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomYKNumber',
    })
    momYKNumber: any;

    @NgObject({
        dataField: 'momPartId',
        originalDataField: 'MomPartId',
        type: Modalcontainer2550ljpdmxlistDgFgmComponent04ffEntity
    })
    momPartId: Modalcontainer2550ljpdmxlistDgFgmComponent04ffEntity;
    @NgObject({
        dataField: 'momEmployee',
        originalDataField: 'MomEmployee',
        type: Modalcontainer2550ljpdmxlistGspUser3883Entity
    })
    momEmployee: Modalcontainer2550ljpdmxlistGspUser3883Entity;
    @NgObject({
        dataField: 'momBBId',
        originalDataField: 'MomBBId',
        type: Modalcontainer2550ljpdmxlistDGMOMGLSYMLJCRKBBA334Entity
    })
    momBBId: Modalcontainer2550ljpdmxlistDGMOMGLSYMLJCRKBBA334Entity;
}