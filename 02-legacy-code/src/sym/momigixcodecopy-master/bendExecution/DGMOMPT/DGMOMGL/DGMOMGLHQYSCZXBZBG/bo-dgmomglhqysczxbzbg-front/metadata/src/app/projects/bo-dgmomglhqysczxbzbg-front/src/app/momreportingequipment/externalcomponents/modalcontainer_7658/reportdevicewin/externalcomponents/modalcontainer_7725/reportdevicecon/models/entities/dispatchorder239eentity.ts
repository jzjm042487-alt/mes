
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomDispatchOrder",
    nodeCode: "momDispatchOrder"
})
export class Modalcontainer7725reportdeviceconDispatchOrder239eEntity extends Entity {

    @NgField({
        originalDataField: 'MomDispatchOrder',
        dataField: 'momDispatchOrder',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrder: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momDispatchOrder_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatchOrder_ID: string;

    @NgField({
        originalDataField: 'qty',
        dataField: 'momDispatchOrder_qty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrder.MomDispatchOrder_qty',
    })
    momDispatchOrder_qty: any;

    @NgField({
        originalDataField: 'finishedNum',
        dataField: 'momDispatchOrder_finishedNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDispatchOrder.MomDispatchOrder_finishedNum',
    })
    momDispatchOrder_finishedNum: any;

    @NgField({
        originalDataField: 'projectName',
        dataField: 'momDispatchOrder_projectName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_projectName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_projectName: string;

    @NgField({
        originalDataField: 'jobNumber',
        dataField: 'momDispatchOrder_jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_jobNumber: string;

    @NgField({
        originalDataField: 'partsDrawingNumber',
        dataField: 'momDispatchOrder_partsDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_partsDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_partsDrawingNumber: string;

    @NgField({
        originalDataField: 'batchNo',
        dataField: 'momDispatchOrder_batchNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_batchNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_batchNo: string;

    @NgField({
        originalDataField: 'partsDrawingName',
        dataField: 'momDispatchOrder_partsDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_partsDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_partsDrawingName: string;

    @NgField({
        originalDataField: 'componentDrawingNumber',
        dataField: 'momDispatchOrder_componentDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_componentDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_componentDrawingNumber: string;

    @NgField({
        originalDataField: 'componentDrawingName',
        dataField: 'momDispatchOrder_componentDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatchOrder.MomDispatchOrder_componentDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momDispatchOrder_componentDrawingName: string;

}