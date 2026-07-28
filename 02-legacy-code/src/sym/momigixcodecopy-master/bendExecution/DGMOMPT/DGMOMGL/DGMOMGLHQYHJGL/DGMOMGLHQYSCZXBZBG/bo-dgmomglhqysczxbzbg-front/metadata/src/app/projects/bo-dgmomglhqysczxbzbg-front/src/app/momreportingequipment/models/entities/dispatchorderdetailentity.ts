
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLDispatchOrder14b1Entity } from './dgmomgldispatchorder14b1entity';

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
        originalDataField: 'ReportingEquipment',
        dataField: 'reportingEquipment',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ReportingEquipment',
    })
    reportingEquipment: any;

    @NgField({
        originalDataField: 'BinBarCode',
        dataField: 'binBarCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BinBarCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    binBarCode: string;

    @NgField({
        originalDataField: 'BinBarType',
        dataField: 'binBarType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BinBarType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    binBarType: string;

    @NgField({
        originalDataField: 'loadingQuantity',
        dataField: 'loadingQuantity',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'loadingQuantity',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    loadingQuantity: string;

    @NgField({
        originalDataField: 'ActualReport',
        dataField: 'actualReport',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ActualReport',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    actualReport: string;

    @NgField({
        originalDataField: 'productionLineInfo',
        dataField: 'productionLineInfo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'productionLineInfo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [5000],
                message: '最大长度为5000',
            }
        ]
    })
    productionLineInfo: string;

    @NgField({
        originalDataField: 'productionLineName',
        dataField: 'productionLineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'productionLineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    productionLineName: string;

    @NgField({
        originalDataField: 'executeProcess',
        dataField: 'executeProcess',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'executeProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    executeProcess: string;

    @NgField({
        originalDataField: 'productionLineCode',
        dataField: 'productionLineCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'productionLineCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    productionLineCode: string;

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
        originalDataField: 'planDate',
        dataField: 'planDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'planDate',
        enableTimeZone: true,
    })
    planDate: string;

    @NgField({
        originalDataField: 'dispatchNumber',
        dataField: 'dispatchNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'dispatchNumber',
    })
    dispatchNumber: any;

    @NgField({
        originalDataField: 'reportQty',
        dataField: 'reportQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'reportQty',
    })
    reportQty: any;

    @NgField({
        originalDataField: 'reportCode',
        dataField: 'reportCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'reportCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    reportCode: string;

    @NgObject({
        dataField: 'dispatchOrderId',
        originalDataField: 'dispatchOrderId',
        type: DGMOMGLDispatchOrder14b1Entity
    })
    dispatchOrderId: DGMOMGLDispatchOrder14b1Entity;
}