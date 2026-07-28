
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoC63CEntity } from './administrativeinfoc63centity';
import { DGMOMGLLJJCKGLCKXXF990Entity } from './dgmomglljjckglckxxf990entity';
import { DGMOMGLLJJCKGLKQXX927bEntity } from './dgmomglljjckglkqxx927bentity';
import { DGMOMGLLJJCKGLJCSJWHCC90Entity } from './dgmomglljjckgljcsjwhcc90entity';
import { DGMOMGLLJJCKGLHWXX8b5bEntity } from './dgmomglljjckglhwxx8b5bentity';
import { DGMOMGLLJJCKGLSLCRKCf0dEntity } from './dgmomglljjckglslcrkcf0dentity';

@NgEntity({
    originalCode: "DGMOMGLLJJCKGLKCMX",
    nodeCode: "dgmomglljjckglkcmxs",
    allowEmpty: true
})
export class DGMOMGLLJJCKGLKCMXEntity extends Entity {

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
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlsAbandon',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlsAbandon: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'Workshopld',
        dataField: 'workshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Workshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    workshopld: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomAvailableStock',
    })
    momAvailableStock: any;

    @NgField({
        originalDataField: 'MomOutBoundQuantity',
        dataField: 'momOutBoundQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOutBoundQuantity',
    })
    momOutBoundQuantity: any;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomPhysicallnventory',
    })
    momPhysicallnventory: any;

    @NgField({
        originalDataField: 'MomCollectibleQuantity',
        dataField: 'momCollectibleQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCollectibleQuantity',
    })
    momCollectibleQuantity: any;

    @NgField({
        originalDataField: 'MomStartBakingTime',
        dataField: 'momStartBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomStartBakingTime',
        enableTimeZone: true,
    })
    momStartBakingTime: string;

    @NgField({
        originalDataField: 'MomEndBakingTime',
        dataField: 'momEndBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomEndBakingTime',
        enableTimeZone: true,
    })
    momEndBakingTime: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInspectionCode: string;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomPeriodValidity',
        enableTimeZone: true,
    })
    momPeriodValidity: string;

    @NgField({
        originalDataField: 'MOMWAREHOUSENAME',
        dataField: 'momwarehousename',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMWAREHOUSENAME',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momwarehousename: string;

    @NgField({
        originalDataField: 'MOMMATERIALNAME',
        dataField: 'mommaterialname',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMMATERIALNAME',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mommaterialname: string;

    @NgField({
        originalDataField: 'MOMMATERIALCODE',
        dataField: 'mommaterialcode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMMATERIALCODE',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mommaterialcode: string;

    @NgField({
        originalDataField: 'MOMSPECIFICATIONS',
        dataField: 'momspecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMSPECIFICATIONS',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momspecifications: string;

    @NgField({
        originalDataField: 'MOMMARK',
        dataField: 'mommark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMMARK',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mommark: string;

    @NgField({
        originalDataField: 'MOMISSPECIALUSE',
        dataField: 'momisspecialuse',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMISSPECIALUSE',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momisspecialuse: string;

    @NgField({
        originalDataField: 'MOMUNIT',
        dataField: 'momunit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MOMUNIT',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momunit: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoC63CEntity
    })
    momCreateEdit: AdministrativeInfoC63CEntity;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: DGMOMGLLJJCKGLCKXXF990Entity
    })
    momWarehouseId: DGMOMGLLJJCKGLCKXXF990Entity;
    @NgObject({
        dataField: 'momReservoirAreaId',
        originalDataField: 'MomReservoirAreaId',
        type: DGMOMGLLJJCKGLKQXX927bEntity
    })
    momReservoirAreaId: DGMOMGLLJJCKGLKQXX927bEntity;
    @NgObject({
        dataField: 'momMaterialId',
        originalDataField: 'MomMaterialId',
        type: DGMOMGLLJJCKGLJCSJWHCC90Entity
    })
    momMaterialId: DGMOMGLLJJCKGLJCSJWHCC90Entity;
    @NgObject({
        dataField: 'momGoodsAllocationId',
        originalDataField: 'MomGoodsAllocationId',
        type: DGMOMGLLJJCKGLHWXX8b5bEntity
    })
    momGoodsAllocationId: DGMOMGLLJJCKGLHWXX8b5bEntity;
    @NgObject({
        dataField: 'momlnOrOutBoundId',
        originalDataField: 'MomlnOrOutBoundId',
        type: DGMOMGLLJJCKGLSLCRKCf0dEntity
    })
    momlnOrOutBoundId: DGMOMGLLJJCKGLSLCRKCf0dEntity;
}