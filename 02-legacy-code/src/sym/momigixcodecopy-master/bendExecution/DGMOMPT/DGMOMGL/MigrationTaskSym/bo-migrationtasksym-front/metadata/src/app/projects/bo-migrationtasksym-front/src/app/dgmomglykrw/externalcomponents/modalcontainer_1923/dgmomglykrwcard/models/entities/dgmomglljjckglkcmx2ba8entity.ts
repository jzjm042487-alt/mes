
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "Momlnventory",
    nodeCode: "momlnventory"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLKCMX2ba8Entity extends Entity {

    @NgField({
        originalDataField: 'Momlnventory',
        dataField: 'momlnventory',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momlnventory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory_ID: string;

    @NgField({
        originalDataField: 'MomlnOrOutBoundId',
        dataField: 'momlnventory_MomlnOrOutBoundId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory_MomlnOrOutBoundId: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momlnventory_MomAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomAvailableStock',
    })
    momlnventory_MomAvailableStock: any;

    @NgField({
        originalDataField: 'MomOutBoundQuantity',
        dataField: 'momlnventory_MomOutBoundQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomOutBoundQuantity',
    })
    momlnventory_MomOutBoundQuantity: any;

    @NgField({
        originalDataField: 'MomCollectibleQuantity',
        dataField: 'momlnventory_MomCollectibleQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomCollectibleQuantity',
    })
    momlnventory_MomCollectibleQuantity: any;

    @NgField({
        originalDataField: 'MomWarehouseId',
        dataField: 'momlnventory_MomWarehouseId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomWarehouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory_MomWarehouseId: string;

    @NgField({
        originalDataField: 'MomReservoirAreaId',
        dataField: 'momlnventory_MomReservoirAreaId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomReservoirAreaId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory_MomReservoirAreaId: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momlnventory_MomMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory_MomMaterialId: string;

    @NgField({
        originalDataField: 'MomGoodsAllocationId',
        dataField: 'momlnventory_MomGoodsAllocationId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomGoodsAllocationId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnventory_MomGoodsAllocationId: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomlnOrOutBoundld_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomIsSpecialUse(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse',
    })
    momlnventory_MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momlnventory_MomlnOrOutBoundld_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseId)',
        dataField: 'momlnventory_MomWarehouse_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomWarehouse_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momlnventory_MomWarehouse_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomWarehouseCode(MomWarehouseId)',
        dataField: 'momlnventory_MomWarehouse_MomWarehouseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomWarehouse_MomWarehouseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momlnventory_MomWarehouse_MomWarehouseCode: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomPeriodValidity(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momlnventory_MomMaterialId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momlnventory_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomQuantity(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomQuantity',
    })
    momlnventory_MomMaterialId_MomQuantity: any;

    @NgField({
        originalDataField: 'MomOverdueTime(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomOverdueTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomOverdueTime',
        enableTimeZone: true,
    })
    momlnventory_MomMaterialId_MomOverdueTime: string;

    @NgField({
        originalDataField: 'MomJobNumber(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momlnventory_MomMaterialId_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomInspectionCode(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momlnventory_MomMaterialId_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomDistributionTime(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomDistributionTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomDistributionTime',
        enableTimeZone: true,
    })
    momlnventory_MomMaterialId_MomDistributionTime: string;

    @NgField({
        originalDataField: 'MomInventoryUpperLimit(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomInventoryUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomInventoryUpperLimit',
    })
    momlnventory_MomMaterialId_MomInventoryUpperLimit: any;

    @NgField({
        originalDataField: 'MomInventoryLowerLimit(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomInventoryLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomInventoryLowerLimit',
    })
    momlnventory_MomMaterialId_MomInventoryLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTime(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomStandardBakingTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomStandardBakingTime',
    })
    momlnventory_MomMaterialId_MomStandardBakingTime: any;

    @NgField({
        originalDataField: 'MomBakingTimeUpperLimit(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomBakingTimeUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomBakingTimeUpperLimit',
    })
    momlnventory_MomMaterialId_MomBakingTimeUpperLimit: any;

    @NgField({
        originalDataField: 'MomBakingTimeLowerLimit(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomBakingTimeLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomBakingTimeLowerLimit',
    })
    momlnventory_MomMaterialId_MomBakingTimeLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTemp(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomStandardBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomStandardBakingTemp',
    })
    momlnventory_MomMaterialId_MomStandardBakingTemp: any;

    @NgField({
        originalDataField: 'MomUpperLimitOfBakingTemp(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp',
    })
    momlnventory_MomMaterialId_MomUpperLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomLowerLimitOfBakingTemp(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp',
    })
    momlnventory_MomMaterialId_MomLowerLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomRegularMaximumBakingTimes(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomRegularMaximumBakingTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomRegularMaximumBakingTimes',
    })
    momlnventory_MomMaterialId_MomRegularMaximumBakingTimes: any;

    @NgField({
        originalDataField: 'MomIsNuclearPower(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomIsNuclearPower',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomIsNuclearPower',
    })
    momlnventory_MomMaterialId_MomIsNuclearPower: any;

    @NgField({
        originalDataField: 'MomNuclearPowerMaxBakingTimes(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes',
    })
    momlnventory_MomMaterialId_MomNuclearPowerMaxBakingTimes: any;

    @NgField({
        originalDataField: 'MomOutboundTimeLimit(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomOutboundTimeLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomOutboundTimeLimit',
    })
    momlnventory_MomMaterialId_MomOutboundTimeLimit: any;

    @NgField({
        originalDataField: 'MomIsSpecialUse(MomMaterialId)',
        dataField: 'momlnventory_MomMaterialId_MomIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'Momlnventory.Momlnventory_MomMaterialId_MomIsSpecialUse',
    })
    momlnventory_MomMaterialId_MomIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomGoodsAllocation(MomGoodsAllocationId)',
        dataField: 'momlnventory_MomGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momlnventory.Momlnventory_MomGoodsAllocation_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnventory_MomGoodsAllocation_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momlnventory_MomPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Momlnventory.Momlnventory_MomPhysicallnventory',
    })
    momlnventory_MomPhysicallnventory: any;

}