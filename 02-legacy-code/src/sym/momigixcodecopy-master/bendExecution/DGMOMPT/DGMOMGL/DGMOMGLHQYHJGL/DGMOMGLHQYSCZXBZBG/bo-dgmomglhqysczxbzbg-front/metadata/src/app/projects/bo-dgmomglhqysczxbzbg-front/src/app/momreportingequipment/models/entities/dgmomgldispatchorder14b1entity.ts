
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "dispatchOrderId",
    nodeCode: "dispatchOrderId"
})
export class DGMOMGLDispatchOrder14b1Entity extends Entity {

    @NgField({
        originalDataField: 'dispatchOrderId',
        dataField: 'dispatchOrderId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    dispatchOrderId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'dispatchOrderId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    dispatchOrderId_ID: string;

    @NgField({
        originalDataField: 'batchNo',
        dataField: 'dispatchOrderId_batchNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_batchNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_batchNo: string;

    @NgField({
        originalDataField: 'qty',
        dataField: 'dispatchOrderId_qty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'dispatchOrderId.dispatchOrderId_qty',
    })
    dispatchOrderId_qty: any;

    @NgField({
        originalDataField: 'finishedNum',
        dataField: 'dispatchOrderId_finishedNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'dispatchOrderId.dispatchOrderId_finishedNum',
    })
    dispatchOrderId_finishedNum: any;

    @NgField({
        originalDataField: 'projectName',
        dataField: 'dispatchOrderId_projectName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_projectName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_projectName: string;

    @NgField({
        originalDataField: 'jobNumber',
        dataField: 'dispatchOrderId_jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_jobNumber: string;

    @NgField({
        originalDataField: 'partsDrawingNumber',
        dataField: 'dispatchOrderId_partsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_partsDrawingNumber: string;

    @NgField({
        originalDataField: 'partsDrawingName',
        dataField: 'dispatchOrderId_partsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_partsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_partsDrawingName: string;

    @NgField({
        originalDataField: 'componentDrawingNumber',
        dataField: 'dispatchOrderId_componentDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_componentDrawingNumber: string;

    @NgField({
        originalDataField: 'componentDrawingName',
        dataField: 'dispatchOrderId_componentDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_componentDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_componentDrawingName: string;

    @NgField({
        originalDataField: 'processName',
        dataField: 'dispatchOrderId_processName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_processName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_processName: string;

    @NgField({
        originalDataField: 'processContent',
        dataField: 'dispatchOrderId_processContent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_processContent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    dispatchOrderId_processContent: string;

    @NgField({
        originalDataField: 'processNo',
        dataField: 'dispatchOrderId_processNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_processNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    dispatchOrderId_processNo: string;

    @NgField({
        originalDataField: 'processSerialNumber',
        dataField: 'dispatchOrderId_processSerialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'dispatchOrderId.dispatchOrderId_processSerialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [10],
                message: '最大长度为10',
            }
        ]
    })
    dispatchOrderId_processSerialNumber: string;

}