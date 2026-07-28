
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2173gstzwhDgFgmBzComponent4e8fEntity } from './dgfgmbzcomponent4e8fentity';
import { Modalcontainer2173gstzwhAdministrativeInfo3db4Entity } from './administrativeinfo3db4entity';

@NgEntity({
    originalCode: "dispatchOrder",
    nodeCode: "dispatchOrders",
    allowEmpty: true
})
export class Modalcontainer2173gstzwhDispatchOrderEntity extends Entity {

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
        originalDataField: 'partOrderPlanId',
        dataField: 'partOrderPlanId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'partOrderPlanId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    partOrderPlanId: string;

    @NgField({
        originalDataField: 'batchComponentOrderId',
        dataField: 'batchComponentOrderId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'batchComponentOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    batchComponentOrderId: string;

    @NgField({
        originalDataField: 'componentGid',
        dataField: 'componentGid',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'componentGid',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    componentGid: string;

    @NgField({
        originalDataField: 'routingDetailId',
        dataField: 'routingDetailId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'routingDetailId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    routingDetailId: string;

    @NgField({
        originalDataField: 'weldingTaskId',
        dataField: 'weldingTaskId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'weldingTaskId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    weldingTaskId: string;

    @NgField({
        originalDataField: 'wiFileId',
        dataField: 'wiFileId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'wiFileId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    wiFileId: string;

    @NgField({
        originalDataField: 'heatTreatmentId',
        dataField: 'heatTreatmentId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'heatTreatmentId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    heatTreatmentId: string;

    @NgField({
        originalDataField: 'toolingId',
        dataField: 'toolingId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'toolingId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    toolingId: string;

    @NgField({
        originalDataField: 'typeWorkId',
        dataField: 'typeWorkId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'typeWorkId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    typeWorkId: string;

    @NgField({
        originalDataField: 'deviceTypeId',
        dataField: 'deviceTypeId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'deviceTypeId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    deviceTypeId: string;

    @NgField({
        originalDataField: 'qcFormId',
        dataField: 'qcFormId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'qcFormId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    qcFormId: string;

    @NgField({
        originalDataField: 'inspectionStandardsId',
        dataField: 'inspectionStandardsId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'inspectionStandardsId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    inspectionStandardsId: string;

    @NgField({
        originalDataField: 'batchNo',
        dataField: 'batchNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'batchNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    batchNo: string;

    @NgField({
        originalDataField: 'qty',
        dataField: 'qty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'qty',
    })
    qty: any;

    @NgField({
        originalDataField: 'finishedNum',
        dataField: 'finishedNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'finishedNum',
    })
    finishedNum: any;

    @NgField({
        originalDataField: 'wasteQty',
        dataField: 'wasteQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'wasteQty',
    })
    wasteQty: any;

    @NgField({
        originalDataField: 'dispatchType',
        dataField: 'dispatchType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'SDPG',
        path: 'dispatchType',
    })
    dispatchType: any;

    @NgField({
        originalDataField: 'productionStatus',
        dataField: 'productionStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'WKG',
        path: 'productionStatus',
    })
    productionStatus: any;

    @NgField({
        originalDataField: 'balanceStatus',
        dataField: 'balanceStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'YPH',
        path: 'balanceStatus',
    })
    balanceStatus: any;

    @NgField({
        originalDataField: 'projectName',
        dataField: 'projectName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'projectName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    projectName: string;

    @NgField({
        originalDataField: 'jobNumber',
        dataField: 'jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    jobNumber: string;

    @NgField({
        originalDataField: 'partsDrawingNumber',
        dataField: 'partsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'partsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    partsDrawingNumber: string;

    @NgField({
        originalDataField: 'partsDrawingName',
        dataField: 'partsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'partsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    partsDrawingName: string;

    @NgField({
        originalDataField: 'componentDrawingNumber',
        dataField: 'componentDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'componentDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    componentDrawingNumber: string;

    @NgField({
        originalDataField: 'componentDrawingName',
        dataField: 'componentDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'componentDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    componentDrawingName: string;

    @NgField({
        originalDataField: 'processName',
        dataField: 'processName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'processName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    processName: string;

    @NgField({
        originalDataField: 'processContent',
        dataField: 'processContent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'processContent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    processContent: string;

    @NgField({
        originalDataField: 'processNo',
        dataField: 'processNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'processNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    processNo: string;

    @NgField({
        originalDataField: 'processSerialNumber',
        dataField: 'processSerialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'processSerialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [10],
                message: '最大长度为10',
            }
        ]
    })
    processSerialNumber: string;

    @NgField({
        originalDataField: 'singleManHour',
        dataField: 'singleManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'singleManHour',
    })
    singleManHour: any;

    @NgField({
        originalDataField: 'quasiManHour',
        dataField: 'quasiManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'quasiManHour',
    })
    quasiManHour: any;

    @NgField({
        originalDataField: 'baseTotalManHour',
        dataField: 'baseTotalManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'baseTotalManHour',
    })
    baseTotalManHour: any;

    @NgField({
        originalDataField: 'beginDate',
        dataField: 'beginDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'beginDate',
        enableTimeZone: true,
    })
    beginDate: string;

    @NgField({
        originalDataField: 'endDate',
        dataField: 'endDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'endDate',
        enableTimeZone: true,
    })
    endDate: string;

    @NgField({
        originalDataField: 'hasDeleted',
        dataField: 'hasDeleted',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'hasDeleted',
    })
    hasDeleted: any;

    @NgField({
        originalDataField: 'MomWorkshopld',
        dataField: 'momWorkshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopld',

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
    momWorkshopld: string;

    @NgField({
        originalDataField: 'planStatus',
        dataField: 'planStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'N',
        path: 'planStatus',
    })
    planStatus: any;

    @NgField({
        originalDataField: 'teamPlanFinishQty',
        dataField: 'teamPlanFinishQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'teamPlanFinishQty',
    })
    teamPlanFinishQty: any;

    @NgField({
        originalDataField: 'apsCurrentNum',
        dataField: 'apsCurrentNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'apsCurrentNum',
    })
    apsCurrentNum: any;

    @NgField({
        originalDataField: 'SettleAccountStatus',
        dataField: 'settleAccountStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'SettleAccountStatus',
    })
    settleAccountStatus: any;

    @NgField({
        originalDataField: 'checkStatus',
        dataField: 'checkStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'checkStatus',
    })
    checkStatus: any;

    @NgField({
        originalDataField: 'remark',
        dataField: 'remark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'remark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    remark: string;

    @NgField({
        originalDataField: 'reason',
        dataField: 'reason',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'reason',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    reason: string;

    @NgField({
        originalDataField: 'elbowDrawingNumber',
        dataField: 'elbowDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'elbowDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    elbowDrawingNumber: string;

    @NgField({
        originalDataField: 'componentType',
        dataField: 'componentType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'componentType',
    })
    componentType: any;

    @NgField({
        originalDataField: 'elBowId',
        dataField: 'elBowId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'elBowId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    elBowId: string;

    @NgField({
        originalDataField: 'mrl',
        dataField: 'mrl',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'mrl',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    mrl: string;

    @NgField({
        originalDataField: 'wallthick',
        dataField: 'wallthick',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'wallthick',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    wallthick: string;

    @NgField({
        originalDataField: 'diameter',
        dataField: 'diameter',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'diameter',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    diameter: string;

    @NgField({
        originalDataField: 'qcPointType',
        dataField: 'qcPointType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'qcPointType',
    })
    qcPointType: any;

    @NgField({
        originalDataField: 'spotQcTemplateId',
        dataField: 'spotQcTemplateId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'spotQcTemplateId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    spotQcTemplateId: string;

    @NgField({
        originalDataField: 'specialQcTemplateId',
        dataField: 'specialQcTemplateId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'specialQcTemplateId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    specialQcTemplateId: string;

    @NgField({
        originalDataField: 'selfQcTemplateId',
        dataField: 'selfQcTemplateId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'selfQcTemplateId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    selfQcTemplateId: string;

    @NgField({
        originalDataField: 'firstQcTemplateId',
        dataField: 'firstQcTemplateId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'firstQcTemplateId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    firstQcTemplateId: string;

    @NgField({
        originalDataField: 'mutualQcTemplateId',
        dataField: 'mutualQcTemplateId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'mutualQcTemplateId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    mutualQcTemplateId: string;

    @NgField({
        originalDataField: 'xfjk',
        dataField: 'xfjk',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'xfjk',
    })
    xfjk: any;

    @NgField({
        originalDataField: 'momStockDemand',
        dataField: 'momStockDemand',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'momStockDemand',
    })
    momStockDemand: any;

    @NgField({
        originalDataField: 'momTaskGroup',
        dataField: 'momTaskGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'momTaskGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momTaskGroup: string;

    @NgField({
        originalDataField: 'chnumber',
        dataField: 'chnumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'chnumber',
    })
    chnumber: any;

    @NgField({
        originalDataField: 'reportingWorker',
        dataField: 'reportingWorker',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'reportingWorker',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    reportingWorker: string;

    @NgField({
        originalDataField: 'qualityInspectors',
        dataField: 'qualityInspectors',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'qualityInspectors',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    qualityInspectors: string;

    @NgField({
        originalDataField: 'MomCodeNumber',
        dataField: 'momCodeNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCodeNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCodeNumber: string;

    @NgField({
        originalDataField: 'MomActualHour',
        dataField: 'momActualHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomActualHour',
    })
    momActualHour: any;

    @NgField({
        originalDataField: 'Mombhbzmx',
        dataField: 'mombhbzmx',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Mombhbzmx',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mombhbzmx: string;

    @NgObject({
        dataField: 'materialId',
        originalDataField: 'materialId',
        type: Modalcontainer2173gstzwhDgFgmBzComponent4e8fEntity
    })
    materialId: Modalcontainer2173gstzwhDgFgmBzComponent4e8fEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer2173gstzwhAdministrativeInfo3db4Entity
    })
    momCreateEdit: Modalcontainer2173gstzwhAdministrativeInfo3db4Entity;
}