
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMPCJCSJWHMXEntity } from './dgmomglsympcjcsjwhmxentity';
import { BillStateF9eaEntity } from './billstatef9eaentity';
import { ProcessInstanceD06DEntity } from './processinstanced06dentity';
import { AdministrativeInfo62f5Entity } from './administrativeinfo62f5entity';
import { DgFgmPartType55cfEntity } from './dgfgmparttype55cfentity';
import { DgYjyStandardProcessEdf1Entity } from './dgyjystandardprocessedf1entity';
import { DgYjyStandardProcess43caEntity } from './dgyjystandardprocess43caentity';
import { GCJMSYMGCGLBea6Entity } from './gcjmsymgcglbea6entity';

@NgEntity({
    originalCode: "DGMOMGLSYMPCJCSJWH",
    nodeCode: "dgmomglsympcjcsjwhs",
    allowEmpty: true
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
        type: BillStateF9eaEntity
    })
    billStatus: BillStateF9eaEntity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstanceD06DEntity
    })
    processInstance: ProcessInstanceD06DEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo62f5Entity
    })
    momCreateEdit: AdministrativeInfo62f5Entity;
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