
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomCreateEdit",
    nodeCode: "dispatchOrderId_MomCreateEdit"
})
export class AdministrativeInfo62e9Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'CreatedBy',
        dataField: 'createdBy',
        initValue: '',
    })
    createdBy: string;

    @PrimitivePropMeta({
        originalDataField: 'CreatedOn',
        dataField: 'createdOn',
        initValue: '0001-01-01T00:00:00',
    })
    createdOn: string;

    @PrimitivePropMeta({
        originalDataField: 'LastChangedBy',
        dataField: 'lastChangedBy',
        initValue: '',
    })
    lastChangedBy: string;

    @PrimitivePropMeta({
        originalDataField: 'LastChangedOn',
        dataField: 'lastChangedOn',
        initValue: '0001-01-01T00:00:00',
    })
    lastChangedOn: string;

}