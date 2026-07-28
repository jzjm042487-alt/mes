
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';
import { DGMOMHQYBZBGDMXEntity } from './dgmomhqybzbgdmxentity.entity';
import { DispatchOrder239eEntity } from './dispatchorder239eentity.entity';
import { DispatchOrderDetail06ceEntity } from './dispatchorderdetail06ceentity.entity';
import { DgFgmPartTypeCCe2Entity } from './dgfgmparttypecce2entity.entity';
import { ComponentBatchOrder8572Entity } from './componentbatchorder8572entity.entity';
import { DgYjyClassesManage227cEntity } from './dgyjyclassesmanage227centity.entity';
import { DGMOMGLSYMXTSJSBTZ629cEntity } from './dgmomglsymxtsjsbtz629centity.entity';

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
        originalDataField: 'MomCompletedQuantNo',
        dataField: 'momCompletedQuantNo',
        initValue: '',
    })
    momCompletedQuantNo: string;

    @PrimitivePropMeta({
        originalDataField: 'MomEndTime',
        dataField: 'momEndTime',
        initValue: '0001-01-01T00:00:00',
    })
    momEndTime: string;

    @PrimitivePropMeta({
        originalDataField: 'MomTotalHours',
        dataField: 'momTotalHours',
        initValue: 0,
    })
    momTotalHours: number;

    @PrimitivePropMeta({
        originalDataField: 'UUID',
        dataField: 'uuid',
        initValue: '',
    })
    uuid: string;

    @PrimitivePropMeta({
        originalDataField: 'MomPeportingWorker',
        dataField: 'momPeportingWorker',
        initValue: '',
    })
    momPeportingWorker: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        initValue: '',
    })
    momBy1: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        initValue: '',
    })
    momBy2: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        initValue: '',
    })
    momBy3: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        initValue: '',
    })
    momBy4: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        initValue: '',
    })
    momBy5: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        initValue: '',
    })
    momBy6: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        initValue: '',
    })
    momBy7: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        initValue: '',
    })
    momBy8: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        initValue: '',
    })
    momBy9: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        initValue: '',
    })
    momBy10: string;

    @PrimitivePropMeta({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        initValue: '',
    })
    momCreateEdit: string;

    @PrimitivePropMeta({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        initValue: '',
    })
    momlsAbandon: string;

    @PrimitivePropMeta({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        initValue: 0,
    })
    momDataState: number;

    @PrimitivePropMeta({
        originalDataField: 'MomBinBarCode',
        dataField: 'momBinBarCode',
        initValue: '',
    })
    momBinBarCode: string;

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
        dataField: 'momPartID',
        originalDataField: 'MomPartID',
        type: DgFgmPartTypeCCe2Entity
    })
    momPartID: DgFgmPartTypeCCe2Entity;
    @ObjectPropMeta({
        dataField: 'momPartOrder',
        originalDataField: 'MomPartOrder',
        type: ComponentBatchOrder8572Entity
    })
    momPartOrder: ComponentBatchOrder8572Entity;
    @ObjectPropMeta({
        dataField: 'momClassesId',
        originalDataField: 'MomClassesId',
        type: DgYjyClassesManage227cEntity
    })
    momClassesId: DgYjyClassesManage227cEntity;
    @ObjectPropMeta({
        dataField: 'momDeviceId',
        originalDataField: 'MomDeviceId',
        type: DGMOMGLSYMXTSJSBTZ629cEntity
    })
    momDeviceId: DGMOMGLSYMXTSJSBTZ629cEntity;
}