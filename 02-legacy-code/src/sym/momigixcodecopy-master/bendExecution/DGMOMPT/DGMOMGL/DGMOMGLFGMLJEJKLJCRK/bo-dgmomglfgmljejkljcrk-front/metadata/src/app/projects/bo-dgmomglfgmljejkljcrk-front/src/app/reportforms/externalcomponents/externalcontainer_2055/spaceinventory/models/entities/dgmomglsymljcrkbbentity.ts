
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLCKXX2f2dEntity } from './dgmomglljjckglckxx2f2dentity';
import { Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLKQXX2d02Entity } from './dgmomglljjckglkqxx2d02entity';
import { Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLHWXXC130Entity } from './dgmomglljjckglhwxxc130entity';
import { Externalcontainer2055spaceinventoryDGMOMGLCLFSCGL8defEntity } from './dgmomglclfscgl8defentity';
import { Externalcontainer2055spaceinventoryDgFgmComponentAA13Entity } from './dgfgmcomponentaa13entity';
import { Externalcontainer2055spaceinventoryAdministrativeInfo1e36Entity } from './administrativeinfo1e36entity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJCRKBB",
    nodeCode: "dgmomglsymljcrkbbs",
    allowEmpty: true
})
export class Externalcontainer2055spaceinventoryDGMOMGLSYMLJCRKBBEntity extends Entity {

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

    @NgField({
        originalDataField: 'CurrentInventory',
        dataField: 'currentInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'CurrentInventory',
    })
    currentInventory: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNo',
        dataField: 'momPartDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momPartDrawingNo: string;

    @NgField({
        originalDataField: 'MomBJGUID',
        dataField: 'momBJGUID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBJGUID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momBJGUID: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialId: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momMaterialCode: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLCKXX2f2dEntity
    })
    momWarehouseId: Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLCKXX2f2dEntity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLKQXX2d02Entity
    })
    momReservoirArea: Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLKQXX2d02Entity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLHWXXC130Entity
    })
    momGoodsAllocation: Externalcontainer2055spaceinventoryDGMOMGLLJJCKGLHWXXC130Entity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: Externalcontainer2055spaceinventoryDGMOMGLCLFSCGL8defEntity
    })
    momProductionPlan: Externalcontainer2055spaceinventoryDGMOMGLCLFSCGL8defEntity;
    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: Externalcontainer2055spaceinventoryDgFgmComponentAA13Entity
    })
    momPartList: Externalcontainer2055spaceinventoryDgFgmComponentAA13Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Externalcontainer2055spaceinventoryAdministrativeInfo1e36Entity
    })
    momCreateEdit: Externalcontainer2055spaceinventoryAdministrativeInfo1e36Entity;
}