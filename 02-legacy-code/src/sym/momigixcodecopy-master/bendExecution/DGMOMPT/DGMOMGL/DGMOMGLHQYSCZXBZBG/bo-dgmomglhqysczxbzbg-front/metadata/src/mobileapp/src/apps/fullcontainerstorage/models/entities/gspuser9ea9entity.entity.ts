
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomEmployeeId",
    nodeCode: "momEmployeeId"
})
export class GspUser9ea9Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomEmployeeId',
        dataField: 'momEmployeeId',
        primary: true,
        initValue: '',
    })
    momEmployeeId: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momEmployeeId_ID',
        initValue: '',
    })
    momEmployeeId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'Name',
        dataField: 'momEmployeeId_Name',
        initValue: '',
    })
    momEmployeeId_Name: string;

}