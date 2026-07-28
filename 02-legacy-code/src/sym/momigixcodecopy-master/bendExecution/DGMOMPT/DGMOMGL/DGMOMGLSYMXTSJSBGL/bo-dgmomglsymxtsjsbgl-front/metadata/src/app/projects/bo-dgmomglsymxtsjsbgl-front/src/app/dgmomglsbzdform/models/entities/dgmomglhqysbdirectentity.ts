
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { BillState29bcEntity } from './billstate29bcentity';
import { ProcessInstanceB519Entity } from './processinstanceb519entity';

@NgEntity({
    originalCode: "DGMOMGLHqySBDirect",
    nodeCode: "dgmomglHqySBDirects",
    allowEmpty: true
})
export class DGMOMGLHqySBDirectEntity extends Entity {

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
        originalDataField: 'MomWorkOrder',
        dataField: 'momWorkOrder',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkOrder',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momWorkOrder: string;

    @NgField({
        originalDataField: 'MomStatisticalDi',
        dataField: 'momStatisticalDi',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStatisticalDi',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momStatisticalDi: string;

    @NgField({
        originalDataField: 'MomInfoMaterial1',
        dataField: 'momInfoMaterial1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInfoMaterial1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momInfoMaterial1: string;

    @NgField({
        originalDataField: 'MomInfoMaterial2',
        dataField: 'momInfoMaterial2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInfoMaterial2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momInfoMaterial2: string;

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillState29bcEntity
    })
    billStatus: BillState29bcEntity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstanceB519Entity
    })
    processInstance: ProcessInstanceB519Entity;
}