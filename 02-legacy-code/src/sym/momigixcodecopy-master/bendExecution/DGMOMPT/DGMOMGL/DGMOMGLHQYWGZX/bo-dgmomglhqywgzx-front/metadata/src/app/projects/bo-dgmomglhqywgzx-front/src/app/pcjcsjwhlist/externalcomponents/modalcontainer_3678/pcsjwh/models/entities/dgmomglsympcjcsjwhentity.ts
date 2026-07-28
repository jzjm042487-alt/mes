
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHMXEntity } from './dgmomglsympcjcsjwhmxentity';
import { Modalcontainer3678pcsjwhBillState13b5Entity } from './billstate13b5entity';
import { Modalcontainer3678pcsjwhProcessInstanceE27bEntity } from './processinstancee27bentity';
import { Modalcontainer3678pcsjwhAdministrativeInfoE91bEntity } from './administrativeinfoe91bentity';
import { Modalcontainer3678pcsjwhDgFgmPartType55cfEntity } from './dgfgmparttype55cfentity';
import { Modalcontainer3678pcsjwhDgYjyStandardProcessEdf1Entity } from './dgyjystandardprocessedf1entity';
import { Modalcontainer3678pcsjwhDgYjyStandardProcess43caEntity } from './dgyjystandardprocess43caentity';
import { Modalcontainer3678pcsjwhGCJMSYMGCGLBea6Entity } from './gcjmsymgcglbea6entity';

@NgEntity({
    originalCode: "DGMOMGLSYMPCJCSJWH",
    nodeCode: "dgmomglsympcjcsjwhs"
})
export class Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHEntity extends Entity {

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
        type: Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHMXEntity

    })

    dgmomglsympcjcsjwhmxs: EntityList<Modalcontainer3678pcsjwhDGMOMGLSYMPCJCSJWHMXEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: Modalcontainer3678pcsjwhBillState13b5Entity
    })
    billStatus: Modalcontainer3678pcsjwhBillState13b5Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: Modalcontainer3678pcsjwhProcessInstanceE27bEntity
    })
    processInstance: Modalcontainer3678pcsjwhProcessInstanceE27bEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer3678pcsjwhAdministrativeInfoE91bEntity
    })
    momCreateEdit: Modalcontainer3678pcsjwhAdministrativeInfoE91bEntity;
    @NgObject({
        dataField: 'momPartType',
        originalDataField: 'MomPartType',
        type: Modalcontainer3678pcsjwhDgFgmPartType55cfEntity
    })
    momPartType: Modalcontainer3678pcsjwhDgFgmPartType55cfEntity;
    @NgObject({
        dataField: 'momStartProcess',
        originalDataField: 'MomStartProcess',
        type: Modalcontainer3678pcsjwhDgYjyStandardProcessEdf1Entity
    })
    momStartProcess: Modalcontainer3678pcsjwhDgYjyStandardProcessEdf1Entity;
    @NgObject({
        dataField: 'momEndProcess',
        originalDataField: 'MomEndProcess',
        type: Modalcontainer3678pcsjwhDgYjyStandardProcess43caEntity
    })
    momEndProcess: Modalcontainer3678pcsjwhDgYjyStandardProcess43caEntity;
    @NgObject({
        dataField: 'momWorkShopId',
        originalDataField: 'MomWorkShopId',
        type: Modalcontainer3678pcsjwhGCJMSYMGCGLBea6Entity
    })
    momWorkShopId: Modalcontainer3678pcsjwhGCJMSYMGCGLBea6Entity;
}