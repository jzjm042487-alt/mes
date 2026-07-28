
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInventoryDetailsId",
    nodeCode: "momInventoryDetailsId"
})
export class Modalcontainer2776dgmomglsympdwhDGMOMGLLJJCKGLKCMXBd64Entity extends Entity {

    @NgField({
        originalDataField: 'MomInventoryDetailsId',
        dataField: 'momInventoryDetailsId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryDetailsId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momInventoryDetailsId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryDetailsId_ID: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momInventoryDetailsId_MomAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock',
    })
    momInventoryDetailsId_MomAvailableStock: any;

    @NgField({
        originalDataField: 'MomOutBoundQuantity',
        dataField: 'momInventoryDetailsId_MomOutBoundQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomOutBoundQuantity',
    })
    momInventoryDetailsId_MomOutBoundQuantity: any;

    @NgField({
        originalDataField: 'MomPhysicallnventory',
        dataField: 'momInventoryDetailsId_MomPhysicallnventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomPhysicallnventory',
    })
    momInventoryDetailsId_MomPhysicallnventory: any;

    @NgField({
        originalDataField: 'MomCollectibleQuantity',
        dataField: 'momInventoryDetailsId_MomCollectibleQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomCollectibleQuantity',
    })
    momInventoryDetailsId_MomCollectibleQuantity: any;

    @NgField({
        originalDataField: 'MomWarehouseId',
        dataField: 'momInventoryDetailsId_MomWarehouseId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryDetailsId_MomWarehouseId: string;

    @NgField({
        originalDataField: 'MomReservoirAreaId',
        dataField: 'momInventoryDetailsId_MomReservoirAreaId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryDetailsId_MomReservoirAreaId: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momInventoryDetailsId_MomMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId: string;

    @NgField({
        originalDataField: 'MomGoodsAllocationId',
        dataField: 'momInventoryDetailsId_MomGoodsAllocationId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocationId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInventoryDetailsId_MomGoodsAllocationId: string;

    @NgField({
        originalDataField: 'MomStartBakingTime',
        dataField: 'momInventoryDetailsId_MomStartBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomStartBakingTime',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomStartBakingTime: string;

    @NgField({
        originalDataField: 'MomEndBakingTime',
        dataField: 'momInventoryDetailsId_MomEndBakingTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomEndBakingTime',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomEndBakingTime: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseId)',
        dataField: 'momInventoryDetailsId_MomWarehouse_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momInventoryDetailsId_MomWarehouse_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomWarehouseCode(MomWarehouseId)',
        dataField: 'momInventoryDetailsId_MomWarehouse_MomWarehouseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomWarehouse_MomWarehouseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momInventoryDetailsId_MomWarehouse_MomWarehouseCode: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomPeriodValidity(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomMaterialId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomUnit: string;

    @NgField({
        originalDataField: 'MomQuantity(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomQuantity',
    })
    momInventoryDetailsId_MomMaterialId_MomQuantity: any;

    @NgField({
        originalDataField: 'MomOverdueTime(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomOverdueTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomOverdueTime',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomMaterialId_MomOverdueTime: string;

    @NgField({
        originalDataField: 'MomJobNumber(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomInspectionCode(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryDetailsId_MomMaterialId_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomDistributionTime(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomDistributionTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomDistributionTime',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomMaterialId_MomDistributionTime: string;

    @NgField({
        originalDataField: 'MomInventoryUpperLimit(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit',
    })
    momInventoryDetailsId_MomMaterialId_MomInventoryUpperLimit: any;

    @NgField({
        originalDataField: 'MomInventoryLowerLimit(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit',
    })
    momInventoryDetailsId_MomMaterialId_MomInventoryLowerLimit: any;

    @NgField({
        originalDataField: 'MomGoodsAllocation(MomGoodsAllocationId)',
        dataField: 'momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInventoryDetailsId_MomInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momInventoryDetailsId_MomInspectionCode: string;

    @NgField({
        originalDataField: 'MomPeriodValidity',
        dataField: 'momInventoryDetailsId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomPeriodValidity: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName(MomReservoirAreaId)',
        dataField: 'momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaType(MomReservoirAreaId)',
        dataField: 'momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType',
    })
    momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaType: any;

    @NgField({
        originalDataField: 'MomReservoirAreaCode(MomReservoirAreaId)',
        dataField: 'momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [30],
                message: '最大长度为30',
            }
        ]
    })
    momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaCode: string;

}