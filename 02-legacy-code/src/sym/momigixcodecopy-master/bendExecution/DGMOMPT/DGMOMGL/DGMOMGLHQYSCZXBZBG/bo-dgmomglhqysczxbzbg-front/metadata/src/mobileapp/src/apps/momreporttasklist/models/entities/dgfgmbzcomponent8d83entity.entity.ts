
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "materialSpecification",
    nodeCode: "materialSpecification"
})
export class DgFgmBzComponent8d83Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'materialSpecification',
        dataField: 'materialSpecification',
        primary: true,
        initValue: '',
    })
    materialSpecification: string;

    @PrimitivePropMeta({
        originalDataField: 'MomSpecification',
        dataField: 'materialSpecification_MomSpecification',
        initValue: '',
    })
    materialSpecification_MomSpecification: string;

}