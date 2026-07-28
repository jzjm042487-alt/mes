
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLLJJCKGLCKXX6bceEntity } from './dgmomglljjckglckxx6bceentity';
import { DGMOMGLCLFSCGLA8c9Entity } from './dgmomglclfscgla8c9entity';
import { DGMOMGLCLFSCGL6967Entity } from './dgmomglclfscgl6967entity';
import { DGMOMGLSYMLJCRKBB8273Entity } from './dgmomglsymljcrkbb8273entity';
import { DGMOMGLSYMLJCRKBBD2e9Entity } from './dgmomglsymljcrkbbd2e9entity';
import { DgFgmComponentF227Entity } from './dgfgmcomponentf227entity';
import { AdministrativeInfo4dd4Entity } from './administrativeinfo4dd4entity';
import { GspUser9b8cEntity } from './gspuser9b8centity';
import { GspUserAd1AEntity } from './gspuserad1aentity';
import { DGMOMGLHQYBZGLAb2eEntity } from './dgmomglhqybzglab2eentity';

@NgEntity({
    originalCode: "LJJYHHJL",
    nodeCode: "ljjyhhjls",
    allowEmpty: true
})
export class LJJYHHJLEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomWarehouseName',
        dataField: 'momWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWarehouseName: string;

    @NgField({
        originalDataField: 'MomJCJobNumber',
        dataField: 'momJCJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJCJobNumber: string;

    @NgField({
        originalDataField: 'MomJRJobNumber',
        dataField: 'momJRJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJRJobNumber: string;

    @NgField({
        originalDataField: 'MomJCPartNo',
        dataField: 'momJCPartNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJCPartNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJCPartNo: string;

    @NgField({
        originalDataField: 'MomJRPartNo',
        dataField: 'momJRPartNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJRPartNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJRPartNo: string;

    @NgField({
        originalDataField: 'MomJCNumber',
        dataField: 'momJCNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomJCNumber',
    })
    momJCNumber: any;

    @NgField({
        originalDataField: 'MomJRNumber',
        dataField: 'momJRNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomJRNumber',
    })
    momJRNumber: any;

    @NgField({
        originalDataField: 'MomJLStatus',
        dataField: 'momJLStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomJLStatus',
    })
    momJLStatus: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomJCTime',
        dataField: 'momJCTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomJCTime',
        enableTimeZone: true,
    })
    momJCTime: string;

    @NgField({
        originalDataField: 'MomHHTime',
        dataField: 'momHHTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomHHTime',
        enableTimeZone: true,
    })
    momHHTime: string;

    @NgField({
        originalDataField: 'MomNotNumber',
        dataField: 'momNotNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNotNumber',
    })
    momNotNumber: any;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomReturnNumber',
        dataField: 'momReturnNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomReturnNumber',
    })
    momReturnNumber: any;

    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: DGMOMGLLJJCKGLCKXX6bceEntity
    })
    momWarehouseId: DGMOMGLLJJCKGLCKXX6bceEntity;
    @NgObject({
        dataField: 'momJCProductionPlanID',
        originalDataField: 'MomJCProductionPlanID',
        type: DGMOMGLCLFSCGLA8c9Entity
    })
    momJCProductionPlanID: DGMOMGLCLFSCGLA8c9Entity;
    @NgObject({
        dataField: 'momJRProductionPlanID',
        originalDataField: 'MomJRProductionPlanID',
        type: DGMOMGLCLFSCGL6967Entity
    })
    momJRProductionPlanID: DGMOMGLCLFSCGL6967Entity;
    @NgObject({
        dataField: 'momOldBBID',
        originalDataField: 'MomOldBBID',
        type: DGMOMGLSYMLJCRKBB8273Entity
    })
    momOldBBID: DGMOMGLSYMLJCRKBB8273Entity;
    @NgObject({
        dataField: 'momNewBBID',
        originalDataField: 'MomNewBBID',
        type: DGMOMGLSYMLJCRKBBD2e9Entity
    })
    momNewBBID: DGMOMGLSYMLJCRKBBD2e9Entity;
    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: DgFgmComponentF227Entity
    })
    momPartList: DgFgmComponentF227Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo4dd4Entity
    })
    momCreateEdit: AdministrativeInfo4dd4Entity;
    @NgObject({
        dataField: 'momHandledBy',
        originalDataField: 'MomHandledBy',
        type: GspUser9b8cEntity
    })
    momHandledBy: GspUser9b8cEntity;
    @NgObject({
        dataField: 'momRecipient',
        originalDataField: 'MomRecipient',
        type: GspUserAd1AEntity
    })
    momRecipient: GspUserAd1AEntity;
    @NgObject({
        dataField: 'momTeamId',
        originalDataField: 'MomTeamId',
        type: DGMOMGLHQYBZGLAb2eEntity
    })
    momTeamId: DGMOMGLHQYBZGLAb2eEntity;
}