
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer7725reportdeviceconDGMOMHQYBZBGDMXEntity } from './dgmomhqybzbgdmxentity';
import { Modalcontainer7725reportdeviceconDispatchOrder239eEntity } from './dispatchorder239eentity';
import { Modalcontainer7725reportdeviceconDispatchOrderDetail06ceEntity } from './dispatchorderdetail06ceentity';
import { Modalcontainer7725reportdeviceconDgYjylineManagement6524Entity } from './dgyjylinemanagement6524entity';

@NgEntity({
    originalCode: "DGMOMGLSCZXBZBG",
    nodeCode: "dgmomglsczxbzbgs"
})
export class Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGEntity extends Entity {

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
                constraints: [5000],
                message: '最大长度为5000',
            }
        ]
    })
    executeProcess: string;

    @NgField({
        originalDataField: 'ReportingEquipment',
        dataField: 'reportingEquipment',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ReportingEquipment',
    })
    reportingEquipment: any;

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
        originalDataField: 'MomBinBarCode',
        dataField: 'momBinBarCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBinBarCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBinBarCode: string;

    @NgField({
        originalDataField: 'MomCompletedQuantNo',
        dataField: 'momCompletedQuantNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompletedQuantNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCompletedQuantNo: string;

    @NgField({
        originalDataField: 'UUID',
        dataField: 'uuid',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'UUID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    uuid: string;

    @NgField({
        originalDataField: 'MomSettlementState',
        dataField: 'momSettlementState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomSettlementState',
    })
    momSettlementState: any;

    @NgField({
        originalDataField: 'MomSynchronizationStatus',
        dataField: 'momSynchronizationStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomSynchronizationStatus',
    })
    momSynchronizationStatus: any;

    @NgField({
        originalDataField: 'MomFailureReason',
        dataField: 'momFailureReason',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomFailureReason',
    })
    momFailureReason: any;

    @NgField({
        originalDataField: 'MomPeportingWorker',
        dataField: 'momPeportingWorker',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPeportingWorker',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPeportingWorker: string;

    @NgField({
        originalDataField: 'MomEndTime',
        dataField: 'momEndTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomEndTime',
        enableTimeZone: true,
    })
    momEndTime: string;

    @NgField({
        originalDataField: 'MomReportingEquipment',
        dataField: 'momReportingEquipment',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomReportingEquipment',
    })
    momReportingEquipment: any;

    @NgList({
        dataField: 'dgmomhqybzbgdmxs',
        originalDataField: '',
        type: Modalcontainer7725reportdeviceconDGMOMHQYBZBGDMXEntity

    })

    dgmomhqybzbgdmxs: EntityList<Modalcontainer7725reportdeviceconDGMOMHQYBZBGDMXEntity>;
    @NgObject({
        dataField: 'momDispatchOrder',
        originalDataField: 'MomDispatchOrder',
        type: Modalcontainer7725reportdeviceconDispatchOrder239eEntity
    })
    momDispatchOrder: Modalcontainer7725reportdeviceconDispatchOrder239eEntity;
    @NgObject({
        dataField: 'momDispatchOrderDetail',
        originalDataField: 'MomDispatchOrderDetail',
        type: Modalcontainer7725reportdeviceconDispatchOrderDetail06ceEntity
    })
    momDispatchOrderDetail: Modalcontainer7725reportdeviceconDispatchOrderDetail06ceEntity;
    @NgObject({
        dataField: 'momProductionLine',
        originalDataField: 'MomProductionLine',
        type: Modalcontainer7725reportdeviceconDgYjylineManagement6524Entity
    })
    momProductionLine: Modalcontainer7725reportdeviceconDgYjylineManagement6524Entity;
}