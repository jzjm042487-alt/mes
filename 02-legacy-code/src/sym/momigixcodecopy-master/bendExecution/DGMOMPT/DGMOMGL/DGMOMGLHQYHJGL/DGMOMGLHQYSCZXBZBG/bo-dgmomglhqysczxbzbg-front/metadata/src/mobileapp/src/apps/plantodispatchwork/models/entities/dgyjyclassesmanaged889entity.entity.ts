
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomClassesId",
    nodeCode: "momClassesId"
})
export class DgYjyClassesManageD889Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomClassesId',
        dataField: 'momClassesId',
        primary: true,
        initValue: '',
    })
    momClassesId: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momClassesId_ID',
        initValue: '',
    })
    momClassesId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomClassesName',
        dataField: 'momClassesId_MomClassesName',
        initValue: '',
    })
    momClassesId_MomClassesName: string;

}