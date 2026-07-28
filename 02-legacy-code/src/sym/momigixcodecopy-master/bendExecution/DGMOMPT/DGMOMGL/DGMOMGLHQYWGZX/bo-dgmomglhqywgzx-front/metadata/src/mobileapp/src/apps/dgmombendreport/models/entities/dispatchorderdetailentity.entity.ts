
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';
import { DGMOMGLDispatchOrder14b1Entity } from './dgmomgldispatchorder14b1entity.entity';
import { GspUser383eEntity } from './gspuser383eentity.entity';
import { GspUser25b8Entity } from './gspuser25b8entity.entity';
import { AdministrativeInfoBf60Entity } from './administrativeinfobf60entity.entity';
import { DgFgmBzComponent8d83Entity } from './dgfgmbzcomponent8d83entity.entity';
import { DGMOMGLHQYBZGL9e98Entity } from './dgmomglhqybzgl9e98entity.entity';
import { DgYjyClassesManage27dbEntity } from './dgyjyclassesmanage27dbentity.entity';
import { DgYjylineManagementD09fEntity } from './dgyjylinemanagementd09fentity.entity';
import { DGMOMGLLXLLD8be6Entity } from './dgmomgllxlld8be6entity.entity';

@EntityMeta({
    originalCode: "dispatchOrderDetail",
    nodeCode: "dispatchOrderDetails"
})
export class DispatchOrderDetailEntity extends Entity {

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
        originalDataField: 'reportStatus',
        dataField: 'reportStatus',
        initValue: 'WBG',
    })
    reportStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'dispatchType',
        dataField: 'dispatchType',
        initValue: 'SDPG',
    })
    dispatchType: any;

    @PrimitivePropMeta({
        originalDataField: 'dispatchDate',
        dataField: 'dispatchDate',
        initValue: '0001-01-01T00:00:00',
    })
    dispatchDate: string;

    @PrimitivePropMeta({
        originalDataField: 'reportDate',
        dataField: 'reportDate',
        initValue: '0001-01-01T00:00:00',
    })
    reportDate: string;

    @PrimitivePropMeta({
        originalDataField: 'wasteQty',
        dataField: 'wasteQty',
        initValue: 0,
    })
    wasteQty: number;

    @PrimitivePropMeta({
        originalDataField: 'processRemark',
        dataField: 'processRemark',
        initValue: '',
    })
    processRemark: string;

    @PrimitivePropMeta({
        originalDataField: 'planDate',
        dataField: 'planDate',
        initValue: '0001-01-01T00:00:00',
    })
    planDate: string;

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
        originalDataField: 'dispatchNumber',
        dataField: 'dispatchNumber',
        initValue: 0,
    })
    dispatchNumber: number;

    @PrimitivePropMeta({
        originalDataField: 'RepairQuantity',
        dataField: 'repairQuantity',
        initValue: 0,
    })
    repairQuantity: number;

    @PrimitivePropMeta({
        originalDataField: 'planEndDate',
        dataField: 'planEndDate',
        initValue: '0001-01-01T00:00:00',
    })
    planEndDate: string;

    @PrimitivePropMeta({
        originalDataField: 'weldingTaskId',
        dataField: 'weldingTaskId',
        initValue: '',
    })
    weldingTaskId: string;

    @PrimitivePropMeta({
        originalDataField: 'reportQty',
        dataField: 'reportQty',
        initValue: 0,
    })
    reportQty: number;

    @PrimitivePropMeta({
        originalDataField: 'groupNo',
        dataField: 'groupNo',
        initValue: '',
    })
    groupNo: string;

    @PrimitivePropMeta({
        originalDataField: 'sequenceNo',
        dataField: 'sequenceNo',
        initValue: '',
    })
    sequenceNo: string;

    @PrimitivePropMeta({
        originalDataField: 'cuttingWayId',
        dataField: 'cuttingWayId',
        initValue: '',
    })
    cuttingWayId: string;

    @PrimitivePropMeta({
        originalDataField: 'balanceOrderNumber',
        dataField: 'balanceOrderNumber',
        initValue: '',
    })
    balanceOrderNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'BalanceSequenceNumber',
        dataField: 'balanceSequenceNumber',
        initValue: '',
    })
    balanceSequenceNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'SettleAccountStatus',
        dataField: 'settleAccountStatus',
        initValue: '0',
    })
    settleAccountStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'centralizedLocking',
        dataField: 'centralizedLocking',
        initValue: '1',
    })
    centralizedLocking: any;

    @PrimitivePropMeta({
        originalDataField: 'rawMaterial',
        dataField: 'rawMaterial',
        initValue: '0',
    })
    rawMaterial: any;

    @PrimitivePropMeta({
        originalDataField: 'apsGenerate',
        dataField: 'apsGenerate',
        initValue: '0',
    })
    apsGenerate: any;

    @PrimitivePropMeta({
        originalDataField: 'lineationFinshNum',
        dataField: 'lineationFinshNum',
        initValue: 0,
    })
    lineationFinshNum: number;

    @PrimitivePropMeta({
        originalDataField: 'lineationNum',
        dataField: 'lineationNum',
        initValue: 0,
    })
    lineationNum: number;

    @PrimitivePropMeta({
        originalDataField: 'lineationId',
        dataField: 'lineationId',
        initValue: '',
    })
    lineationId: string;

    @ObjectPropMeta({
        dataField: 'dispatchOrderId',
        originalDataField: 'dispatchOrderId',
        type: DGMOMGLDispatchOrder14b1Entity
    })
    dispatchOrderId: DGMOMGLDispatchOrder14b1Entity;
    @ObjectPropMeta({
        dataField: 'dispatchWorkerId',
        originalDataField: 'dispatchWorkerId',
        type: GspUser383eEntity
    })
    dispatchWorkerId: GspUser383eEntity;
    @ObjectPropMeta({
        dataField: 'reporterId',
        originalDataField: 'reporterId',
        type: GspUser25b8Entity
    })
    reporterId: GspUser25b8Entity;
    @ObjectPropMeta({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoBf60Entity
    })
    momCreateEdit: AdministrativeInfoBf60Entity;
    @ObjectPropMeta({
        dataField: 'materialSpecification',
        originalDataField: 'materialSpecification',
        type: DgFgmBzComponent8d83Entity
    })
    materialSpecification: DgFgmBzComponent8d83Entity;
    @ObjectPropMeta({
        dataField: 'teamId',
        originalDataField: 'teamId',
        type: DGMOMGLHQYBZGL9e98Entity
    })
    teamId: DGMOMGLHQYBZGL9e98Entity;
    @ObjectPropMeta({
        dataField: 'teamClasses',
        originalDataField: 'teamClasses',
        type: DgYjyClassesManage27dbEntity
    })
    teamClasses: DgYjyClassesManage27dbEntity;
    @ObjectPropMeta({
        dataField: 'productionLineId',
        originalDataField: 'productionLineId',
        type: DgYjylineManagementD09fEntity
    })
    productionLineId: DgYjylineManagementD09fEntity;
    @ObjectPropMeta({
        dataField: 'elBowId',
        originalDataField: 'elBowId',
        type: DGMOMGLLXLLD8be6Entity
    })
    elBowId: DGMOMGLLXLLD8be6Entity;
}