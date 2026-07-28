
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMGJGZCRKMXBEntity } from './dgmomglsymgjgzcrkmxbentity';
import { AdministrativeInfo1b1bEntity } from './administrativeinfo1b1bentity';
import { BillStateF519Entity } from './billstatef519entity';
import { ProcessInstance3ae1Entity } from './processinstance3ae1entity';

@NgEntity({
    originalCode: "DGMOMGLSYMGJGZCRKB",
    nodeCode: "dgmomglsymgjgzcrkbs",
    allowEmpty: true
})
export class DGMOMGLSYMGJGZCRKBEntity extends Entity {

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
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomApplicant',
        dataField: 'momApplicant',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momApplicant: string;

    @NgField({
        originalDataField: 'MomAssignmentGroup',
        dataField: 'momAssignmentGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssignmentGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAssignmentGroup: string;

    @NgField({
        originalDataField: 'MomDocumentStatus',
        dataField: 'momDocumentStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDocumentStatus',
    })
    momDocumentStatus: any;

    @NgField({
        originalDataField: 'MomDocumentTime',
        dataField: 'momDocumentTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDocumentTime',
        enableTimeZone: true,
    })
    momDocumentTime: string;

    @NgField({
        originalDataField: 'MomDocumentType',
        dataField: 'momDocumentType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDocumentType',
    })
    momDocumentType: any;

    @NgField({
        originalDataField: 'MomHandledBy',
        dataField: 'momHandledBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHandledBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHandledBy: string;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNumber: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'momProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessName: string;

    @NgField({
        originalDataField: 'MomWareHouseID',
        dataField: 'momWareHouseID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouseID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWareHouseID: string;

    @NgField({
        originalDataField: 'MomWorkShopId',
        dataField: 'momWorkShopId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momWorkShopId: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNotes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNotes: string;

    @NgField({
        originalDataField: 'MomIssuedBy',
        dataField: 'momIssuedBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomIssuedBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momIssuedBy: string;

    @NgField({
        originalDataField: 'MomWareHouseName',
        dataField: 'momWareHouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWareHouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWareHouseName: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomReviewer',
        dataField: 'momReviewer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReviewer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReviewer: string;

    @NgField({
        originalDataField: 'MomType',
        dataField: 'momType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomType',
    })
    momType: any;

    @NgList({
        dataField: 'dgmomglsymgjgzcrkmxbs',
        originalDataField: '',
        type: DGMOMGLSYMGJGZCRKMXBEntity

    })

    dgmomglsymgjgzcrkmxbs: EntityList<DGMOMGLSYMGJGZCRKMXBEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo1b1bEntity
    })
    momCreateEdit: AdministrativeInfo1b1bEntity;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillStateF519Entity
    })
    billStatus: BillStateF519Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance3ae1Entity
    })
    processInstance: ProcessInstance3ae1Entity;
}