
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMLJPDMXEntity } from './dgmomglsymljpdmxentity';
import { DGMOMGLLJJCKGLCKXX54d8Entity } from './dgmomglljjckglckxx54d8entity';
import { DGMOMGLLJJCKGLKQXX05baEntity } from './dgmomglljjckglkqxx05baentity';
import { DGMOMGLLJJCKGLHWXX88dfEntity } from './dgmomglljjckglhwxx88dfentity';
import { AdministrativeInfo9fa3Entity } from './administrativeinfo9fa3entity';
import { GspUser5822Entity } from './gspuser5822entity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJPD",
    nodeCode: "dgmomglsymljpds"
})
export class DGMOMGLSYMLJPDEntity extends Entity {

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
        type: DGMOMGLSYMLJPDMXEntity

    })

    dgmomglsymljpdmxs: EntityList<DGMOMGLSYMLJPDMXEntity>;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: DGMOMGLLJJCKGLCKXX54d8Entity
    })
    momWarehouseId: DGMOMGLLJJCKGLCKXX54d8Entity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: DGMOMGLLJJCKGLKQXX05baEntity
    })
    momReservoirArea: DGMOMGLLJJCKGLKQXX05baEntity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: DGMOMGLLJJCKGLHWXX88dfEntity
    })
    momGoodsAllocation: DGMOMGLLJJCKGLHWXX88dfEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo9fa3Entity
    })
    momCreateEdit: AdministrativeInfo9fa3Entity;
    @NgObject({
        dataField: 'momEmployee',
        originalDataField: 'MomEmployee',
        type: GspUser5822Entity
    })
    momEmployee: GspUser5822Entity;
}