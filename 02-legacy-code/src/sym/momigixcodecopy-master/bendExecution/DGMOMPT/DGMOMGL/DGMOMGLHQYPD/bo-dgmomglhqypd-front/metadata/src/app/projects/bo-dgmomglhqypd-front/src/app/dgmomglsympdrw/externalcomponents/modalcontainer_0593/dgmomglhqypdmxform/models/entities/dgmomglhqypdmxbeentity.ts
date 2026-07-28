
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0593dgmomglhqypdmxformDGMOMGLLJJCKGLKCMX8d08Entity } from './dgmomglljjckglkcmx8d08entity';
import { Modalcontainer0593dgmomglhqypdmxformGspUser439eEntity } from './gspuser439eentity';

@NgEntity({
    originalCode: "DGMOMGLHQYPDMXBE",
    nodeCode: "dgmomglhqypdmxbes",
    allowEmpty: true
})
export class Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBEEntity extends Entity {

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
        originalDataField: 'MomInventoryTime',
        dataField: 'momInventoryTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryTime',
        enableTimeZone: true,
    })
    momInventoryTime: string;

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
        originalDataField: 'MomSLCRKXX',
        dataField: 'momSLCRKXX',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSLCRKXX',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSLCRKXX: string;

    @NgField({
        originalDataField: 'MomInventoryNumber',
        dataField: 'momInventoryNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryNumber',
    })
    momInventoryNumber: any;

    @NgField({
        originalDataField: 'ProfitLossFigures',
        dataField: 'profitLossFigures',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ProfitLossFigures',
    })
    profitLossFigures: any;

    @NgField({
        originalDataField: 'MomPhysicalInventory',
        dataField: 'momPhysicalInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPhysicalInventory',
    })
    momPhysicalInventory: any;

    @NgObject({
        dataField: 'momInventoryDetailsId',
        originalDataField: 'MomInventoryDetailsId',
        type: Modalcontainer0593dgmomglhqypdmxformDGMOMGLLJJCKGLKCMX8d08Entity
    })
    momInventoryDetailsId: Modalcontainer0593dgmomglhqypdmxformDGMOMGLLJJCKGLKCMX8d08Entity;
    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: Modalcontainer0593dgmomglhqypdmxformGspUser439eEntity
    })
    momEmployeeId: Modalcontainer0593dgmomglhqypdmxformGspUser439eEntity;
}