
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2735qthcviewLJSLCRKMXEntity } from './ljslcrkmxentity';
import { Modalcontainer2735qthcviewDGMOMGLLJJCKGLCKXX4436Entity } from './dgmomglljjckglckxx4436entity';
import { Modalcontainer2735qthcviewAdministrativeInfo4dbbEntity } from './administrativeinfo4dbbentity';

@NgEntity({
    originalCode: "DGMOMGLLJJCKGLSLCRK",
    nodeCode: "dgmomglljjckglslcrks"
})
export class Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKEntity extends Entity {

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
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momNumber: string;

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
        originalDataField: 'MomDocumentStatus',
        dataField: 'momDocumentStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDocumentStatus',
    })
    momDocumentStatus: any;

    @NgField({
        originalDataField: 'MomHandledBy',
        dataField: 'momHandledBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHandledBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momHandledBy: string;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomApplicant',
        dataField: 'momApplicant',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momAssignmentGroup: string;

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
        originalDataField: 'MomComponentDrawing',
        dataField: 'momComponentDrawing',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentDrawing',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momComponentDrawing: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'momProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProcessName: string;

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
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomlsAbandon',
    })
    momlsAbandon: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'Workshopld',
        dataField: 'workshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    workshopld: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNotes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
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
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momIssuedBy: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWarehouseName: string;

    @NgField({
        originalDataField: 'MomBorrowAndLendUnits',
        dataField: 'momBorrowAndLendUnits',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBorrowAndLendUnits',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBorrowAndLendUnits: string;

    @NgField({
        originalDataField: 'MomBorrowAndLendUnitsName',
        dataField: 'momBorrowAndLendUnitsName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBorrowAndLendUnitsName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBorrowAndLendUnitsName: string;

    @NgField({
        originalDataField: 'MomReportLossesType',
        dataField: 'momReportLossesType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReportLossesType',
    })
    momReportLossesType: any;

    @NgField({
        originalDataField: 'MomReviewer',
        dataField: 'momReviewer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReviewer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momReviewer: string;

    @NgList({
        dataField: 'ljslcrkmxs',
        originalDataField: '',
        type: Modalcontainer2735qthcviewLJSLCRKMXEntity

    })

    ljslcrkmxs: EntityList<Modalcontainer2735qthcviewLJSLCRKMXEntity>;
    @NgObject({
        dataField: 'momWarehouse',
        originalDataField: 'MomWarehouse',
        type: Modalcontainer2735qthcviewDGMOMGLLJJCKGLCKXX4436Entity
    })
    momWarehouse: Modalcontainer2735qthcviewDGMOMGLLJJCKGLCKXX4436Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer2735qthcviewAdministrativeInfo4dbbEntity
    })
    momCreateEdit: Modalcontainer2735qthcviewAdministrativeInfo4dbbEntity;
}