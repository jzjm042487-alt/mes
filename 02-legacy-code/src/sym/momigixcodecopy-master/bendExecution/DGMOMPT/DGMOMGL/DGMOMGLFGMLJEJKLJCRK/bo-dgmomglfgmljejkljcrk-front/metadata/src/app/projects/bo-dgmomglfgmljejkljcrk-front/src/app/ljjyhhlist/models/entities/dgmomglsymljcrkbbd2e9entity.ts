
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomNewBBID",
    nodeCode: "momNewBBID"
})
export class DGMOMGLSYMLJCRKBBD2e9Entity extends Entity {

    @NgField({
        originalDataField: 'MomNewBBID',
        dataField: 'momNewBBID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNewBBID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momNewBBID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNewBBID_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseId',
        dataField: 'momNewBBID_MomWarehouseId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomWarehouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNewBBID_MomWarehouseId: string;

    @NgField({
        originalDataField: 'MomReservoirArea',
        dataField: 'momNewBBID_MomReservoirArea',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomReservoirArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNewBBID_MomReservoirArea: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momNewBBID_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNewBBID_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomProductionPlan',
        dataField: 'momNewBBID_MomProductionPlan',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomProductionPlan',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momNewBBID_MomProductionPlan: string;

    @NgField({
        originalDataField: 'CurrentInventory',
        dataField: 'momNewBBID_CurrentInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNewBBID.MomNewBBID_CurrentInventory',
    })
    momNewBBID_CurrentInventory: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momNewBBID_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momNewBBID_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNo',
        dataField: 'momNewBBID_MomPartDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomPartDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momNewBBID_MomPartDrawingNo: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momNewBBID_MomMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momNewBBID_MomMaterialId: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momNewBBID_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momNewBBID_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseId)',
        dataField: 'momNewBBID_MomWarehouseId_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomWarehouseId_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momNewBBID_MomWarehouseId_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName(MomReservoirArea)',
        dataField: 'momNewBBID_MomReservoirArea_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomReservoirArea_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momNewBBID_MomReservoirArea_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation(MomGoodsAllocation)',
        dataField: 'momNewBBID_MomGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNewBBID.MomNewBBID_MomGoodsAllocation_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momNewBBID_MomGoodsAllocation_MomGoodsAllocation: string;

}