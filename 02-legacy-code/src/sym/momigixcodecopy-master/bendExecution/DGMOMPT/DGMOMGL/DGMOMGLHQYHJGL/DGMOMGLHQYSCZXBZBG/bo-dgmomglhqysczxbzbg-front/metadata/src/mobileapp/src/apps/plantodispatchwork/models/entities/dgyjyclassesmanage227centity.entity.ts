
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomClassesId",
    nodeCode: "momClassesId"
})
export class DgYjyClassesManage227cEntity extends Entity {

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

    @PrimitivePropMeta({
        originalDataField: 'MomClassesCode',
        dataField: 'momClassesId_MomClassesCode',
        initValue: '',
    })
    momClassesId_MomClassesCode: string;

    @PrimitivePropMeta({
        originalDataField: 'MomCompanyName(MomCompany)',
        dataField: 'momClassesId_MomCompany_MomCompanyName',
        initValue: '',
    })
    momClassesId_MomCompany_MomCompanyName: string;

}