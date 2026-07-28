
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMGJGZJCXXB9c3aEntity } from './dgmomglsymgjgzjcxxb9c3aentity';
import { DGMOMGLLJJCKGLKQXX3e48Entity } from './dgmomglljjckglkqxx3e48entity';
import { DGMOMGLLJJCKGLHWXXD05cEntity } from './dgmomglljjckglhwxxd05centity';
import { DGMOMGLSYMGJGZKCB9f32Entity } from './dgmomglsymgjgzkcb9f32entity';

@NgEntity({
    originalCode: "DGMOMGLSYMGJGZCRKMXB",
    nodeCode: "dgmomglsymgjgzcrkmxbs",
    allowEmpty: true
})
export class DGMOMGLSYMGJGZCRKMXBEntity extends Entity {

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
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomLendReturnNumber',
        dataField: 'momLendReturnNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLendReturnNumber',
    })
    momLendReturnNumber: any;

    @NgField({
        originalDataField: 'MomReturnTime',
        dataField: 'momReturnTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomReturnTime',
        enableTimeZone: true,
    })
    momReturnTime: string;

    @NgField({
        originalDataField: 'MomScrapQuantity',
        dataField: 'momScrapQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomScrapQuantity',
    })
    momScrapQuantity: any;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNotes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momNotes: string;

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

    @NgField({
        originalDataField: 'MomScrapTime',
        dataField: 'momScrapTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomScrapTime',
        enableTimeZone: true,
    })
    momScrapTime: string;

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
        originalDataField: 'MomDistributionStatus',
        dataField: 'momDistributionStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDistributionStatus',
    })
    momDistributionStatus: any;

    @NgField({
        originalDataField: 'MomDistributionNumber',
        dataField: 'momDistributionNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDistributionNumber',
    })
    momDistributionNumber: any;

    @NgField({
        originalDataField: 'MomApplicationReason',
        dataField: 'momApplicationReason',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicationReason',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momApplicationReason: string;

    @NgField({
        originalDataField: 'MomAssignmentGroup',
        dataField: 'momAssignmentGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAssignmentGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momAssignmentGroup: string;

    @NgField({
        originalDataField: 'MomApplicant',
        dataField: 'momApplicant',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momApplicant: string;

    @NgField({
        originalDataField: 'MomReplaceReturnState',
        dataField: 'momReplaceReturnState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReplaceReturnState',
    })
    momReplaceReturnState: any;

    @NgField({
        originalDataField: 'MomReplaceNumber',
        dataField: 'momReplaceNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomReplaceNumber',
    })
    momReplaceNumber: any;

    @NgField({
        originalDataField: 'MomGJKCMXId',
        dataField: 'momGJKCMXId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGJKCMXId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGJKCMXId: string;

    @NgField({
        originalDataField: 'MomActualFFKcMxId',
        dataField: 'momActualFFKcMxId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomActualFFKcMxId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momActualFFKcMxId: string;

    @NgField({
        originalDataField: 'MomBorrowingStatus',
        dataField: 'momBorrowingStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomBorrowingStatus',
    })
    momBorrowingStatus: any;

    @NgObject({
        dataField: 'momToolinaId',
        originalDataField: 'MomToolinaId',
        type: DGMOMGLSYMGJGZJCXXB9c3aEntity
    })
    momToolinaId: DGMOMGLSYMGJGZJCXXB9c3aEntity;
    @NgObject({
        dataField: 'momReservoirAreaId',
        originalDataField: 'MomReservoirAreaId',
        type: DGMOMGLLJJCKGLKQXX3e48Entity
    })
    momReservoirAreaId: DGMOMGLLJJCKGLKQXX3e48Entity;
    @NgObject({
        dataField: 'momGoodSalLocationId',
        originalDataField: 'MomGoodSalLocationId',
        type: DGMOMGLLJJCKGLHWXXD05cEntity
    })
    momGoodSalLocationId: DGMOMGLLJJCKGLHWXXD05cEntity;
    @NgObject({
        dataField: 'momGJKCId',
        originalDataField: 'MomGJKCId',
        type: DGMOMGLSYMGJGZKCB9f32Entity
    })
    momGJKCId: DGMOMGLSYMGJGZKCB9f32Entity;
}