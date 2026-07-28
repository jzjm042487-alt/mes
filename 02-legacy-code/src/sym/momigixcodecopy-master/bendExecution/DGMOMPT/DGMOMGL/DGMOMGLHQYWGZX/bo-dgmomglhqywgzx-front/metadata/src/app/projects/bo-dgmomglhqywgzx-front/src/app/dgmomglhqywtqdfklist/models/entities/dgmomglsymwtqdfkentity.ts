
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoEcc7Entity } from './administrativeinfoecc7entity';

@NgEntity({
    originalCode: "DGMOMGLSYMWTQDFK",
    nodeCode: "dgmomglsymwtqdfks",
    allowEmpty: true
})
export class DGMOMGLSYMWTQDFKEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomProblemNumber',
        dataField: 'momProblemNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProblemNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProblemNumber: string;

    @NgField({
        originalDataField: 'MomPartNumber',
        dataField: 'momPartNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartNumber: string;

    @NgField({
        originalDataField: 'MomQuestion',
        dataField: 'momQuestion',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomQuestion',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momQuestion: string;

    @NgField({
        originalDataField: 'MomDescription',
        dataField: 'momDescription',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDescription',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momDescription: string;

    @NgField({
        originalDataField: 'SuggestedHandMethod',
        dataField: 'suggestedHandMethod',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'SuggestedHandMethod',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    suggestedHandMethod: string;

    @NgField({
        originalDataField: 'ProposeWorkshopId',
        dataField: 'proposeWorkshopId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProposeWorkshopId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    proposeWorkshopId: string;

    @NgField({
        originalDataField: 'ProposeWorkshop',
        dataField: 'proposeWorkshop',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProposeWorkshop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    proposeWorkshop: string;

    @NgField({
        originalDataField: 'ProposerId',
        dataField: 'proposerId',
        originalDataFieldType: 'String',
        defaultValue: '{"expr":"defaultfunction.getsessionvalue(\"userid\")","sexpr":""}',
        initValue: '',
        path: 'ProposerId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    proposerId: string;

    @NgField({
        originalDataField: 'Proposer',
        dataField: 'proposer',
        originalDataFieldType: 'String',
        defaultValue: '{"expr":"defaultfunction.getsessionvalue(\"username\")","sexpr":""}',
        initValue: '',
        path: 'Proposer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    proposer: string;

    @NgField({
        originalDataField: 'ProposeTime',
        dataField: 'proposeTime',
        originalDataFieldType: 'DateTime',
        defaultValue: '{"expr":"defaultfunction.getdatetimenow()","sexpr":""}',
        initValue: '0001-01-01T00:00:00',
        path: 'ProposeTime',
        enableTimeZone: true,
    })
    proposeTime: string;

    @NgField({
        originalDataField: 'ProcessingStatus',
        dataField: 'processingStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'ProcessingStatus',
    })
    processingStatus: any;

    @NgField({
        originalDataField: 'SynStatus',
        dataField: 'synStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'SynStatus',
    })
    synStatus: any;

    @NgField({
        originalDataField: 'Designers',
        dataField: 'designers',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Designers',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    designers: string;

    @NgField({
        originalDataField: 'DesignDate',
        dataField: 'designDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'DesignDate',
        enableTimeZone: true,
    })
    designDate: string;

    @NgField({
        originalDataField: 'ProcessingTime',
        dataField: 'processingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'ProcessingTime',
        enableTimeZone: true,
    })
    processingTime: string;

    @NgField({
        originalDataField: 'HandlingSuggestions',
        dataField: 'handlingSuggestions',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'HandlingSuggestions',
    })
    handlingSuggestions: any;

    @NgField({
        originalDataField: 'HandlingNotes',
        dataField: 'handlingNotes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'HandlingNotes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    handlingNotes: string;

    @NgField({
        originalDataField: 'FailureReason',
        dataField: 'failureReason',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'FailureReason',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    failureReason: string;

    @NgField({
        originalDataField: 'ProcessingResults',
        dataField: 'processingResults',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessingResults',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    processingResults: string;

    @NgField({
        originalDataField: 'ChangeOrderNumber',
        dataField: 'changeOrderNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ChangeOrderNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    changeOrderNumber: string;

    @NgField({
        originalDataField: 'PartName',
        dataField: 'partName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    partName: string;

    @NgField({
        originalDataField: 'Department',
        dataField: 'department',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Department',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    department: string;

    @NgField({
        originalDataField: 'PersonResponsible',
        dataField: 'personResponsible',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PersonResponsible',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    personResponsible: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoEcc7Entity
    })
    momCreateEdit: AdministrativeInfoEcc7Entity;
}