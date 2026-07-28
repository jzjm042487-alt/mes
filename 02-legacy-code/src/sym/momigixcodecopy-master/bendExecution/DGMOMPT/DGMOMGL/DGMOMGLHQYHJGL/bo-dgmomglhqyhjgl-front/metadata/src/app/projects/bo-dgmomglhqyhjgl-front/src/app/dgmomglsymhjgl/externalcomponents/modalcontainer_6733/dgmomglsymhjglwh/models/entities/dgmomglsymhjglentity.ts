
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLCKXX01dbEntity } from './dgmomglljjckglckxx01dbentity';
import { Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLKQXX7ed0Entity } from './dgmomglljjckglkqxx7ed0entity';
import { Modalcontainer6733dgmomglsymhjglwhAdministrativeInfoBd19Entity } from './administrativeinfobd19entity';

@NgEntity({
    originalCode: "DGMOMGLSYMHJGL",
    nodeCode: "dgmomglsymhjgls"
})
export class Modalcontainer6733dgmomglsymhjglwhDGMOMGLSYMHJGLEntity extends Entity {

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
        originalDataField: 'MomDryingMachineNumber',
        dataField: 'momDryingMachineNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDryingMachineNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDryingMachineNumber: string;

    @NgField({
        originalDataField: 'MomDryingMachineName',
        dataField: 'momDryingMachineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDryingMachineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDryingMachineName: string;

    @NgField({
        originalDataField: 'MomDryingMachineType',
        dataField: 'momDryingMachineType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDryingMachineType',
    })
    momDryingMachineType: any;

    @NgField({
        originalDataField: 'MomDryingMachineStatus',
        dataField: 'momDryingMachineStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomDryingMachineStatus',
    })
    momDryingMachineStatus: any;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momWarehouseId',
        originalDataField: 'MomWarehouseId',
        type: Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLCKXX01dbEntity
    })
    momWarehouseId: Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLCKXX01dbEntity;
    @NgObject({
        dataField: 'momReservoirAreaId',
        originalDataField: 'MomReservoirAreaId',
        type: Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLKQXX7ed0Entity
    })
    momReservoirAreaId: Modalcontainer6733dgmomglsymhjglwhDGMOMGLLJJCKGLKQXX7ed0Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer6733dgmomglsymhjglwhAdministrativeInfoBd19Entity
    })
    momCreateEdit: Modalcontainer6733dgmomglsymhjglwhAdministrativeInfoBd19Entity;
}