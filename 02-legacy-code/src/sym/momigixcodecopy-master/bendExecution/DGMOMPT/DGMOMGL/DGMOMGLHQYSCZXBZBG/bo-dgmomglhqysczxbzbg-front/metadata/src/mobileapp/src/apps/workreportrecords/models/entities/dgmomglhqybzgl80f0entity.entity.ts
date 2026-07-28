
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "MomTeamGroup",
    nodeCode: "momTeamGroup"
})
export class DGMOMGLHQYBZGL80f0Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'MomTeamGroup',
        dataField: 'momTeamGroup',
        primary: true,
        initValue: '',
    })
    momTeamGroup: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'momTeamGroup_ID',
        initValue: '',
    })
    momTeamGroup_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomTeamName',
        dataField: 'momTeamGroup_MomTeamName',
        initValue: '',
    })
    momTeamGroup_MomTeamName: string;

}