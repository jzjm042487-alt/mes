
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer5640movestorewhDGMOMGLLJJCKGLCKXX35deEntity } from './dgmomglljjckglckxx35deentity';
import { Modalcontainer5640movestorewhDGMOMGLCLFSCGL4371Entity } from './dgmomglclfscgl4371entity';
import { Modalcontainer5640movestorewhDgFgmComponent7f93Entity } from './dgfgmcomponent7f93entity';
import { Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX2da1Entity } from './dgmomglljjckglkqxx2da1entity';
import { Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX65dfEntity } from './dgmomglljjckglkqxx65dfentity';
import { Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX5d14Entity } from './dgmomglljjckglhwxx5d14entity';
import { Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX9950Entity } from './dgmomglljjckglhwxx9950entity';
import { Modalcontainer5640movestorewhAdministrativeInfo28e2Entity } from './administrativeinfo28e2entity';
import { Modalcontainer5640movestorewhGspUser32a9Entity } from './gspuser32a9entity';

@NgEntity({
    originalCode: "DGMOMGLWJLJYKMX",
    nodeCode: "dgmomglwjljykmxs"
})
export class Modalcontainer5640movestorewhDGMOMGLWJLJYKMXEntity extends Entity {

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
        type: Modalcontainer5640movestorewhDGMOMGLLJJCKGLCKXX35deEntity
    })
    momWarehouseId: Modalcontainer5640movestorewhDGMOMGLLJJCKGLCKXX35deEntity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: Modalcontainer5640movestorewhDGMOMGLCLFSCGL4371Entity
    })
    momProductionPlan: Modalcontainer5640movestorewhDGMOMGLCLFSCGL4371Entity;
    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: Modalcontainer5640movestorewhDgFgmComponent7f93Entity
    })
    momPartList: Modalcontainer5640movestorewhDgFgmComponent7f93Entity;
    @NgObject({
        dataField: 'momReservoirAreaOut',
        originalDataField: 'MomReservoirAreaOut',
        type: Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX2da1Entity
    })
    momReservoirAreaOut: Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX2da1Entity;
    @NgObject({
        dataField: 'momReservoirAreaIn',
        originalDataField: 'MomReservoirAreaIn',
        type: Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX65dfEntity
    })
    momReservoirAreaIn: Modalcontainer5640movestorewhDGMOMGLLJJCKGLKQXX65dfEntity;
    @NgObject({
        dataField: 'momGoodsAllocationOut',
        originalDataField: 'MomGoodsAllocationOut',
        type: Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX5d14Entity
    })
    momGoodsAllocationOut: Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX5d14Entity;
    @NgObject({
        dataField: 'momGoodsAllocationIn',
        originalDataField: 'MomGoodsAllocationIn',
        type: Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX9950Entity
    })
    momGoodsAllocationIn: Modalcontainer5640movestorewhDGMOMGLLJJCKGLHWXX9950Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer5640movestorewhAdministrativeInfo28e2Entity
    })
    momCreateEdit: Modalcontainer5640movestorewhAdministrativeInfo28e2Entity;
    @NgObject({
        dataField: 'momHandledBy',
        originalDataField: 'MomHandledBy',
        type: Modalcontainer5640movestorewhGspUser32a9Entity
    })
    momHandledBy: Modalcontainer5640movestorewhGspUser32a9Entity;
}