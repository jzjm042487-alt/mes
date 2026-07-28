
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomProductionLine",
    nodeCode: "momProductionLine"
})
export class DgYjylineManagement6524Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomProductionLine',
        dataField: 'momProductionLine',
        primary: true,
        initValue: '',
    })
    momProductionLine: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momProductionLine_ID',
        initValue: '',
    })
    momProductionLine_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomLineName',
        dataField: 'momProductionLine_MomLineName',
        initValue: '',
    })
    momProductionLine_MomLineName: string;

    @PrimitivePropMeta({
        originalDataField: 'MomLineCode',
        dataField: 'momProductionLine_MomLineCode',
        initValue: '',
    })
    momProductionLine_MomLineCode: string;

}