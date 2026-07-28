
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';
import { DGMOMHQYBZBGDMXEntity } from './dgmomhqybzbgdmxentity.entity';
import { DispatchOrder239eEntity } from './dispatchorder239eentity.entity';
import { DispatchOrderDetail06ceEntity } from './dispatchorderdetail06ceentity.entity';
import { DgYjylineManagement6524Entity } from './dgyjylinemanagement6524entity.entity';

@EntityMeta({
    originalCode: "DGMOMGLSCZXBZBG",
    nodeCode: "dgmomglsczxbzbgs"
})
export class DGMOMGLSCZXBZBGEntity extends Entity {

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
        originalDataField: 'executeProcess',
        dataField: 'executeProcess',
        initValue: '',
    })
    executeProcess: string;

    @PrimitivePropMeta({
        originalDataField: 'ReportingEquipment',
        dataField: 'reportingEquipment',
        initValue: 0,
    })
    reportingEquipment: number;

    @PrimitivePropMeta({
        originalDataField: 'productionLineCode',
        dataField: 'productionLineCode',
        initValue: '',
    })
    productionLineCode: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBinBarCode',
        dataField: 'momBinBarCode',
        initValue: '',
    })
    momBinBarCode: string;

    @PrimitivePropMeta({
        originalDataField: 'MomCompletedQuantNo',
        dataField: 'momCompletedQuantNo',
        initValue: '',
    })
    momCompletedQuantNo: string;

    @PrimitivePropMeta({
        originalDataField: 'UUID',
        dataField: 'uuid',
        initValue: '',
    })
    uuid: string;

    @PrimitivePropMeta({
        originalDataField: 'MomSettlementState',
        dataField: 'momSettlementState',
        initValue: '0',
    })
    momSettlementState: any;

    @PrimitivePropMeta({
        originalDataField: 'MomSynchronizationStatus',
        dataField: 'momSynchronizationStatus',
        initValue: '0',
    })
    momSynchronizationStatus: any;

    @PrimitivePropMeta({
        originalDataField: 'MomFailureReason',
        dataField: 'momFailureReason',
        initValue: '',
    })
    momFailureReason: any;

    @PrimitivePropMeta({
        originalDataField: 'MomPeportingWorker',
        dataField: 'momPeportingWorker',
        initValue: '',
    })
    momPeportingWorker: string;

    @PrimitivePropMeta({
        originalDataField: 'MomEndTime',
        dataField: 'momEndTime',
        initValue: '0001-01-01T00:00:00',
    })
    momEndTime: string;

    @PrimitivePropMeta({
        originalDataField: 'MomReportingEquipment',
        dataField: 'momReportingEquipment',
        initValue: 0,
    })
    momReportingEquipment: number;

    @ListPropMeta({
        dataField: 'dgmomhqybzbgdmxs',
        originalDataField: '',
        type: DGMOMHQYBZBGDMXEntity

    })

    dgmomhqybzbgdmxs: EntityList<DGMOMHQYBZBGDMXEntity>;
    @ObjectPropMeta({
        dataField: 'momDispatchOrder',
        originalDataField: 'MomDispatchOrder',
        type: DispatchOrder239eEntity
    })
    momDispatchOrder: DispatchOrder239eEntity;
    @ObjectPropMeta({
        dataField: 'momDispatchOrderDetail',
        originalDataField: 'MomDispatchOrderDetail',
        type: DispatchOrderDetail06ceEntity
    })
    momDispatchOrderDetail: DispatchOrderDetail06ceEntity;
    @ObjectPropMeta({
        dataField: 'momProductionLine',
        originalDataField: 'MomProductionLine',
        type: DgYjylineManagement6524Entity
    })
    momProductionLine: DgYjylineManagement6524Entity;
}