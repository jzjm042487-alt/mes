
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomPartID",
    nodeCode: "momPartID"
})
export class DgFgmPartTypeCCe2Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomPartID',
        dataField: 'momPartID',
        primary: true,
        initValue: '',
    })
    momPartID: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momPartID_ID',
        initValue: '',
    })
    momPartID_ID: string;

}