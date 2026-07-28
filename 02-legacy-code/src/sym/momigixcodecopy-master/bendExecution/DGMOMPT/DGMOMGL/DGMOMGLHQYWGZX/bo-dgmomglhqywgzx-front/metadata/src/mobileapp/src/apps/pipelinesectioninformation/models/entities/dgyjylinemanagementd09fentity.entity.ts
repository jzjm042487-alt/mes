
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "productionLineId",
    nodeCode: "productionLineId"
})
export class DgYjylineManagementD09fEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'productionLineId',
        dataField: 'productionLineId',
        primary: true,
        initValue: '',
    })
    productionLineId: string;

    @PrimitivePropMeta({
        originalDataField: 'MomLineCode',
        dataField: 'productionLineId_MomLineCode',
        initValue: '',
    })
    productionLineId_MomLineCode: string;

    @PrimitivePropMeta({
        originalDataField: 'MomLineName',
        dataField: 'productionLineId_MomLineName',
        initValue: '',
    })
    productionLineId_MomLineName: string;

}