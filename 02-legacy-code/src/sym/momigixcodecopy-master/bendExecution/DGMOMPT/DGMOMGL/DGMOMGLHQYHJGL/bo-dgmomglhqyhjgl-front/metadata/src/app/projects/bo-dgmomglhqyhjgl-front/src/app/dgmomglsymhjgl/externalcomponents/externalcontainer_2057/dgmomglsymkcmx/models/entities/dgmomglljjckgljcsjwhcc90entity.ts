
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMaterialId",
    nodeCode: "momMaterialId"
})
export class Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLJCSJWHCC90Entity extends Entity {

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momMaterialId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialId: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momMaterialId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomMaterialId.MomMaterialId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momMaterialId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomQuantity',
        dataField: 'momMaterialId_MomQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomQuantity',
    })
    momMaterialId_MomQuantity: any;

    @NgField({
        originalDataField: 'MomOverdueTime',
        dataField: 'momMaterialId_MomOverdueTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomMaterialId.MomMaterialId_MomOverdueTime',
        enableTimeZone: true,
    })
    momMaterialId_MomOverdueTime: string;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momMaterialId_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialId_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momMaterialId_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialId_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomDistributionTime',
        dataField: 'momMaterialId_MomDistributionTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomMaterialId.MomMaterialId_MomDistributionTime',
        enableTimeZone: true,
    })
    momMaterialId_MomDistributionTime: string;

    @NgField({
        originalDataField: 'MomInventoryUpperLimit',
        dataField: 'momMaterialId_MomInventoryUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomInventoryUpperLimit',
    })
    momMaterialId_MomInventoryUpperLimit: any;

    @NgField({
        originalDataField: 'MomInventoryLowerLimit',
        dataField: 'momMaterialId_MomInventoryLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomInventoryLowerLimit',
    })
    momMaterialId_MomInventoryLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTime',
        dataField: 'momMaterialId_MomStandardBakingTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomStandardBakingTime',
    })
    momMaterialId_MomStandardBakingTime: any;

    @NgField({
        originalDataField: 'MomBakingTimeUpperLimit',
        dataField: 'momMaterialId_MomBakingTimeUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomBakingTimeUpperLimit',
    })
    momMaterialId_MomBakingTimeUpperLimit: any;

    @NgField({
        originalDataField: 'MomBakingTimeLowerLimit',
        dataField: 'momMaterialId_MomBakingTimeLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomBakingTimeLowerLimit',
    })
    momMaterialId_MomBakingTimeLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTemp',
        dataField: 'momMaterialId_MomStandardBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomStandardBakingTemp',
    })
    momMaterialId_MomStandardBakingTemp: any;

    @NgField({
        originalDataField: 'MomUpperLimitOfBakingTemp',
        dataField: 'momMaterialId_MomUpperLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomUpperLimitOfBakingTemp',
    })
    momMaterialId_MomUpperLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomLowerLimitOfBakingTemp',
        dataField: 'momMaterialId_MomLowerLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomLowerLimitOfBakingTemp',
    })
    momMaterialId_MomLowerLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomRegularMaximumBakingTimes',
        dataField: 'momMaterialId_MomRegularMaximumBakingTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomRegularMaximumBakingTimes',
    })
    momMaterialId_MomRegularMaximumBakingTimes: any;

    @NgField({
        originalDataField: 'MomIsNuclearPower',
        dataField: 'momMaterialId_MomIsNuclearPower',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMaterialId.MomMaterialId_MomIsNuclearPower',
    })
    momMaterialId_MomIsNuclearPower: any;

    @NgField({
        originalDataField: 'MomNuclearPowerMaxBakingTimes',
        dataField: 'momMaterialId_MomNuclearPowerMaxBakingTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomNuclearPowerMaxBakingTimes',
    })
    momMaterialId_MomNuclearPowerMaxBakingTimes: any;

    @NgField({
        originalDataField: 'MomOutboundTimeLimit',
        dataField: 'momMaterialId_MomOutboundTimeLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaterialId.MomMaterialId_MomOutboundTimeLimit',
    })
    momMaterialId_MomOutboundTimeLimit: any;

    @NgField({
        originalDataField: 'MomIsSpecialUse',
        dataField: 'momMaterialId_MomIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMaterialId.MomMaterialId_MomIsSpecialUse',
    })
    momMaterialId_MomIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momMaterialId_MomNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomNotes',
    })
    momMaterialId_MomNotes: any;

}