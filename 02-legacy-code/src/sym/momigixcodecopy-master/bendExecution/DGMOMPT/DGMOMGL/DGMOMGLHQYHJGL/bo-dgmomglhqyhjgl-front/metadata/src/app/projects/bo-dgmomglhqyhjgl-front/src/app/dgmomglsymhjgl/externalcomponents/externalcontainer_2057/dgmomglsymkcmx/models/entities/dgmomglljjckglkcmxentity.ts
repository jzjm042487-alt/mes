
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLSLCRKCf0dEntity } from './dgmomglljjckglslcrkcf0dentity';
import { Externalcontainer2057dgmomglsymkcmxAdministrativeInfo502fEntity } from './administrativeinfo502fentity';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLCKXXF990Entity } from './dgmomglljjckglckxxf990entity';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLJCSJWHCC90Entity } from './dgmomglljjckgljcsjwhcc90entity';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLHWXX8b5bEntity } from './dgmomglljjckglhwxx8b5bentity';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKQXX927bEntity } from './dgmomglljjckglkqxx927bentity';

@NgEntity({
    originalCode: "DGMOMGLLJJCKGLKCMX",
    nodeCode: "dgmomglljjckglkcmxs",
    allowEmpty: true
})
export class Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXEntity extends Entity {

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
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy2: string;

    @NgField({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy3: string;

    @NgField({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy4',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy4: string;

    @NgField({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy5',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy5: string;

    @NgField({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy6',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy6: string;

    @NgField({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy7',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy7: string;

    @NgField({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy8',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy8: string;

    @NgField({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy9',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy9: string;

    @NgField({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy10',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy10: string;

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
        originalDataField: 'MomBakingCount',
        dataField: 'momBakingCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBakingCount',
    })
    momBakingCount: any;

    @NgField({
        originalDataField: 'MomIsGrant',
        dataField: 'momIsGrant',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsGrant',
    })
    momIsGrant: any;

    @NgField({
        originalDataField: 'MomIsSpecialUse',
        dataField: 'momIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsSpecialUse',
    })
    momIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomPartNo',
        dataField: 'momPartNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    momPartNo: string;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [50],
                message: '最大长度为50',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomOverdueIdentification',
        dataField: 'momOverdueIdentification',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomOverdueIdentification',
    })
    momOverdueIdentification: any;

    @NgField({
        originalDataField: 'MomReachTempTime',
        dataField: 'momReachTempTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomReachTempTime',
        enableTimeZone: true,
    })
    momReachTempTime: string;

    @NgField({
        originalDataField: 'MomActualMaxTemp',
        dataField: 'momActualMaxTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomActualMaxTemp',
    })
    momActualMaxTemp: any;

    @NgField({
        originalDataField: 'MomActualMinTemp',
        dataField: 'momActualMinTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomActualMinTemp',
    })
    momActualMinTemp: any;

    @NgObject({
        dataField: 'momlnOrOutBoundId',
        originalDataField: 'MomlnOrOutBoundId',
        type: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLSLCRKCf0dEntity
    })
    momlnOrOutBoundId: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLSLCRKCf0dEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Externalcontainer2057dgmomglsymkcmxAdministrativeInfo502fEntity
    })
    momCreateEdit: Externalcontainer2057dgmomglsymkcmxAdministrativeInfo502fEntity;
    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLCKXXF990Entity
    })
    momWarehouseId: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLCKXXF990Entity;
    @NgObject({
        dataField: 'momMaterialId',
        originalDataField: 'MomMaterialId',
        type: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLJCSJWHCC90Entity
    })
    momMaterialId: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLJCSJWHCC90Entity;
    @NgObject({
        dataField: 'momGoodsAllocationId',
        originalDataField: 'MomGoodsAllocationId',
        type: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLHWXX8b5bEntity
    })
    momGoodsAllocationId: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLHWXX8b5bEntity;
    @NgObject({
        dataField: 'momReservoirAreaId',
        originalDataField: 'MomReservoirAreaId',
        type: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKQXX927bEntity
    })
    momReservoirAreaId: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKQXX927bEntity;
}