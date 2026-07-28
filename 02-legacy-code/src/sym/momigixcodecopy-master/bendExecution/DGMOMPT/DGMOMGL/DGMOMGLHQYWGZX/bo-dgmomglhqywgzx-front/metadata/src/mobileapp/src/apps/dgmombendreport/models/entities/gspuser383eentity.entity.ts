
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "dispatchWorkerId",
    nodeCode: "dispatchWorkerId"
})
export class GspUser383eEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'dispatchWorkerId',
        dataField: 'dispatchWorkerId',
        primary: true,
        initValue: '',
    })
    dispatchWorkerId: string;

    @PrimitivePropMeta({
        originalDataField: 'Code',
        dataField: 'dispatchWorkerId_Code',
        initValue: '',
    })
    dispatchWorkerId_Code: string;

    @PrimitivePropMeta({
        originalDataField: 'Name',
        dataField: 'dispatchWorkerId_Name',
        initValue: '',
    })
    dispatchWorkerId_Name: string;

}