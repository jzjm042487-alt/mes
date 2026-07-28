
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';
import { DgFgmBzComponent48acEntity } from './dgfgmbzcomponent48acentity.entity';
import { AdministrativeInfo8d3eEntity } from './administrativeinfo8d3eentity.entity';

@EntityMeta({
    originalCode: "dispatchOrder",
    nodeCode: "dispatchOrders"
})
export class DispatchOrderEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        initValue: '',
    })
    id: string;

    @PrimitivePropMeta({
        originalDataField: 'Version',
        dataField: 'version',
        initValue: '0001-01-01T00:00:00',
    })
    version: string;

    @PrimitivePropMeta({
        originalDataField: 'partOrderPlanId',
        dataField: 'partOrderPlanId',
        initValue: '',
    })
    partOrderPlanId: string;

    @PrimitivePropMeta({
        originalDataField: 'batchComponentOrderId',
        dataField: 'batchComponentOrderId',
        initValue: '',
    })
    batchComponentOrderId: string;

    @PrimitivePropMeta({
        originalDataField: 'componentGid',
        dataField: 'componentGid',
        initValue: '',
    })
    componentGid: string;

    @PrimitivePropMeta({
        originalDataField: 'routingDetailId',
        dataField: 'routingDetailId',
        initValue: '',
    })
    routingDetailId: string;

    @PrimitivePropMeta({
        originalDataField: 'weldingTaskId',
        dataField: 'weldingTaskId',
        initValue: '',
    })
    weldingTaskId: string;

    @PrimitivePropMeta({
        originalDataField: 'wiFileId',
        dataField: 'wiFileId',
        initValue: '',
    })
    wiFileId: string;

    @PrimitivePropMeta({
        originalDataField: 'heatTreatmentId',
        dataField: 'heatTreatmentId',
        initValue: '',
    })
    heatTreatmentId: string;

    @PrimitivePropMeta({
        originalDataField: 'toolingId',
        dataField: 'toolingId',
        initValue: '',
    })
    toolingId: string;

    @PrimitivePropMeta({
        originalDataField: 'typeWorkId',
        dataField: 'typeWorkId',
        initValue: '',
    })
    typeWorkId: string;

    @PrimitivePropMeta({
        originalDataField: 'deviceTypeId',
        dataField: 'deviceTypeId',
        initValue: '',
    })
    deviceTypeId: string;

    @PrimitivePropMeta({
        originalDataField: 'qcFormId',
        dataField: 'qcFormId',
        initValue: '',
    })
    qcFormId: string;

    @PrimitivePropMeta({
        originalDataField: 'inspectionStandardsId',
        dataField: 'inspectionStandardsId',
        initValue: '',
    })
    inspectionStandardsId: string;

    @PrimitivePropMeta({
        originalDataField: 'batchNo',
        dataField: 'batchNo',
        initValue: '',
    })
    batchNo: string;

    @PrimitivePropMeta({
        originalDataField: 'qty',
        dataField: 'qty',
        initValue: 0,
    })
    qty: number;

    @PrimitivePropMeta({
        originalDataField: 'finishedNum',
        dataField: 'finishedNum',
        initValue: 0,
    })
    finishedNum: number;

    @PrimitivePropMeta({
        originalDataField: 'wasteQty',
        dataField: 'wasteQty',
        initValue: 0,
    })
    wasteQty: number;

    @PrimitivePropMeta({
        originalDataField: 'dispatchType',
        dataField: 'dispatchType',
        initValue: 'SDPG',
    })
    dispatchType: any;

    @PrimitivePropMeta({
        originalDataField: 'productionStatus',
        dataField: 'productionStatus',
        initValue: 'WKG',
    })
    productionStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'balanceStatus',
        dataField: 'balanceStatus',
        initValue: 'YPH',
    })
    balanceStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'projectName',
        dataField: 'projectName',
        initValue: '',
    })
    projectName: string;

    @PrimitivePropMeta({
        originalDataField: 'jobNumber',
        dataField: 'jobNumber',
        initValue: '',
    })
    jobNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingNumber',
        dataField: 'partsDrawingNumber',
        initValue: '',
    })
    partsDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingName',
        dataField: 'partsDrawingName',
        initValue: '',
    })
    partsDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingNumber',
        dataField: 'componentDrawingNumber',
        initValue: '',
    })
    componentDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingName',
        dataField: 'componentDrawingName',
        initValue: '',
    })
    componentDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'processName',
        dataField: 'processName',
        initValue: '',
    })
    processName: string;

    @PrimitivePropMeta({
        originalDataField: 'processContent',
        dataField: 'processContent',
        initValue: '',
    })
    processContent: string;

    @PrimitivePropMeta({
        originalDataField: 'processNo',
        dataField: 'processNo',
        initValue: '',
    })
    processNo: string;

    @PrimitivePropMeta({
        originalDataField: 'processSerialNumber',
        dataField: 'processSerialNumber',
        initValue: '',
    })
    processSerialNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'singleManHour',
        dataField: 'singleManHour',
        initValue: 0,
    })
    singleManHour: number;

    @PrimitivePropMeta({
        originalDataField: 'quasiManHour',
        dataField: 'quasiManHour',
        initValue: 0,
    })
    quasiManHour: number;

    @PrimitivePropMeta({
        originalDataField: 'baseTotalManHour',
        dataField: 'baseTotalManHour',
        initValue: 0,
    })
    baseTotalManHour: number;

    @PrimitivePropMeta({
        originalDataField: 'beginDate',
        dataField: 'beginDate',
        initValue: '0001-01-01T00:00:00',
    })
    beginDate: string;

    @PrimitivePropMeta({
        originalDataField: 'endDate',
        dataField: 'endDate',
        initValue: '0001-01-01T00:00:00',
    })
    endDate: string;

    @PrimitivePropMeta({
        originalDataField: 'hasDeleted',
        dataField: 'hasDeleted',
        initValue: false,
    })
    hasDeleted: boolean;

    @PrimitivePropMeta({
        originalDataField: 'MomWorkshopld',
        dataField: 'momWorkshopld',
        initValue: '',
    })
    momWorkshopld: string;

    @PrimitivePropMeta({
        originalDataField: 'planStatus',
        dataField: 'planStatus',
        initValue: 'N',
    })
    planStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'teamPlanFinishQty',
        dataField: 'teamPlanFinishQty',
        initValue: 0,
    })
    teamPlanFinishQty: number;

    @PrimitivePropMeta({
        originalDataField: 'apsCurrentNum',
        dataField: 'apsCurrentNum',
        initValue: 0,
    })
    apsCurrentNum: number;

    @PrimitivePropMeta({
        originalDataField: 'SettleAccountStatus',
        dataField: 'settleAccountStatus',
        initValue: '0',
    })
    settleAccountStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'checkStatus',
        dataField: 'checkStatus',
        initValue: '0',
    })
    checkStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'remark',
        dataField: 'remark',
        initValue: '',
    })
    remark: string;

    @PrimitivePropMeta({
        originalDataField: 'reason',
        dataField: 'reason',
        initValue: '',
    })
    reason: string;

    @PrimitivePropMeta({
        originalDataField: 'elbowDrawingNumber',
        dataField: 'elbowDrawingNumber',
        initValue: '',
    })
    elbowDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'elBowId',
        dataField: 'elBowId',
        initValue: '',
    })
    elBowId: string;

    @ObjectPropMeta({
        dataField: 'materialId',
        originalDataField: 'materialId',
        type: DgFgmBzComponent48acEntity
    })
    materialId: DgFgmBzComponent48acEntity;
    @ObjectPropMeta({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo8d3eEntity
    })
    momCreateEdit: AdministrativeInfo8d3eEntity;
}