
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "reporterId",
    nodeCode: "reporterId"
})
export class GspUser25b8Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'reporterId',
        dataField: 'reporterId',
        primary: true,
        initValue: '',
    })
    reporterId: string;

    @PrimitivePropMeta({
        originalDataField: 'Code',
        dataField: 'reporterId_Code',
        initValue: '',
    })
    reporterId_Code: string;

    @PrimitivePropMeta({
        originalDataField: 'Name',
        dataField: 'reporterId_Name',
        initValue: '',
    })
    reporterId_Name: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'reporterId_ID',
        initValue: '',
    })
    reporterId_ID: string;

}