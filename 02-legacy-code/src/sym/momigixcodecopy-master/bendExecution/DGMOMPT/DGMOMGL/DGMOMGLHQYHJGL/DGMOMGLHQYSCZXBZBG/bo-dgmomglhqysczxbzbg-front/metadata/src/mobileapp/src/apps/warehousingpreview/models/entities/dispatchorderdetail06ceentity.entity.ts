
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomDispatchOrderDetail",
    nodeCode: "momDispatchOrderDetail"
})
export class DispatchOrderDetail06ceEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomDispatchOrderDetail',
        dataField: 'momDispatchOrderDetail',
        primary: true,
        initValue: '',
    })
    momDispatchOrderDetail: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momDispatchOrderDetail_ID',
        initValue: '',
    })
    momDispatchOrderDetail_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'dispatchOrderId',
        dataField: 'momDispatchOrderDetail_dispatchOrderId',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId: string;

    @PrimitivePropMeta({
        originalDataField: 'planDate',
        dataField: 'momDispatchOrderDetail_planDate',
        initValue: '0001-01-01T00:00:00',
    })
    momDispatchOrderDetail_planDate: string;

    @PrimitivePropMeta({
        originalDataField: 'dispatchNumber',
        dataField: 'momDispatchOrderDetail_dispatchNumber',
        initValue: 0,
    })
    momDispatchOrderDetail_dispatchNumber: number;

    @PrimitivePropMeta({
        originalDataField: 'materialSpecification',
        dataField: 'momDispatchOrderDetail_materialSpecification',
        initValue: '',
    })
    momDispatchOrderDetail_materialSpecification: string;

    @PrimitivePropMeta({
        originalDataField: 'teamId',
        dataField: 'momDispatchOrderDetail_teamId',
        initValue: '',
    })
    momDispatchOrderDetail_teamId: string;

    @PrimitivePropMeta({
        originalDataField: 'planEndDate',
        dataField: 'momDispatchOrderDetail_planEndDate',
        initValue: '0001-01-01T00:00:00',
    })
    momDispatchOrderDetail_planEndDate: string;

    @PrimitivePropMeta({
        originalDataField: 'reportQty',
        dataField: 'momDispatchOrderDetail_reportQty',
        initValue: 0,
    })
    momDispatchOrderDetail_reportQty: number;

    @PrimitivePropMeta({
        originalDataField: 'ID(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_ID',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'batchNo(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_batchNo',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_batchNo: string;

    @PrimitivePropMeta({
        originalDataField: 'jobNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_jobNumber',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_jobNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_componentDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'processName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_processName',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_processName: string;

    @PrimitivePropMeta({
        originalDataField: 'processContent(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_processContent',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_processContent: string;

    @PrimitivePropMeta({
        originalDataField: 'processSerialNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_processSerialNumber',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_processSerialNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'singleManHour(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_singleManHour',
        initValue: 0,
    })
    momDispatchOrderDetail_dispatchOrderId_singleManHour: number;

    @PrimitivePropMeta({
        originalDataField: 'quasiManHour(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_quasiManHour',
        initValue: 0,
    })
    momDispatchOrderDetail_dispatchOrderId_quasiManHour: number;

    @PrimitivePropMeta({
        originalDataField: 'baseTotalManHour(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_baseTotalManHour',
        initValue: 0,
    })
    momDispatchOrderDetail_dispatchOrderId_baseTotalManHour: number;

    @PrimitivePropMeta({
        originalDataField: 'beginDate(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_beginDate',
        initValue: '0001-01-01T00:00:00',
    })
    momDispatchOrderDetail_dispatchOrderId_beginDate: string;

    @PrimitivePropMeta({
        originalDataField: 'endDate(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_endDate',
        initValue: '0001-01-01T00:00:00',
    })
    momDispatchOrderDetail_dispatchOrderId_endDate: string;

    @PrimitivePropMeta({
        originalDataField: 'ID(reporterId)',
        dataField: 'momDispatchOrderDetail_reporterId_ID',
        initValue: '',
    })
    momDispatchOrderDetail_reporterId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomSpecification(materialSpecification)',
        dataField: 'momDispatchOrderDetail_materialSpecification_MomSpecification',
        initValue: '',
    })
    momDispatchOrderDetail_materialSpecification_MomSpecification: string;

    @PrimitivePropMeta({
        originalDataField: 'ID(teamId)',
        dataField: 'momDispatchOrderDetail_teamId_ID',
        initValue: '',
    })
    momDispatchOrderDetail_teamId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomTeamName(teamId)',
        dataField: 'momDispatchOrderDetail_teamId_MomTeamName',
        initValue: '',
    })
    momDispatchOrderDetail_teamId_MomTeamName: string;

    @PrimitivePropMeta({
        originalDataField: 'ID(teamClasses)',
        dataField: 'momDispatchOrderDetail_teamClasses_ID',
        initValue: '',
    })
    momDispatchOrderDetail_teamClasses_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'projectName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_projectName',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_projectName: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_partsDrawingName',
        initValue: '',
    })
    momDispatchOrderDetail_dispatchOrderId_partsDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'qty(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_qty',
        initValue: 0,
    })
    momDispatchOrderDetail_dispatchOrderId_qty: number;

    @PrimitivePropMeta({
        originalDataField: 'finishedNum(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_finishedNum',
        initValue: 0,
    })
    momDispatchOrderDetail_dispatchOrderId_finishedNum: number;

}