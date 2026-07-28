
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLJCSJWH183dEntity } from './dgmomglljjckgljcsjwh183dentity';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXCaeaEntity } from './dgmomglljjckglhwxxcaeaentity';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLKQXX5596Entity } from './dgmomglljjckglkqxx5596entity';
import { Modalcontainer2114qthcrkwhAdministrativeInfo18caEntity } from './administrativeinfo18caentity';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXFF67Entity } from './dgmomglljjckglhwxxff67entity';
import { Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLKQXX2f0cEntity } from './dgmomglljjckglkqxx2f0centity';

@NgEntity({
    originalCode: "LJSLCRKMX",
    nodeCode: "ljslcrkmxs",
    allowEmpty: true
})
export class Modalcontainer2114qthcrkwhLJSLCRKMXEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomQuantity',
        dataField: 'momQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomQuantity',
    })
    momQuantity: any;

    @NgField({
        originalDataField: 'MomWorkOrderRemarks',
        dataField: 'momWorkOrderRemarks',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkOrderRemarks',

        validRules: [
            {
                type: 'maxLength',
                constraints: [4000],
                message: '最大长度为4000',
            }
        ]
    })
    momWorkOrderRemarks: string;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomAvailableStock',
    })
    momAvailableStock: any;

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
                constraints: [255],
                message: '最大长度为255',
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
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomlsAbandon',
    })
    momlsAbandon: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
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
        originalDataField: 'MomRedRush',
        dataField: 'momRedRush',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomRedRush',
    })
    momRedRush: any;

    @NgField({
        originalDataField: 'MomBorrowedAndReturned',
        dataField: 'momBorrowedAndReturned',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBorrowedAndReturned',
    })
    momBorrowedAndReturned: any;

    @NgField({
        originalDataField: 'MomBorrowedButNotReturned',
        dataField: 'momBorrowedButNotReturned',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBorrowedButNotReturned',
    })
    momBorrowedButNotReturned: any;

    @NgField({
        originalDataField: 'MomGoodsAllocationName',
        dataField: 'momGoodsAllocationName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGoodsAllocationName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momGoodsAllocationName: string;

    @NgField({
        originalDataField: 'MomReservoirAreaName',
        dataField: 'momReservoirAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReservoirAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momReservoirAreaName: string;

    @NgField({
        originalDataField: 'MomInOrOutBoundTime',
        dataField: 'momInOrOutBoundTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomInOrOutBoundTime',
        enableTimeZone: true,
    })
    momInOrOutBoundTime: string;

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
        originalDataField: 'MomLendTime',
        dataField: 'momLendTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLendTime',
    })
    momLendTime: any;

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
        originalDataField: 'MomDeductionsQty',
        dataField: 'momDeductionsQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDeductionsQty',
    })
    momDeductionsQty: any;

    @NgField({
        originalDataField: 'MomWarehousingType',
        dataField: 'momWarehousingType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomWarehousingType',
    })
    momWarehousingType: any;

    @NgField({
        originalDataField: 'MomWeldedParts',
        dataField: 'momWeldedParts',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeldedParts',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWeldedParts: string;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomComponentDrawing',
        dataField: 'momComponentDrawing',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentDrawing',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momComponentDrawing: string;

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
        originalDataField: 'MomBakingCount',
        dataField: 'momBakingCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBakingCount',
    })
    momBakingCount: any;

    @NgField({
        originalDataField: 'MomOutboundId',
        dataField: 'momOutboundId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOutboundId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOutboundId: string;

    @NgField({
        originalDataField: 'MomInitialQty',
        dataField: 'momInitialQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomInitialQty',
    })
    momInitialQty: any;

    @NgObject({
        dataField: 'momMaterialId',
        originalDataField: 'MomMaterialId',
        type: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLJCSJWH183dEntity
    })
    momMaterialId: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLJCSJWH183dEntity;
    @NgObject({
        dataField: 'momGoodsAllocation',
        originalDataField: 'MomGoodsAllocation',
        type: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXCaeaEntity
    })
    momGoodsAllocation: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXCaeaEntity;
    @NgObject({
        dataField: 'momReservoirArea',
        originalDataField: 'MomReservoirArea',
        type: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLKQXX5596Entity
    })
    momReservoirArea: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLKQXX5596Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer2114qthcrkwhAdministrativeInfo18caEntity
    })
    momCreateEdit: Modalcontainer2114qthcrkwhAdministrativeInfo18caEntity;
    @NgObject({
        dataField: 'momTranshipmentHW',
        originalDataField: 'MomTranshipmentHW',
        type: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXFF67Entity
    })
    momTranshipmentHW: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLHWXXFF67Entity;
    @NgObject({
        dataField: 'momTranshipmentKQ',
        originalDataField: 'MomTranshipmentKQ',
        type: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLKQXX2f0cEntity
    })
    momTranshipmentKQ: Modalcontainer2114qthcrkwhDGMOMGLLJJCKGLKQXX2f0cEntity;
}