
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMHQYBZBGDMXEntity } from './dgmomhqybzbgdmxentity';
import { DispatchOrder239eEntity } from './dispatchorder239eentity';
import { DispatchOrderDetail06ceEntity } from './dispatchorderdetail06ceentity';
import { DgFgmPartTypeCCe2Entity } from './dgfgmparttypecce2entity';
import { ComponentBatchOrder8572Entity } from './componentbatchorder8572entity';
import { DgYjyClassesManageD889Entity } from './dgyjyclassesmanaged889entity';
import { DGMOMGLSYMXTSJSBTZ629cEntity } from './dgmomglsymxtsjsbtz629centity';

@NgEntity({
    originalCode: "DGMOMGLSCZXBZBG",
    nodeCode: "dgmomglsczxbzbgs"
})
export class DGMOMGLSCZXBZBGEntity extends Entity {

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
        originalDataField: 'MomEndTime',
        dataField: 'momEndTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomEndTime',
        enableTimeZone: true,
    })
    momEndTime: string;

    @NgField({
        originalDataField: 'MomTotalHours',
        dataField: 'momTotalHours',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomTotalHours',
    })
    momTotalHours: any;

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
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlsAbandon',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlsAbandon: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgList({
        dataField: 'dgmomhqybzbgdmxs',
        originalDataField: '',
        type: DGMOMHQYBZBGDMXEntity

    })

    dgmomhqybzbgdmxs: EntityList<DGMOMHQYBZBGDMXEntity>;
    @NgObject({
        dataField: 'momDispatchOrder',
        originalDataField: 'MomDispatchOrder',
        type: DispatchOrder239eEntity
    })
    momDispatchOrder: DispatchOrder239eEntity;
    @NgObject({
        dataField: 'momDispatchOrderDetail',
        originalDataField: 'MomDispatchOrderDetail',
        type: DispatchOrderDetail06ceEntity
    })
    momDispatchOrderDetail: DispatchOrderDetail06ceEntity;
    @NgObject({
        dataField: 'momPartID',
        originalDataField: 'MomPartID',
        type: DgFgmPartTypeCCe2Entity
    })
    momPartID: DgFgmPartTypeCCe2Entity;
    @NgObject({
        dataField: 'momPartOrder',
        originalDataField: 'MomPartOrder',
        type: ComponentBatchOrder8572Entity
    })
    momPartOrder: ComponentBatchOrder8572Entity;
    @NgObject({
        dataField: 'momClassesId',
        originalDataField: 'MomClassesId',
        type: DgYjyClassesManageD889Entity
    })
    momClassesId: DgYjyClassesManageD889Entity;
    @NgObject({
        dataField: 'momDeviceId',
        originalDataField: 'MomDeviceId',
        type: DGMOMGLSYMXTSJSBTZ629cEntity
    })
    momDeviceId: DGMOMGLSYMXTSJSBTZ629cEntity;
}