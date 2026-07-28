
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';
import { DGMOMGLDispatchOrder14b1Entity } from './dgmomgldispatchorder14b1entity.entity';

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
        originalDataField: 'ReportingEquipment',
        dataField: 'reportingEquipment',
        initValue: 0,
    })
    reportingEquipment: number;

    @PrimitivePropMeta({
        originalDataField: 'BinBarCode',
        dataField: 'binBarCode',
        initValue: '',
    })
    binBarCode: string;

    @PrimitivePropMeta({
        originalDataField: 'BinBarType',
        dataField: 'binBarType',
        initValue: '',
    })
    binBarType: string;

    @PrimitivePropMeta({
        originalDataField: 'loadingQuantity',
        dataField: 'loadingQuantity',
        initValue: '',
    })
    loadingQuantity: string;

    @PrimitivePropMeta({
        originalDataField: 'ActualReport',
        dataField: 'actualReport',
        initValue: '',
    })
    actualReport: string;

    @PrimitivePropMeta({
        originalDataField: 'productionLineInfo',
        dataField: 'productionLineInfo',
        initValue: '',
    })
    productionLineInfo: string;

    @PrimitivePropMeta({
        originalDataField: 'productionLineName',
        dataField: 'productionLineName',
        initValue: '',
    })
    productionLineName: string;

    @PrimitivePropMeta({
        originalDataField: 'productionLineCode',
        dataField: 'productionLineCode',
        initValue: '',
    })
    productionLineCode: string;

    @PrimitivePropMeta({
        originalDataField: 'executeProcess',
        dataField: 'executeProcess',
        initValue: '',
    })
    executeProcess: string;

    @PrimitivePropMeta({
        originalDataField: 'planEndDate',
        dataField: 'planEndDate',
        initValue: '0001-01-01T00:00:00',
    })
    planEndDate: string;

    @PrimitivePropMeta({
        originalDataField: 'planDate',
        dataField: 'planDate',
        initValue: '0001-01-01T00:00:00',
    })
    planDate: string;

    @PrimitivePropMeta({
        originalDataField: 'dispatchNumber',
        dataField: 'dispatchNumber',
        initValue: 0,
    })
    dispatchNumber: number;

    @PrimitivePropMeta({
        originalDataField: 'reportQty',
        dataField: 'reportQty',
        initValue: 0,
    })
    reportQty: number;

    @PrimitivePropMeta({
        originalDataField: 'reportCode',
        dataField: 'reportCode',
        initValue: '',
    })
    reportCode: string;

    @ObjectPropMeta({
        dataField: 'dispatchOrderId',
        originalDataField: 'dispatchOrderId',
        type: DGMOMGLDispatchOrder14b1Entity
    })
    dispatchOrderId: DGMOMGLDispatchOrder14b1Entity;
}