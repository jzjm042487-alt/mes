
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';

@EntityMeta({
    originalCode: "teamId",
    nodeCode: "teamId"
})
export class DGMOMGLHQYBZGL9e98Entity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'teamId',
        dataField: 'teamId',
        primary: true,
        initValue: '',
    })
    teamId: string;

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'teamId_ID',
        initValue: '',
    })
    teamId_ID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomTeamCode',
        dataField: 'teamId_MomTeamCode',
        initValue: '',
    })
    teamId_MomTeamCode: string;

    @PrimitivePropMeta({
        originalDataField: 'MomTeamName',
        dataField: 'teamId_MomTeamName',
        initValue: '',
    })
    teamId_MomTeamName: string;

}