
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLCKXX2f2dEntity } from './dgmomglljjckglckxx2f2dentity';
import { Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLKQXX2d02Entity } from './dgmomglljjckglkqxx2d02entity';
import { Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLHWXXC130Entity } from './dgmomglljjckglhwxxc130entity';
import { Externalcontainer2751partslistinventoryDGMOMGLCLFSCGL8defEntity } from './dgmomglclfscgl8defentity';
import { Externalcontainer2751partslistinventoryDgFgmComponentAA13Entity } from './dgfgmcomponentaa13entity';
import { Externalcontainer2751partslistinventoryAdministrativeInfoB63dEntity } from './administrativeinfob63dentity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJCRKBB",
    nodeCode: "dgmomglsymljcrkbbs",
    allowEmpty: true
})
export class Externalcontainer2751partslistinventoryDGMOMGLSYMLJCRKBBEntity extends Entity {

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
        originalDataField: 'MomCurrentInventory',
        dataField: 'momCurrentInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCurrentInventory',
    })
    momCurrentInventory: any;

    @NgField({
        originalDataField: 'MomBoxNo',
        dataField: 'momBoxNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBoxNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBoxNo: string;

    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLCKXX2f2dEntity
    })
    momWarehouseId: Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLCKXX2f2dEntity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLKQXX2d02Entity
    })
    momReservoirArea: Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLKQXX2d02Entity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLHWXXC130Entity
    })
    momGoodsAllocation: Externalcontainer2751partslistinventoryDGMOMGLLJJCKGLHWXXC130Entity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: Externalcontainer2751partslistinventoryDGMOMGLCLFSCGL8defEntity
    })
    momProductionPlan: Externalcontainer2751partslistinventoryDGMOMGLCLFSCGL8defEntity;
    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: Externalcontainer2751partslistinventoryDgFgmComponentAA13Entity
    })
    momPartList: Externalcontainer2751partslistinventoryDgFgmComponentAA13Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Externalcontainer2751partslistinventoryAdministrativeInfoB63dEntity
    })
    momCreateEdit: Externalcontainer2751partslistinventoryAdministrativeInfoB63dEntity;
}