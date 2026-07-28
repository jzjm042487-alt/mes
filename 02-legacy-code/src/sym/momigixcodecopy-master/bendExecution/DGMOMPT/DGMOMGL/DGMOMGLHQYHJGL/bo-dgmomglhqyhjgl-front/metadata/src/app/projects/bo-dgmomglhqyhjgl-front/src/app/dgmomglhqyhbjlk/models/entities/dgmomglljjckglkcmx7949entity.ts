
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInventoryId",
    nodeCode: "momInventoryId"
})
export class DGMOMGLLJJCKGLKCMX7949Entity extends Entity {

    @NgField({
        originalDataField: 'MomInventoryId',
        dataField: 'momInventoryId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momInventoryId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryId_ID: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momInventoryId_MomMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryId_MomMaterialId: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInventoryId_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryId_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momInventoryId_MomPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryId.MomInventoryId_MomPhysicallnventory',
    })
    momInventoryId_MomPhysicallnventory: any;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momInventoryId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryId.MomInventoryId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momInventoryId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomGoodsAllocationId',
        dataField: 'momInventoryId_MomGoodsAllocationId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomGoodsAllocationId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryId_MomGoodsAllocationId: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)(MomlnOrOutBoundId)',
        dataField: 'momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation(MomGoodsAllocationId)',
        dataField: 'momInventoryId_MomGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomGoodsAllocation_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomStartBakingTime',
        dataField: 'momInventoryId_MomStartBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryId.MomInventoryId_MomStartBakingTime',
        enableTimeZone: true,
    })
    momInventoryId_MomStartBakingTime: string;

    @NgField({
        originalDataField: 'MomEndBakingTime',
        dataField: 'momInventoryId_MomEndBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryId.MomInventoryId_MomEndBakingTime',
        enableTimeZone: true,
    })
    momInventoryId_MomEndBakingTime: string;

    @NgField({
        originalDataField: 'MomActualMinTemp',
        dataField: 'momInventoryId_MomActualMinTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryId.MomInventoryId_MomActualMinTemp',
    })
    momInventoryId_MomActualMinTemp: any;

    @NgField({
        originalDataField: 'MomActualMaxTemp',
        dataField: 'momInventoryId_MomActualMaxTemp',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryId.MomInventoryId_MomActualMaxTemp',
    })
    momInventoryId_MomActualMaxTemp: any;

    @NgField({
        originalDataField: 'MomReachTempTime',
        dataField: 'momInventoryId_MomReachTempTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryId.MomInventoryId_MomReachTempTime',
        enableTimeZone: true,
    })
    momInventoryId_MomReachTempTime: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)',
        dataField: 'momInventoryId_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)',
        dataField: 'momInventoryId_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)',
        dataField: 'momInventoryId_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomPeriodValidity(MomMaterialId)',
        dataField: 'momInventoryId_MomMaterialId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momInventoryId_MomMaterialId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)',
        dataField: 'momInventoryId_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryId_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)',
        dataField: 'momInventoryId_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryId.MomInventoryId_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryId_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomBakingCount',
        dataField: 'momInventoryId_MomBakingCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryId.MomInventoryId_MomBakingCount',
    })
    momInventoryId_MomBakingCount: any;

}