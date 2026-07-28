
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLLJJCKGLKCMX2ba8Entity } from './dgmomglljjckglkcmx2ba8entity';
import { DGMOMGLLJJCKGLHWXX8dfeEntity } from './dgmomglljjckglhwxx8dfeentity';
import { DGMOMGLLJJCKGLHWXX6038Entity } from './dgmomglljjckglhwxx6038entity';
import { DGMOMGLLJJCKGLKQXX8e76Entity } from './dgmomglljjckglkqxx8e76entity';
import { DGMOMGLLJJCKGLKQXX7915Entity } from './dgmomglljjckglkqxx7915entity';
import { AdministrativeInfo0bbcEntity } from './administrativeinfo0bbcentity';
import { DGMOMGLLJJCKGLJCSJWH7ebdEntity } from './dgmomglljjckgljcsjwh7ebdentity';
import { DGMOMGLCLFSCGL3c60Entity } from './dgmomglclfscgl3c60entity';

@NgEntity({
    originalCode: "DGMOMGLYKRWMX",
    nodeCode: "dgmomglykrwmxs",
    allowEmpty: true
})
export class DGMOMGLYKRWMXEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInspectionCode: string;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomTansferTime',
        dataField: 'momTansferTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomTansferTime',
        enableTimeZone: true,
    })
    momTansferTime: string;

    @NgField({
        originalDataField: 'MomhbjhmxId',
        dataField: 'momhbjhmxId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomhbjhmxId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    momhbjhmxId: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomEditState',
        dataField: 'momEditState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomEditState',
    })
    momEditState: any;

    @NgField({
        originalDataField: 'MomWaitBakingVolume',
        dataField: 'momWaitBakingVolume',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWaitBakingVolume',
    })
    momWaitBakingVolume: any;

    @NgField({
        originalDataField: 'MomBakingRules',
        dataField: 'momBakingRules',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBakingRules',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBakingRules: string;

    @NgObject({
        dataField: 'momlnventory',
        originalDataField: 'Momlnventory',
        type: DGMOMGLLJJCKGLKCMX2ba8Entity
    })
    momlnventory: DGMOMGLLJJCKGLKCMX2ba8Entity;
    @NgObject({
        dataField: 'momGoodsAllocationMoveOut',
        originalDataField: 'MomGoodsAllocationMoveOut',
        type: DGMOMGLLJJCKGLHWXX8dfeEntity
    })
    momGoodsAllocationMoveOut: DGMOMGLLJJCKGLHWXX8dfeEntity;
    @NgObject({
        dataField: 'momGoodsAllocationMoveOn',
        originalDataField: 'MomGoodsAllocationMoveOn',
        type: DGMOMGLLJJCKGLHWXX6038Entity
    })
    momGoodsAllocationMoveOn: DGMOMGLLJJCKGLHWXX6038Entity;
    @NgObject({
        dataField: 'momReservoirAreaMoveOut',
        originalDataField: 'MomReservoirAreaMoveOut',
        type: DGMOMGLLJJCKGLKQXX8e76Entity
    })
    momReservoirAreaMoveOut: DGMOMGLLJJCKGLKQXX8e76Entity;
    @NgObject({
        dataField: 'momReservoirAreaMoveOn',
        originalDataField: 'MomReservoirAreaMoveOn',
        type: DGMOMGLLJJCKGLKQXX7915Entity
    })
    momReservoirAreaMoveOn: DGMOMGLLJJCKGLKQXX7915Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo0bbcEntity
    })
    momCreateEdit: AdministrativeInfo0bbcEntity;
    @NgObject({
        dataField: 'momBasicData',
        originalDataField: 'MomBasicData',
        type: DGMOMGLLJJCKGLJCSJWH7ebdEntity
    })
    momBasicData: DGMOMGLLJJCKGLJCSJWH7ebdEntity;
    @NgObject({
        dataField: 'momProductionOrderId',
        originalDataField: 'MomProductionOrderId',
        type: DGMOMGLCLFSCGL3c60Entity
    })
    momProductionOrderId: DGMOMGLCLFSCGL3c60Entity;
}