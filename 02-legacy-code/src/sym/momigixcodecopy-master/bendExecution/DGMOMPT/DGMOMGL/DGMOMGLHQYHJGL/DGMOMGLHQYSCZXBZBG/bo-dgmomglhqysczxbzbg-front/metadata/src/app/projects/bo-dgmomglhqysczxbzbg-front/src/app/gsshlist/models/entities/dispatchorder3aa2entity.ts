
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomDispatcherOrderId",
    nodeCode: "momDispatcherOrderId"
})
export class DispatchOrder3aa2Entity extends Entity {

    @NgField({
        originalDataField: 'MomDispatcherOrderId',
        dataField: 'momDispatcherOrderId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatcherOrderId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momDispatcherOrderId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatcherOrderId_ID: string;

    @NgField({
        originalDataField: 'batchComponentOrderId',
        dataField: 'momDispatcherOrderId_batchComponentOrderId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_batchComponentOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_batchComponentOrderId: string;

    @NgField({
        originalDataField: 'partOrderPlanId',
        dataField: 'momDispatcherOrderId_partOrderPlanId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_partOrderPlanId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momDispatcherOrderId_partOrderPlanId: string;

    @NgField({
        originalDataField: 'materialId',
        dataField: 'momDispatcherOrderId_materialId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_materialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatcherOrderId_materialId: string;

    @NgField({
        originalDataField: 'componentGid',
        dataField: 'momDispatcherOrderId_componentGid',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_componentGid',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_componentGid: string;

    @NgField({
        originalDataField: 'routingDetailId',
        dataField: 'momDispatcherOrderId_routingDetailId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_routingDetailId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_routingDetailId: string;

    @NgField({
        originalDataField: 'weldingTaskId',
        dataField: 'momDispatcherOrderId_weldingTaskId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_weldingTaskId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_weldingTaskId: string;

    @NgField({
        originalDataField: 'batchNo',
        dataField: 'momDispatcherOrderId_batchNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_batchNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_batchNo: string;

    @NgField({
        originalDataField: 'qty',
        dataField: 'momDispatcherOrderId_qty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_qty',
    })
    momDispatcherOrderId_qty: any;

    @NgField({
        originalDataField: 'finishedNum',
        dataField: 'momDispatcherOrderId_finishedNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_finishedNum',
    })
    momDispatcherOrderId_finishedNum: any;

    @NgField({
        originalDataField: 'wasteQty',
        dataField: 'momDispatcherOrderId_wasteQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_wasteQty',
    })
    momDispatcherOrderId_wasteQty: any;

    @NgField({
        originalDataField: 'jobNumber',
        dataField: 'momDispatcherOrderId_jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_jobNumber: string;

    @NgField({
        originalDataField: 'partsDrawingNumber',
        dataField: 'momDispatcherOrderId_partsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_partsDrawingNumber: string;

    @NgField({
        originalDataField: 'partsDrawingName',
        dataField: 'momDispatcherOrderId_partsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_partsDrawingName: string;

    @NgField({
        originalDataField: 'componentDrawingNumber',
        dataField: 'momDispatcherOrderId_componentDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_componentDrawingNumber: string;

    @NgField({
        originalDataField: 'componentDrawingName',
        dataField: 'momDispatcherOrderId_componentDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_componentDrawingName: string;

    @NgField({
        originalDataField: 'processName',
        dataField: 'momDispatcherOrderId_processName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_processName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momDispatcherOrderId_processName: string;

    @NgField({
        originalDataField: 'processContent',
        dataField: 'momDispatcherOrderId_processContent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_processContent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momDispatcherOrderId_processContent: string;

    @NgField({
        originalDataField: 'processNo',
        dataField: 'momDispatcherOrderId_processNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_processNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatcherOrderId_processNo: string;

    @NgField({
        originalDataField: 'processSerialNumber',
        dataField: 'momDispatcherOrderId_processSerialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_processSerialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [10],
                message: '最大长度为10',
            }
        ]
    })
    momDispatcherOrderId_processSerialNumber: string;

    @NgField({
        originalDataField: 'singleManHour',
        dataField: 'momDispatcherOrderId_singleManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_singleManHour',
    })
    momDispatcherOrderId_singleManHour: any;

    @NgField({
        originalDataField: 'quasiManHour',
        dataField: 'momDispatcherOrderId_quasiManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_quasiManHour',
    })
    momDispatcherOrderId_quasiManHour: any;

    @NgField({
        originalDataField: 'baseTotalManHour',
        dataField: 'momDispatcherOrderId_baseTotalManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_baseTotalManHour',
    })
    momDispatcherOrderId_baseTotalManHour: any;

    @NgField({
        originalDataField: 'beginDate',
        dataField: 'momDispatcherOrderId_beginDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_beginDate',
        enableTimeZone: true,
    })
    momDispatcherOrderId_beginDate: string;

    @NgField({
        originalDataField: 'endDate',
        dataField: 'momDispatcherOrderId_endDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDispatcherOrderId.MomDispatcherOrderId_endDate',
        enableTimeZone: true,
    })
    momDispatcherOrderId_endDate: string;

}