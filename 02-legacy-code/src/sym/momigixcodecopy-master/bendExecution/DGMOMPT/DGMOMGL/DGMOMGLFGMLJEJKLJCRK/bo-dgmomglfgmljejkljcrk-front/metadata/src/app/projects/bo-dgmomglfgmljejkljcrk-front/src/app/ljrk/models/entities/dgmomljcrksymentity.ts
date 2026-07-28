
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMLJCRKMXSYMEntity } from './dgmomljcrkmxsymentity';
import { DGMOMGLLJJCKGLCKXX2b07Entity } from './dgmomglljjckglckxx2b07entity';
import { GspUser361eEntity } from './gspuser361eentity';
import { DGMOMGLCLFSCGLF8aFEntity } from './dgmomglclfscglf8afentity';
import { AdministrativeInfoD0c7Entity } from './administrativeinfod0c7entity';
import { DGMOMGLHQYBZGL2a1dEntity } from './dgmomglhqybzgl2a1dentity';
import { GspUserEadfEntity } from './gspusereadfentity';

@NgEntity({
    originalCode: "DGMOMLJCRKSYM",
    nodeCode: "dgmomljcrksyms",
    allowEmpty: true
})
export class DGMOMLJCRKSYMEntity extends Entity {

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
        type: DGMOMLJCRKMXSYMEntity

    })

    dgmomljcrkmxsyms: EntityList<DGMOMLJCRKMXSYMEntity>;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: DGMOMGLLJJCKGLCKXX2b07Entity
    })
    momWarehouseId: DGMOMGLLJJCKGLCKXX2b07Entity;
    @NgObject({
        dataField: 'momHandledBy',
        originalDataField: 'MomHandledBy',
        type: GspUser361eEntity
    })
    momHandledBy: GspUser361eEntity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: DGMOMGLCLFSCGLF8aFEntity
    })
    momProductionPlan: DGMOMGLCLFSCGLF8aFEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoD0c7Entity
    })
    momCreateEdit: AdministrativeInfoD0c7Entity;
    @NgObject({
        dataField: 'momTeamId',
        originalDataField: 'MomTeamId',
        type: DGMOMGLHQYBZGL2a1dEntity
    })
    momTeamId: DGMOMGLHQYBZGL2a1dEntity;
    @NgObject({
        dataField: 'momApplicant',
        originalDataField: 'MomApplicant',
        type: GspUserEadfEntity
    })
    momApplicant: GspUserEadfEntity;
}