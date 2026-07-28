
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "QTRKVO",
    nodeCode: "qtrkvos",
    allowEmpty: true
})
export class QTRKVOEntity extends Entity {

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
        originalDataField: 'MomDocumentCode',
        dataField: 'momDocumentCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDocumentCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    momDocumentCode: string;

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
        originalDataField: 'MomWarehouse',
        dataField: 'momWarehouse',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouse',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWarehouse: string;

    @NgField({
        originalDataField: 'MomDocumentStatus',
        dataField: 'momDocumentStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'ccg',
        path: 'MomDocumentStatus',
    })
    momDocumentStatus: any;

    @NgField({
        originalDataField: 'MomDocumentType',
        dataField: 'momDocumentType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'slrk',
        path: 'MomDocumentType',
    })
    momDocumentType: any;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'momTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momTeamName: string;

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
        originalDataField: 'MomMaterialName',
        dataField: 'momMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialName: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialCode: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMark: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momSpecifications: string;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momUnit: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInspectionCode: string;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomPeriodValidity',
        enableTimeZone: true,
    })
    momPeriodValidity: string;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomIsSpecialUse',
        dataField: 'momIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'not',
        path: 'MomIsSpecialUse',
    })
    momIsSpecialUse: any;

    @NgField({
        originalDataField: 'ChildID',
        dataField: 'childID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ChildID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    childID: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNotes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momNotes: string;

    @NgField({
        originalDataField: 'kcMxId',
        dataField: 'kcMxId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'kcMxId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    kcMxId: string;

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
        originalDataField: 'MomBakingCount',
        dataField: 'momBakingCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBakingCount',
    })
    momBakingCount: any;

}