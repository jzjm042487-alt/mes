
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

}