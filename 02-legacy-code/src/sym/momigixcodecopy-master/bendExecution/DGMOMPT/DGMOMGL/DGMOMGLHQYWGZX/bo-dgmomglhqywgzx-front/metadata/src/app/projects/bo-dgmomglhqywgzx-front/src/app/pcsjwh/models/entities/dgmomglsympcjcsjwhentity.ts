
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMPCJCSJWHMXEntity } from './dgmomglsympcjcsjwhmxentity';
import { BillState13b5Entity } from './billstate13b5entity';
import { ProcessInstanceE27bEntity } from './processinstancee27bentity';
import { AdministrativeInfoE91bEntity } from './administrativeinfoe91bentity';
import { DgFgmPartType55cfEntity } from './dgfgmparttype55cfentity';
import { DgYjyStandardProcessEdf1Entity } from './dgyjystandardprocessedf1entity';
import { DgYjyStandardProcess43caEntity } from './dgyjystandardprocess43caentity';
import { GCJMSYMGCGLBea6Entity } from './gcjmsymgcglbea6entity';

@NgEntity({
    originalCode: "DGMOMGLSYMPCJCSJWH",
    nodeCode: "dgmomglsympcjcsjwhs"
})
export class DGMOMGLSYMPCJCSJWHEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'momProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momProcessName: string;

    @NgField({
        originalDataField: 'MomProductTime',
        dataField: 'momProductTime',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProductTime',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProductTime: string;

    @NgList({
        dataField: 'dgmomglsympcjcsjwhmxs',
        originalDataField: '',
        type: DGMOMGLSYMPCJCSJWHMXEntity

    })

    dgmomglsympcjcsjwhmxs: EntityList<DGMOMGLSYMPCJCSJWHMXEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillState13b5Entity
    })
    billStatus: BillState13b5Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstanceE27bEntity
    })
    processInstance: ProcessInstanceE27bEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoE91bEntity
    })
    momCreateEdit: AdministrativeInfoE91bEntity;
    @NgObject({
        dataField: 'momPartType',
        originalDataField: 'MomPartType',
        type: DgFgmPartType55cfEntity
    })
    momPartType: DgFgmPartType55cfEntity;
    @NgObject({
        dataField: 'momStartProcess',
        originalDataField: 'MomStartProcess',
        type: DgYjyStandardProcessEdf1Entity
    })
    momStartProcess: DgYjyStandardProcessEdf1Entity;
    @NgObject({
        dataField: 'momEndProcess',
        originalDataField: 'MomEndProcess',
        type: DgYjyStandardProcess43caEntity
    })
    momEndProcess: DgYjyStandardProcess43caEntity;
    @NgObject({
        dataField: 'momWorkShopId',
        originalDataField: 'MomWorkShopId',
        type: GCJMSYMGCGLBea6Entity
    })
    momWorkShopId: GCJMSYMGCGLBea6Entity;
}