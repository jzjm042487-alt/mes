
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLLJJCKGLCKXX2f2dEntity } from './dgmomglljjckglckxx2f2dentity';
import { DGMOMGLLJJCKGLKQXX2d02Entity } from './dgmomglljjckglkqxx2d02entity';
import { DGMOMGLLJJCKGLHWXXC130Entity } from './dgmomglljjckglhwxxc130entity';
import { DGMOMGLCLFSCGL8defEntity } from './dgmomglclfscgl8defentity';
import { DgFgmComponentAA13Entity } from './dgfgmcomponentaa13entity';
import { AdministrativeInfo63caEntity } from './administrativeinfo63caentity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJCRKBB",
    nodeCode: "dgmomglsymljcrkbbs",
    allowEmpty: true
})
export class DGMOMGLSYMLJCRKBBEntity extends Entity {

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
        type: DGMOMGLLJJCKGLCKXX2f2dEntity
    })
    momWarehouseId: DGMOMGLLJJCKGLCKXX2f2dEntity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: DGMOMGLLJJCKGLKQXX2d02Entity
    })
    momReservoirArea: DGMOMGLLJJCKGLKQXX2d02Entity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: DGMOMGLLJJCKGLHWXXC130Entity
    })
    momGoodsAllocation: DGMOMGLLJJCKGLHWXXC130Entity;
    @NgObject({
        dataField: 'momProductionPlan',
        originalDataField: 'MomProductionPlan',
        type: DGMOMGLCLFSCGL8defEntity
    })
    momProductionPlan: DGMOMGLCLFSCGL8defEntity;
    @NgObject({
        dataField: 'momPartList',
        originalDataField: 'MomPartList',
        type: DgFgmComponentAA13Entity
    })
    momPartList: DgFgmComponentAA13Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo63caEntity
    })
    momCreateEdit: AdministrativeInfo63caEntity;
}