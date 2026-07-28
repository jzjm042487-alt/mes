
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "dispatchOrderId",
    nodeCode: "dispatchOrderId"
})
export class DGMOMGLDispatchOrder14b1Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'dispatchOrderId',
        dataField: 'dispatchOrderId',
        primary: true,
        initValue: '',
    })
    dispatchOrderId: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'dispatchOrderId_ID',
        initValue: '',
    })
    dispatchOrderId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'batchNo',
        dataField: 'dispatchOrderId_batchNo',
        initValue: '',
    })
    dispatchOrderId_batchNo: string;

    @PrimitivePropMeta({
        originalDataField: 'qty',
        dataField: 'dispatchOrderId_qty',
        initValue: 0,
    })
    dispatchOrderId_qty: number;

    @PrimitivePropMeta({
        originalDataField: 'finishedNum',
        dataField: 'dispatchOrderId_finishedNum',
        initValue: 0,
    })
    dispatchOrderId_finishedNum: number;

    @PrimitivePropMeta({
        originalDataField: 'projectName',
        dataField: 'dispatchOrderId_projectName',
        initValue: '',
    })
    dispatchOrderId_projectName: string;

    @PrimitivePropMeta({
        originalDataField: 'jobNumber',
        dataField: 'dispatchOrderId_jobNumber',
        initValue: '',
    })
    dispatchOrderId_jobNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingNumber',
        dataField: 'dispatchOrderId_partsDrawingNumber',
        initValue: '',
    })
    dispatchOrderId_partsDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingName',
        dataField: 'dispatchOrderId_partsDrawingName',
        initValue: '',
    })
    dispatchOrderId_partsDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingNumber',
        dataField: 'dispatchOrderId_componentDrawingNumber',
        initValue: '',
    })
    dispatchOrderId_componentDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingName',
        dataField: 'dispatchOrderId_componentDrawingName',
        initValue: '',
    })
    dispatchOrderId_componentDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'processName',
        dataField: 'dispatchOrderId_processName',
        initValue: '',
    })
    dispatchOrderId_processName: string;

    @PrimitivePropMeta({
        originalDataField: 'processContent',
        dataField: 'dispatchOrderId_processContent',
        initValue: '',
    })
    dispatchOrderId_processContent: string;

    @PrimitivePropMeta({
        originalDataField: 'processNo',
        dataField: 'dispatchOrderId_processNo',
        initValue: '',
    })
    dispatchOrderId_processNo: string;

    @PrimitivePropMeta({
        originalDataField: 'processSerialNumber',
        dataField: 'dispatchOrderId_processSerialNumber',
        initValue: '',
    })
    dispatchOrderId_processSerialNumber: string;

}