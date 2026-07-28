
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomDispatchOrderDetail",
    nodeCode: "momDispatchOrderDetail"
})
export class Modalcontainer7725reportdeviceconDispatchOrderDetail06ceEntity extends Entity {

    @NgField({
        originalDataField: 'MomDispatchOrderDetail',
        dataField: 'momDispatchOrderDetail',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momDispatchOrderDetail_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_ID: string;

    @NgField({
        originalDataField: 'dispatchOrderId',
        dataField: 'momDispatchOrderDetail_dispatchOrderId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId: string;

    @NgField({
        originalDataField: 'planDate',
        dataField: 'momDispatchOrderDetail_planDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_planDate',
        enableTimeZone: true,
    })
    momDispatchOrderDetail_planDate: string;

    @NgField({
        originalDataField: 'dispatchNumber',
        dataField: 'momDispatchOrderDetail_dispatchNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchNumber',
    })
    momDispatchOrderDetail_dispatchNumber: any;

    @NgField({
        originalDataField: 'materialSpecification',
        dataField: 'momDispatchOrderDetail_materialSpecification',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_materialSpecification: string;

    @NgField({
        originalDataField: 'teamId',
        dataField: 'momDispatchOrderDetail_teamId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_teamId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_teamId: string;

    @NgField({
        originalDataField: 'planEndDate',
        dataField: 'momDispatchOrderDetail_planEndDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_planEndDate',
        enableTimeZone: true,
    })
    momDispatchOrderDetail_planEndDate: string;

    @NgField({
        originalDataField: 'reportQty',
        dataField: 'momDispatchOrderDetail_reportQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_reportQty',
    })
    momDispatchOrderDetail_reportQty: any;

    @NgField({
        originalDataField: 'ID(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_ID: string;

    @NgField({
        originalDataField: 'batchNo(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_batchNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_batchNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_batchNo: string;

    @NgField({
        originalDataField: 'jobNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_jobNumber: string;

    @NgField({
        originalDataField: 'partsDrawingNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber: string;

    @NgField({
        originalDataField: 'componentDrawingNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber: string;

    @NgField({
        originalDataField: 'componentDrawingName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_componentDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_componentDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_componentDrawingName: string;

    @NgField({
        originalDataField: 'processName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_processName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_processName: string;

    @NgField({
        originalDataField: 'processContent(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_processContent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processContent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_processContent: string;

    @NgField({
        originalDataField: 'processSerialNumber(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_processSerialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_processSerialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [10],
                message: '最大长度为10',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_processSerialNumber: string;

    @NgField({
        originalDataField: 'singleManHour(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_singleManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_singleManHour',
    })
    momDispatchOrderDetail_dispatchOrderId_singleManHour: any;

    @NgField({
        originalDataField: 'quasiManHour(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_quasiManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_quasiManHour',
    })
    momDispatchOrderDetail_dispatchOrderId_quasiManHour: any;

    @NgField({
        originalDataField: 'baseTotalManHour(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_baseTotalManHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour',
    })
    momDispatchOrderDetail_dispatchOrderId_baseTotalManHour: any;

    @NgField({
        originalDataField: 'beginDate(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_beginDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_beginDate',
        enableTimeZone: true,
    })
    momDispatchOrderDetail_dispatchOrderId_beginDate: string;

    @NgField({
        originalDataField: 'endDate(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_endDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_endDate',
        enableTimeZone: true,
    })
    momDispatchOrderDetail_dispatchOrderId_endDate: string;

    @NgField({
        originalDataField: 'ID(reporterId)',
        dataField: 'momDispatchOrderDetail_reporterId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_reporterId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_reporterId_ID: string;

    @NgField({
        originalDataField: 'MomSpecification(materialSpecification)',
        dataField: 'momDispatchOrderDetail_materialSpecification_MomSpecification',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_materialSpecification_MomSpecification',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momDispatchOrderDetail_materialSpecification_MomSpecification: string;

    @NgField({
        originalDataField: 'ID(teamId)',
        dataField: 'momDispatchOrderDetail_teamId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_teamId_ID: string;

    @NgField({
        originalDataField: 'MomTeamName(teamId)',
        dataField: 'momDispatchOrderDetail_teamId_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_teamId_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_teamId_MomTeamName: string;

    @NgField({
        originalDataField: 'ID(teamClasses)',
        dataField: 'momDispatchOrderDetail_teamClasses_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_teamClasses_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrderDetail_teamClasses_ID: string;

    @NgField({
        originalDataField: 'projectName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_projectName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_projectName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_projectName: string;

    @NgField({
        originalDataField: 'partsDrawingName(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_partsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_partsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrderDetail_dispatchOrderId_partsDrawingName: string;

    @NgField({
        originalDataField: 'qty(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_qty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_qty',
    })
    momDispatchOrderDetail_dispatchOrderId_qty: any;

    @NgField({
        originalDataField: 'finishedNum(dispatchOrderId)',
        dataField: 'momDispatchOrderDetail_dispatchOrderId_finishedNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrderDetail.MomDispatchOrderDetail_dispatchOrderId_finishedNum',
    })
    momDispatchOrderDetail_dispatchOrderId_finishedNum: any;

}