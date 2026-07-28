
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomPartOrder",
    nodeCode: "momPartOrder"
})
export class ComponentBatchOrder8572Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomPartOrder',
        dataField: 'momPartOrder',
        primary: true,
        initValue: '',
    })
    momPartOrder: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momPartOrder_ID',
        initValue: '',
    })
    momPartOrder_ID: string;

}