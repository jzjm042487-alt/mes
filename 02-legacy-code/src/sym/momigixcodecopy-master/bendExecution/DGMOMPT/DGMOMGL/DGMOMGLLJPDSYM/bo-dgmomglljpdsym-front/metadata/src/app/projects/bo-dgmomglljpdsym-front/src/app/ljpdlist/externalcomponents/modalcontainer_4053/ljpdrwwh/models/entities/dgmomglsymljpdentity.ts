
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDMXEntity } from './dgmomglsymljpdmxentity';
import { Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLCKXX54d8Entity } from './dgmomglljjckglckxx54d8entity';
import { Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLKQXX05baEntity } from './dgmomglljjckglkqxx05baentity';
import { Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLHWXX88dfEntity } from './dgmomglljjckglhwxx88dfentity';
import { Modalcontainer4053ljpdrwwhAdministrativeInfo9fa3Entity } from './administrativeinfo9fa3entity';
import { Modalcontainer4053ljpdrwwhGspUser5822Entity } from './gspuser5822entity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJPD",
    nodeCode: "dgmomglsymljpds"
})
export class Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDEntity extends Entity {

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
        originalDataField: 'MomCode',
        dataField: 'momCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momCode: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'InventoryProgress',
        dataField: 'inventoryProgress',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InventoryProgress',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    inventoryProgress: string;

    @NgField({
        originalDataField: 'MomInventoryState',
        dataField: 'momInventoryState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomInventoryState',
    })
    momInventoryState: any;

    @NgField({
        originalDataField: 'MomPartId',
        dataField: 'momPartId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartId: string;

    @NgList({
        dataField: 'dgmomglsymljpdmxs',
        originalDataField: '',
        type: Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDMXEntity

    })

    dgmomglsymljpdmxs: EntityList<Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDMXEntity>;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLCKXX54d8Entity
    })
    momWarehouseId: Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLCKXX54d8Entity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLKQXX05baEntity
    })
    momReservoirArea: Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLKQXX05baEntity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLHWXX88dfEntity
    })
    momGoodsAllocation: Modalcontainer4053ljpdrwwhDGMOMGLLJJCKGLHWXX88dfEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer4053ljpdrwwhAdministrativeInfo9fa3Entity
    })
    momCreateEdit: Modalcontainer4053ljpdrwwhAdministrativeInfo9fa3Entity;
    @NgObject({
        dataField: 'momEmployee',
        originalDataField: 'MomEmployee',
        type: Modalcontainer4053ljpdrwwhGspUser5822Entity
    })
    momEmployee: Modalcontainer4053ljpdrwwhGspUser5822Entity;
}