
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer6126partouthistoryDGMOMLJCRKMXSYMEntity } from './dgmomljcrkmxsymentity';
import { Modalcontainer6126partouthistoryDGMOMGLLJJCKGLCKXX2b07Entity } from './dgmomglljjckglckxx2b07entity';
import { Modalcontainer6126partouthistoryGspUser7419Entity } from './gspuser7419entity';
import { Modalcontainer6126partouthistoryDGMOMGLCLFSCGLF8aFEntity } from './dgmomglclfscglf8afentity';
import { Modalcontainer6126partouthistoryAdministrativeInfo5b9eEntity } from './administrativeinfo5b9eentity';
import { Modalcontainer6126partouthistoryDGMOMGLHQYBZGL2a1dEntity } from './dgmomglhqybzgl2a1dentity';
import { Modalcontainer6126partouthistoryGspUserEadfEntity } from './gspusereadfentity';

@NgEntity({
    originalCode: "DGMOMLJCRKSYM",
    nodeCode: "dgmomljcrksyms"
})
export class Modalcontainer6126partouthistoryDGMOMLJCRKSYMEntity extends Entity {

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
        type: Modalcontainer6126partouthistoryDGMOMLJCRKMXSYMEntity

    })

    dgmomljcrkmxsyms: EntityList<Modalcontainer6126partouthistoryDGMOMLJCRKMXSYMEntity>;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Modalcontainer6126partouthistoryDGMOMGLLJJCKGLCKXX2b07Entity
    })
    momWarehouseId: Modalcontainer6126partouthistoryDGMOMGLLJJCKGLCKXX2b07Entity;
    @NgObject({
        dataField: 'momHandledBy',
        originalDataField: 'MomHandledBy',
        type: Modalcontainer6126partouthistoryGspUser7419Entity
    })
    momHandledBy: Modalcontainer6126partouthistoryGspUser7419Entity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: Modalcontainer6126partouthistoryDGMOMGLCLFSCGLF8aFEntity
    })
    momProductionPlan: Modalcontainer6126partouthistoryDGMOMGLCLFSCGLF8aFEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer6126partouthistoryAdministrativeInfo5b9eEntity
    })
    momCreateEdit: Modalcontainer6126partouthistoryAdministrativeInfo5b9eEntity;
    @NgObject({
        dataField: 'momTeamId',
        originalDataField: 'MomTeamId',
        type: Modalcontainer6126partouthistoryDGMOMGLHQYBZGL2a1dEntity
    })
    momTeamId: Modalcontainer6126partouthistoryDGMOMGLHQYBZGL2a1dEntity;
    @NgObject({
        dataField: 'momApplicant',
        originalDataField: 'MomApplicant',
        type: Modalcontainer6126partouthistoryGspUserEadfEntity
    })
    momApplicant: Modalcontainer6126partouthistoryGspUserEadfEntity;
}