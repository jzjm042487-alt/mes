
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomBasicData",
    nodeCode: "momBasicData"
})
export class Modalcontainer1923dgmomglykrwcardDGMOMGLLJJCKGLJCSJWH7ebdEntity extends Entity {

    @NgField({
        originalDataField: 'MomBasicData',
        dataField: 'momBasicData',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBasicData: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momBasicData_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBasicData_ID: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momBasicData_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momBasicData_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momBasicData_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momBasicData_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momBasicData_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momBasicData_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momBasicData_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momBasicData_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomStandardBakingTime',
        dataField: 'momBasicData_MomStandardBakingTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomStandardBakingTime',
    })
    momBasicData_MomStandardBakingTime: any;

    @NgField({
        originalDataField: 'MomBakingTimeUpperLimit',
        dataField: 'momBasicData_MomBakingTimeUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomBakingTimeUpperLimit',
    })
    momBasicData_MomBakingTimeUpperLimit: any;

    @NgField({
        originalDataField: 'MomBakingTimeLowerLimit',
        dataField: 'momBasicData_MomBakingTimeLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomBakingTimeLowerLimit',
    })
    momBasicData_MomBakingTimeLowerLimit: any;

    @NgField({
        originalDataField: 'MomStandardBakingTemp',
        dataField: 'momBasicData_MomStandardBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomStandardBakingTemp',
    })
    momBasicData_MomStandardBakingTemp: any;

    @NgField({
        originalDataField: 'MomUpperLimitOfBakingTemp',
        dataField: 'momBasicData_MomUpperLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomUpperLimitOfBakingTemp',
    })
    momBasicData_MomUpperLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomLowerLimitOfBakingTemp',
        dataField: 'momBasicData_MomLowerLimitOfBakingTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomLowerLimitOfBakingTemp',
    })
    momBasicData_MomLowerLimitOfBakingTemp: any;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momBasicData_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBasicData_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momBasicData_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBasicData.MomBasicData_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBasicData_MomUnit: string;

    @NgField({
        originalDataField: 'MomQuantity',
        dataField: 'momBasicData_MomQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBasicData.MomBasicData_MomQuantity',
    })
    momBasicData_MomQuantity: any;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momBasicData_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomBasicData.MomBasicData_MomPeriodValidity',
        enableTimeZone: true,
    })
    momBasicData_MomPeriodValidity: string;

}