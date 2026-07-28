
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "bendInfo",
    nodeCode: "bendInfo"
})
export class DGMOMGLLXLLD9232Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'bendInfo',
        dataField: 'bendInfo',
        primary: true,
        initValue: '',
    })
    bendInfo: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'bendInfo_ID',
        initValue: '',
    })
    bendInfo_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'ParentID',
        dataField: 'bendInfo_ParentID',
        initValue: '',
    })
    bendInfo_ParentID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomMaterial',
        dataField: 'bendInfo_MomMaterial',
        initValue: '',
    })
    bendInfo_MomMaterial: string;

    @PrimitivePropMeta({
        originalDataField: 'MomSpecification',
        dataField: 'bendInfo_MomSpecification',
        initValue: '',
    })
    bendInfo_MomSpecification: string;

    @PrimitivePropMeta({
        originalDataField: 'MomComponentDrawingNo',
        dataField: 'bendInfo_MomComponentDrawingNo',
        initValue: '',
    })
    bendInfo_MomComponentDrawingNo: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBendDrawingNo',
        dataField: 'bendInfo_MomBendDrawingNo',
        initValue: '',
    })
    bendInfo_MomBendDrawingNo: string;

    @PrimitivePropMeta({
        originalDataField: 'MomRequiredLength',
        dataField: 'bendInfo_MomRequiredLength',
        initValue: 0,
    })
    bendInfo_MomRequiredLength: number;

    @PrimitivePropMeta({
        originalDataField: 'MomElbowHeadNumber',
        dataField: 'bendInfo_MomElbowHeadNumber',
        initValue: 0,
    })
    bendInfo_MomElbowHeadNumber: number;

    @PrimitivePropMeta({
        originalDataField: 'MomBendingRadius',
        dataField: 'bendInfo_MomBendingRadius',
        initValue: '',
    })
    bendInfo_MomBendingRadius: string;

}