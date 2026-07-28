
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLLJJCKGLCKXX35deEntity } from './dgmomglljjckglckxx35deentity';
import { DGMOMGLCLFSCGL4371Entity } from './dgmomglclfscgl4371entity';
import { DgFgmComponent7f93Entity } from './dgfgmcomponent7f93entity';
import { DGMOMGLLJJCKGLKQXX2da1Entity } from './dgmomglljjckglkqxx2da1entity';
import { DGMOMGLLJJCKGLKQXX65dfEntity } from './dgmomglljjckglkqxx65dfentity';
import { DGMOMGLLJJCKGLHWXX5d14Entity } from './dgmomglljjckglhwxx5d14entity';
import { DGMOMGLLJJCKGLHWXX9950Entity } from './dgmomglljjckglhwxx9950entity';
import { AdministrativeInfoF1c0Entity } from './administrativeinfof1c0entity';
import { GspUser32a9Entity } from './gspuser32a9entity';

@NgEntity({
    originalCode: "DGMOMGLWJLJYKMX",
    nodeCode: "dgmomglwjljykmxs",
    allowEmpty: true
})
export class DGMOMGLWJLJYKMXEntity extends Entity {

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
        originalDataField: 'MomTaskId',
        dataField: 'momTaskId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTaskId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTaskId: string;

    @NgField({
        originalDataField: 'MomBoxNoOut',
        dataField: 'momBoxNoOut',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBoxNoOut',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBoxNoOut: string;

    @NgField({
        originalDataField: 'MomBoxNoIn',
        dataField: 'momBoxNoIn',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBoxNoIn',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBoxNoIn: string;

    @NgField({
        originalDataField: 'MomDataTime',
        dataField: 'momDataTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDataTime',
        enableTimeZone: true,
    })
    momDataTime: string;

    @NgField({
        originalDataField: 'MoveNumber',
        dataField: 'moveNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MoveNumber',
    })
    moveNumber: any;

    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: DGMOMGLLJJCKGLCKXX35deEntity
    })
    momWarehouseId: DGMOMGLLJJCKGLCKXX35deEntity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: DGMOMGLCLFSCGL4371Entity
    })
    momProductionPlan: DGMOMGLCLFSCGL4371Entity;
    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: DgFgmComponent7f93Entity
    })
    momPartList: DgFgmComponent7f93Entity;
    @NgObject({
        dataField: 'momReservoirAreaOut',
        originalDataField: 'MomReservoirAreaOut',
        type: DGMOMGLLJJCKGLKQXX2da1Entity
    })
    momReservoirAreaOut: DGMOMGLLJJCKGLKQXX2da1Entity;
    @NgObject({
        dataField: 'momReservoirAreaIn',
        originalDataField: 'MomReservoirAreaIn',
        type: DGMOMGLLJJCKGLKQXX65dfEntity
    })
    momReservoirAreaIn: DGMOMGLLJJCKGLKQXX65dfEntity;
    @NgObject({
        dataField: 'momGoodsAllocationOut',
        originalDataField: 'MomGoodsAllocationOut',
        type: DGMOMGLLJJCKGLHWXX5d14Entity
    })
    momGoodsAllocationOut: DGMOMGLLJJCKGLHWXX5d14Entity;
    @NgObject({
        dataField: 'momGoodsAllocationIn',
        originalDataField: 'MomGoodsAllocationIn',
        type: DGMOMGLLJJCKGLHWXX9950Entity
    })
    momGoodsAllocationIn: DGMOMGLLJJCKGLHWXX9950Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoF1c0Entity
    })
    momCreateEdit: AdministrativeInfoF1c0Entity;
    @NgObject({
        dataField: 'momHandledBy',
        originalDataField: 'MomHandledBy',
        type: GspUser32a9Entity
    })
    momHandledBy: GspUser32a9Entity;
}