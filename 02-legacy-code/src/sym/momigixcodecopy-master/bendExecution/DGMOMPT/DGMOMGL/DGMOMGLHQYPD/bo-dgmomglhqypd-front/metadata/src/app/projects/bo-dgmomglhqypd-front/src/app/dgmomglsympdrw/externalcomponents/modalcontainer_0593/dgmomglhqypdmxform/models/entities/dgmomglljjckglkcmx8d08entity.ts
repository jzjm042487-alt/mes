
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInventoryDetailsId",
    nodeCode: "momInventoryDetailsId"
})
export class Modalcontainer0593dgmomglhqypdmxformDGMOMGLLJJCKGLKCMX8d08Entity extends Entity {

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
        originalDataField: 'MomAvailableStock',
        dataField: 'momInventoryDetailsId_MomAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomAvailableStock',
    })
    momInventoryDetailsId_MomAvailableStock: any;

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
        originalDataField: 'MomPeriodValidity(MomMaterialId)',
        dataField: 'momInventoryDetailsId_MomMaterialId_MomPeriodValidity',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInventoryDetailsId.MomInventoryDetailsId_MomMaterialId_MomPeriodValidity',
        enableTimeZone: true,
    })
    momInventoryDetailsId_MomMaterialId_MomPeriodValidity: string;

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