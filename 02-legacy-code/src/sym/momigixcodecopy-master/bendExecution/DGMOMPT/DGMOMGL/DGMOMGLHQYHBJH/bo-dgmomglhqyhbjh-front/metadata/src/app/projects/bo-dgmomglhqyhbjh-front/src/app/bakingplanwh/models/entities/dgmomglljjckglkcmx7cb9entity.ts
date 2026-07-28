
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInventory",
    nodeCode: "momInventory"
})
export class DGMOMGLLJJCKGLKCMX7cb9Entity extends Entity {

    @NgField({
        originalDataField: 'MomInventory',
        dataField: 'momInventory',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventory: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momInventory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventory_ID: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momInventory_MomAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomAvailableStock',
    })
    momInventory_MomAvailableStock: any;

    @NgField({
        originalDataField: 'MomOutBoundQuantity',
        dataField: 'momInventory_MomOutBoundQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomOutBoundQuantity',
    })
    momInventory_MomOutBoundQuantity: any;

    @NgField({
        originalDataField: 'MomlnOrOutBoundId',
        dataField: 'momInventory_MomlnOrOutBoundId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomlnOrOutBoundId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventory_MomlnOrOutBoundId: string;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momInventory_MomPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomPhysicallnventory',
    })
    momInventory_MomPhysicallnventory: any;

    @NgField({
        originalDataField: 'MomCollectibleQuantity',
        dataField: 'momInventory_MomCollectibleQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomCollectibleQuantity',
    })
    momInventory_MomCollectibleQuantity: any;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomlnOrOutBoundld_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventory_MomlnOrOutBoundld_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomlnOrOutBoundld_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomlnOrOutBoundld_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventory_MomlnOrOutBoundld_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momInventory_MomMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventory_MomMaterialId: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventory_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomPeriodValidity(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventory.MomInventory_MomMaterialId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momInventory_MomMaterialId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventory_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomQuantity(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomQuantity',
    })
    momInventory_MomMaterialId_MomQuantity: any;

    @NgField({
        originalDataField: 'MomOverdueTime(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomOverdueTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventory.MomInventory_MomMaterialId_MomOverdueTime',
        enableTimeZone: true,
    })
    momInventory_MomMaterialId_MomOverdueTime: string;

    @NgField({
        originalDataField: 'MomJobNumber(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventory_MomMaterialId_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomInspectionCode(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventory_MomMaterialId_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomDistributionTime(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomDistributionTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventory.MomInventory_MomMaterialId_MomDistributionTime',
        enableTimeZone: true,
    })
    momInventory_MomMaterialId_MomDistributionTime: string;

    @NgField({
        originalDataField: 'MomInventoryUpperLimit(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomInventoryUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomInventoryUpperLimit',
    })
    momInventory_MomMaterialId_MomInventoryUpperLimit: any;

    @NgField({
        originalDataField: 'MomInventoryLowerLimit(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomInventoryLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomInventoryLowerLimit',
    })
    momInventory_MomMaterialId_MomInventoryLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTime(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomStandardBakingTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomStandardBakingTime',
    })
    momInventory_MomMaterialId_MomStandardBakingTime: any;

    @NgField({
        originalDataField: 'MomBakingTimeUpperLimit(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomBakingTimeUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomBakingTimeUpperLimit',
    })
    momInventory_MomMaterialId_MomBakingTimeUpperLimit: any;

    @NgField({
        originalDataField: 'MomBakingTimeLowerLimit(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomBakingTimeLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomBakingTimeLowerLimit',
    })
    momInventory_MomMaterialId_MomBakingTimeLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTemp(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomStandardBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomStandardBakingTemp',
    })
    momInventory_MomMaterialId_MomStandardBakingTemp: any;

    @NgField({
        originalDataField: 'MomUpperLimitOfBakingTemp(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomUpperLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomUpperLimitOfBakingTemp',
    })
    momInventory_MomMaterialId_MomUpperLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomRegularMaximumBakingTimes(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomRegularMaximumBakingTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomRegularMaximumBakingTimes',
    })
    momInventory_MomMaterialId_MomRegularMaximumBakingTimes: any;

    @NgField({
        originalDataField: 'MomLowerLimitOfBakingTemp(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomLowerLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomLowerLimitOfBakingTemp',
    })
    momInventory_MomMaterialId_MomLowerLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomIsNuclearPower(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomIsNuclearPower',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomInventory.MomInventory_MomMaterialId_MomIsNuclearPower',
    })
    momInventory_MomMaterialId_MomIsNuclearPower: any;

    @NgField({
        originalDataField: 'MomNuclearPowerMaxBakingTimes(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes',
    })
    momInventory_MomMaterialId_MomNuclearPowerMaxBakingTimes: any;

    @NgField({
        originalDataField: 'MomOutboundTimeLimit(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomOutboundTimeLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventory.MomInventory_MomMaterialId_MomOutboundTimeLimit',
    })
    momInventory_MomMaterialId_MomOutboundTimeLimit: any;

    @NgField({
        originalDataField: 'MomIsSpecialUse(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomInventory.MomInventory_MomMaterialId_MomIsSpecialUse',
    })
    momInventory_MomMaterialId_MomIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomNotes(MomMaterialId)',
        dataField: 'momInventory_MomMaterialId_MomNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomInventory.MomInventory_MomMaterialId_MomNotes',
    })
    momInventory_MomMaterialId_MomNotes: any;

}