
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0695partreturnhistoryDGMOMLJCRKMXSYMEntity } from './dgmomljcrkmxsymentity';
import { Modalcontainer0695partreturnhistoryDGMOMGLLJJCKGLCKXX2b07Entity } from './dgmomglljjckglckxx2b07entity';
import { Modalcontainer0695partreturnhistoryGspUser361eEntity } from './gspuser361eentity';
import { Modalcontainer0695partreturnhistoryDGMOMGLCLFSCGLF8aFEntity } from './dgmomglclfscglf8afentity';
import { Modalcontainer0695partreturnhistoryAdministrativeInfo3a25Entity } from './administrativeinfo3a25entity';
import { Modalcontainer0695partreturnhistoryDGMOMGLHQYBZGL2a1dEntity } from './dgmomglhqybzgl2a1dentity';
import { Modalcontainer0695partreturnhistoryGspUserEadfEntity } from './gspusereadfentity';

@NgEntity({
    originalCode: "DGMOMLJCRKSYM",
    nodeCode: "dgmomljcrksyms"
})
export class Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMEntity extends Entity {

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
        originalDataField: 'MomCode',
        dataField: 'momCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCode: string;

    @NgField({
        originalDataField: 'MomManufacturers',
        dataField: 'momManufacturers',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomManufacturers',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momManufacturers: string;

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
        originalDataField: 'MomDocumentTime',
        dataField: 'momDocumentTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDocumentTime',
        enableTimeZone: true,
    })
    momDocumentTime: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomDocumentState',
        dataField: 'momDocumentState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDocumentState',
    })
    momDocumentState: any;

    @NgField({
        originalDataField: 'MomTotalNumber',
        dataField: 'momTotalNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomTotalNumber',
    })
    momTotalNumber: any;

    @NgField({
        originalDataField: 'MomOutCode',
        dataField: 'momOutCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOutCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOutCode: string;

    @NgField({
        originalDataField: 'MomReturnNumber',
        dataField: 'momReturnNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReturnNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReturnNumber: string;

    @NgField({
        originalDataField: 'MomReportLossesCode',
        dataField: 'momReportLossesCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReportLossesCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReportLossesCode: string;

    @NgField({
        originalDataField: 'MomReportOverflowCode',
        dataField: 'momReportOverflowCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReportOverflowCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReportOverflowCode: string;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNo',
        dataField: 'momPartDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momPartDrawingNo: string;

    @NgList({
        dataField: 'dgmomljcrkmxsyms',
        originalDataField: '',
        type: Modalcontainer0695partreturnhistoryDGMOMLJCRKMXSYMEntity

    })

    dgmomljcrkmxsyms: EntityList<Modalcontainer0695partreturnhistoryDGMOMLJCRKMXSYMEntity>;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Modalcontainer0695partreturnhistoryDGMOMGLLJJCKGLCKXX2b07Entity
    })
    momWarehouseId: Modalcontainer0695partreturnhistoryDGMOMGLLJJCKGLCKXX2b07Entity;
    @NgObject({
        dataField: 'momHandledBy',
        originalDataField: 'MomHandledBy',
        type: Modalcontainer0695partreturnhistoryGspUser361eEntity
    })
    momHandledBy: Modalcontainer0695partreturnhistoryGspUser361eEntity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: Modalcontainer0695partreturnhistoryDGMOMGLCLFSCGLF8aFEntity
    })
    momProductionPlan: Modalcontainer0695partreturnhistoryDGMOMGLCLFSCGLF8aFEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer0695partreturnhistoryAdministrativeInfo3a25Entity
    })
    momCreateEdit: Modalcontainer0695partreturnhistoryAdministrativeInfo3a25Entity;
    @NgObject({
        dataField: 'momTeamId',
        originalDataField: 'MomTeamId',
        type: Modalcontainer0695partreturnhistoryDGMOMGLHQYBZGL2a1dEntity
    })
    momTeamId: Modalcontainer0695partreturnhistoryDGMOMGLHQYBZGL2a1dEntity;
    @NgObject({
        dataField: 'momApplicant',
        originalDataField: 'MomApplicant',
        type: Modalcontainer0695partreturnhistoryGspUserEadfEntity
    })
    momApplicant: Modalcontainer0695partreturnhistoryGspUserEadfEntity;
}