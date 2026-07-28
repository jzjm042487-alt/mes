
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "teamClasses",
    nodeCode: "teamClasses"
})
export class DgYjyClassesManage27dbEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'teamClasses',
        dataField: 'teamClasses',
        primary: true,
        initValue: '',
    })
    teamClasses: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'teamClasses_ID',
        initValue: '',
    })
    teamClasses_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomClassesCode',
        dataField: 'teamClasses_MomClassesCode',
        initValue: '',
    })
    teamClasses_MomClassesCode: string;

    @PrimitivePropMeta({
        originalDataField: 'MomClassesName',
        dataField: 'teamClasses_MomClassesName',
        initValue: '',
    })
    teamClasses_MomClassesName: string;

}