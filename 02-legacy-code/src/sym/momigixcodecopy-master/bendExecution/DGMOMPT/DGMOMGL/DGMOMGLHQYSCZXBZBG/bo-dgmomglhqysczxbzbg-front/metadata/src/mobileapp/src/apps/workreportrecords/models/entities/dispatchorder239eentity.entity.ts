
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomDispatchOrder",
    nodeCode: "momDispatchOrder"
})
export class DispatchOrder239eEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomDispatchOrder',
        dataField: 'momDispatchOrder',
        primary: true,
        initValue: '',
    })
    momDispatchOrder: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momDispatchOrder_ID',
        initValue: '',
    })
    momDispatchOrder_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'qty',
        dataField: 'momDispatchOrder_qty',
        initValue: 0,
    })
    momDispatchOrder_qty: number;

    @PrimitivePropMeta({
        originalDataField: 'finishedNum',
        dataField: 'momDispatchOrder_finishedNum',
        initValue: 0,
    })
    momDispatchOrder_finishedNum: number;

    @PrimitivePropMeta({
        originalDataField: 'projectName',
        dataField: 'momDispatchOrder_projectName',
        initValue: '',
    })
    momDispatchOrder_projectName: string;

    @PrimitivePropMeta({
        originalDataField: 'jobNumber',
        dataField: 'momDispatchOrder_jobNumber',
        initValue: '',
    })
    momDispatchOrder_jobNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingNumber',
        dataField: 'momDispatchOrder_partsDrawingNumber',
        initValue: '',
    })
    momDispatchOrder_partsDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'batchNo',
        dataField: 'momDispatchOrder_batchNo',
        initValue: '',
    })
    momDispatchOrder_batchNo: string;

    @PrimitivePropMeta({
        originalDataField: 'partsDrawingName',
        dataField: 'momDispatchOrder_partsDrawingName',
        initValue: '',
    })
    momDispatchOrder_partsDrawingName: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingNumber',
        dataField: 'momDispatchOrder_componentDrawingNumber',
        initValue: '',
    })
    momDispatchOrder_componentDrawingNumber: string;

    @PrimitivePropMeta({
        originalDataField: 'componentDrawingName',
        dataField: 'momDispatchOrder_componentDrawingName',
        initValue: '',
    })
    momDispatchOrder_componentDrawingName: string;

}