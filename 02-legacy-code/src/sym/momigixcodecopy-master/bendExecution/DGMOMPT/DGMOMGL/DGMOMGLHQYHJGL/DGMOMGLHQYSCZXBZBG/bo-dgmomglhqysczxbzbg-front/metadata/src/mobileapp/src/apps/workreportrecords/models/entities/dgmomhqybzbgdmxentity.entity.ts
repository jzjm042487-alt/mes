
import { Entity, EntityList, PrimitivePropMeta, ObjectPropMeta, ListPropMeta, DynamicPropMeta, EntityMeta } from '@farris/mobile-devkit';
import { DGMOMGLHQYBZGL80f0Entity } from './dgmomglhqybzgl80f0entity.entity';
import { GspUser9ea9Entity } from './gspuser9ea9entity.entity';

@EntityMeta({
    originalCode: "DGMOMHQYBZBGDMX",
    nodeCode: "dgmomhqybzbgdmxs"
})
export class DGMOMHQYBZBGDMXEntity extends Entity {

    @PrimitivePropMeta({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        initValue: '',
    })
    id: string;

    @PrimitivePropMeta({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        initValue: '',
    })
    parentID: string;

    @PrimitivePropMeta({
        originalDataField: 'MomIsThisTeam',
        dataField: 'momIsThisTeam',
        initValue: '0',
    })
    momIsThisTeam: any;

    @PrimitivePropMeta({
        originalDataField: 'MomCompletedQuantNo',
        dataField: 'momCompletedQuantNo',
        initValue: '',
    })
    momCompletedQuantNo: string;

    @PrimitivePropMeta({
        originalDataField: 'MomUserName',
        dataField: 'momUserName',
        initValue: '',
    })
    momUserName: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        initValue: '',
    })
    momBy1: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        initValue: '',
    })
    momBy2: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        initValue: '',
    })
    momBy3: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        initValue: '',
    })
    momBy4: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        initValue: '',
    })
    momBy5: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        initValue: '',
    })
    momBy6: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        initValue: '',
    })
    momBy7: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        initValue: '',
    })
    momBy8: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        initValue: '',
    })
    momBy9: string;

    @PrimitivePropMeta({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        initValue: '',
    })
    momBy10: string;

    @PrimitivePropMeta({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        initValue: '',
    })
    momCreateEdit: string;

    @PrimitivePropMeta({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        initValue: '',
    })
    momlsAbandon: string;

    @PrimitivePropMeta({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        initValue: 0,
    })
    momDataState: number;

    @ObjectPropMeta({
        dataField: 'momTeamGroup',
        originalDataField: 'MomTeamGroup',
        type: DGMOMGLHQYBZGL80f0Entity
    })
    momTeamGroup: DGMOMGLHQYBZGL80f0Entity;
    @ObjectPropMeta({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: GspUser9ea9Entity
    })
    momEmployeeId: GspUser9ea9Entity;
}