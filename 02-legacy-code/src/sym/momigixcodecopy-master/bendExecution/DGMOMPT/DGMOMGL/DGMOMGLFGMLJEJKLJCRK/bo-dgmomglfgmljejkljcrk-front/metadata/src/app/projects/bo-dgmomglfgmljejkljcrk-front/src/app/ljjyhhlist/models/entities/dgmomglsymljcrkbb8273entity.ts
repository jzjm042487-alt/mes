
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomOldBBID",
    nodeCode: "momOldBBID"
})
export class DGMOMGLSYMLJCRKBB8273Entity extends Entity {

    @NgField({
        originalDataField: 'MomOldBBID',
        dataField: 'momOldBBID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOldBBID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momOldBBID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOldBBID_ID: string;

    @NgField({
        originalDataField: 'MomWarehouseId',
        dataField: 'momOldBBID_MomWarehouseId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomWarehouseId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOldBBID_MomWarehouseId: string;

    @NgField({
        originalDataField: 'MomReservoirArea',
        dataField: 'momOldBBID_MomReservoirArea',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomReservoirArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOldBBID_MomReservoirArea: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation',
        dataField: 'momOldBBID_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOldBBID_MomGoodsAllocation: string;

    @NgField({
        originalDataField: 'MomProductionPlan',
        dataField: 'momOldBBID_MomProductionPlan',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomProductionPlan',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOldBBID_MomProductionPlan: string;

    @NgField({
        originalDataField: 'MomPartList',
        dataField: 'momOldBBID_MomPartList',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomPartList',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momOldBBID_MomPartList: string;

    @NgField({
        originalDataField: 'CurrentInventory',
        dataField: 'momOldBBID_CurrentInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOldBBID.MomOldBBID_CurrentInventory',
    })
    momOldBBID_CurrentInventory: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momOldBBID_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOldBBID_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNo',
        dataField: 'momOldBBID_MomPartDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomPartDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOldBBID_MomPartDrawingNo: string;

    @NgField({
        originalDataField: 'MomBJGUID',
        dataField: 'momOldBBID_MomBJGUID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomBJGUID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOldBBID_MomBJGUID: string;

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momOldBBID_MomMaterialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOldBBID_MomMaterialId: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momOldBBID_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOldBBID_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomWarehouseName(MomWarehouseId)',
        dataField: 'momOldBBID_MomWarehouseId_MomWarehouseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomWarehouseId_MomWarehouseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOldBBID_MomWarehouseId_MomWarehouseName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName(MomReservoirArea)',
        dataField: 'momOldBBID_MomReservoirArea_MomReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomReservoirArea_MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momOldBBID_MomReservoirArea_MomReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomGoodsAllocation(MomGoodsAllocation)',
        dataField: 'momOldBBID_MomGoodsAllocation_MomGoodsAllocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOldBBID.MomOldBBID_MomGoodsAllocation_MomGoodsAllocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momOldBBID_MomGoodsAllocation_MomGoodsAllocation: string;

}