
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLDispatchOrder14b1Entity } from './dgmomgldispatchorder14b1entity';
import { GspUser383eEntity } from './gspuser383eentity';
import { GspUser25b8Entity } from './gspuser25b8entity';
import { AdministrativeInfo2e96Entity } from './administrativeinfo2e96entity';
import { DgFgmBzComponent8d83Entity } from './dgfgmbzcomponent8d83entity';
import { DGMOMGLHQYBZGL9e98Entity } from './dgmomglhqybzgl9e98entity';
import { DgYjyClassesManage27dbEntity } from './dgyjyclassesmanage27dbentity';
import { DgYjylineManagementD09fEntity } from './dgyjylinemanagementd09fentity';

@NgEntity({
    originalCode: "dispatchOrderDetail",
    nodeCode: "dispatchOrderDetails",
    allowEmpty: true
})
export class DispatchOrderDetailEntity extends Entity {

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
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'reportStatus',
        dataField: 'reportStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'WBG',
        path: 'reportStatus',
    })
    reportStatus: any;

    @NgField({
        originalDataField: 'dispatchType',
        dataField: 'dispatchType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'SDPG',
        path: 'dispatchType',
    })
    dispatchType: any;

    @NgField({
        originalDataField: 'dispatchDate',
        dataField: 'dispatchDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'dispatchDate',
        enableTimeZone: true,
    })
    dispatchDate: string;

    @NgField({
        originalDataField: 'reportDate',
        dataField: 'reportDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'reportDate',
        enableTimeZone: true,
    })
    reportDate: string;

    @NgField({
        originalDataField: 'wasteQty',
        dataField: 'wasteQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'wasteQty',
    })
    wasteQty: any;

    @NgField({
        originalDataField: 'processRemark',
        dataField: 'processRemark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'processRemark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    processRemark: string;

    @NgField({
        originalDataField: 'planDate',
        dataField: 'planDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'planDate',
        enableTimeZone: true,
    })
    planDate: string;

    @NgField({
        originalDataField: 'hasDeleted',
        dataField: 'hasDeleted',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'hasDeleted',
    })
    hasDeleted: any;

    @NgField({
        originalDataField: 'MomWorkshopld',
        dataField: 'momWorkshopld',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshopld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshopld: string;

    @NgField({
        originalDataField: 'dispatchNumber',
        dataField: 'dispatchNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'dispatchNumber',
    })
    dispatchNumber: any;

    @NgField({
        originalDataField: 'RepairQuantity',
        dataField: 'repairQuantity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'RepairQuantity',
    })
    repairQuantity: any;

    @NgField({
        originalDataField: 'planEndDate',
        dataField: 'planEndDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'planEndDate',
        enableTimeZone: true,
    })
    planEndDate: string;

    @NgField({
        originalDataField: 'reportQty',
        dataField: 'reportQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'reportQty',
    })
    reportQty: any;

    @NgField({
        originalDataField: 'weldingTaskId',
        dataField: 'weldingTaskId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'weldingTaskId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    weldingTaskId: string;

    @NgField({
        originalDataField: 'groupNo',
        dataField: 'groupNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'groupNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    groupNo: string;

    @NgField({
        originalDataField: 'sequenceNo',
        dataField: 'sequenceNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'sequenceNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    sequenceNo: string;

    @NgField({
        originalDataField: 'cuttingWayId',
        dataField: 'cuttingWayId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'cuttingWayId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    cuttingWayId: string;

    @NgField({
        originalDataField: 'balanceOrderNumber',
        dataField: 'balanceOrderNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'balanceOrderNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    balanceOrderNumber: string;

    @NgField({
        originalDataField: 'BalanceSequenceNumber',
        dataField: 'balanceSequenceNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BalanceSequenceNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    balanceSequenceNumber: string;

    @NgField({
        originalDataField: 'SettleAccountStatus',
        dataField: 'settleAccountStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'SettleAccountStatus',
    })
    settleAccountStatus: any;

    @NgField({
        originalDataField: 'centralizedLocking',
        dataField: 'centralizedLocking',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '1',
        path: 'centralizedLocking',
    })
    centralizedLocking: any;

    @NgField({
        originalDataField: 'rawMaterial',
        dataField: 'rawMaterial',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'rawMaterial',
    })
    rawMaterial: any;

    @NgField({
        originalDataField: 'apsGenerate',
        dataField: 'apsGenerate',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'apsGenerate',
    })
    apsGenerate: any;

    @NgObject({
        dataField: 'dispatchOrderId',
        originalDataField: 'dispatchOrderId',
        type: DGMOMGLDispatchOrder14b1Entity
    })
    dispatchOrderId: DGMOMGLDispatchOrder14b1Entity;
    @NgObject({
        dataField: 'dispatchWorkerId',
        originalDataField: 'dispatchWorkerId',
        type: GspUser383eEntity
    })
    dispatchWorkerId: GspUser383eEntity;
    @NgObject({
        dataField: 'reporterId',
        originalDataField: 'reporterId',
        type: GspUser25b8Entity
    })
    reporterId: GspUser25b8Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo2e96Entity
    })
    momCreateEdit: AdministrativeInfo2e96Entity;
    @NgObject({
        dataField: 'materialSpecification',
        originalDataField: 'materialSpecification',
        type: DgFgmBzComponent8d83Entity
    })
    materialSpecification: DgFgmBzComponent8d83Entity;
    @NgObject({
        dataField: 'teamId',
        originalDataField: 'teamId',
        type: DGMOMGLHQYBZGL9e98Entity
    })
    teamId: DGMOMGLHQYBZGL9e98Entity;
    @NgObject({
        dataField: 'teamClasses',
        originalDataField: 'teamClasses',
        type: DgYjyClassesManage27dbEntity
    })
    teamClasses: DgYjyClassesManage27dbEntity;
    @NgObject({
        dataField: 'productionLineId',
        originalDataField: 'productionLineId',
        type: DgYjylineManagementD09fEntity
    })
    productionLineId: DgYjylineManagementD09fEntity;
}