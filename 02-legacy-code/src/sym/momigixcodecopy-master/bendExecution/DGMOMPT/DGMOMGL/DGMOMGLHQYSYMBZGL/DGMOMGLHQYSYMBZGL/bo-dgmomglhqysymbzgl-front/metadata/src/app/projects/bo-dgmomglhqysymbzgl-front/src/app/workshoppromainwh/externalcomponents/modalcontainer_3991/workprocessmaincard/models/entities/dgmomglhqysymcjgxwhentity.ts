
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer3991workprocessmaincardDGMOMGLCJGXWHSEntity } from './dgmomglcjgxwhsentity';
import { Modalcontainer3991workprocessmaincardAdministrativeInfoC437Entity } from './administrativeinfoc437entity';

@NgEntity({
    originalCode: "DGMOMGLHQYSYMCJGXWH",
    nodeCode: "dgmomglhqysymcjgxwhs"
})
export class Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHEntity extends Entity {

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
        originalDataField: 'ProcessCode',
        dataField: 'processCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    processCode: string;

    @NgField({
        originalDataField: 'ProcessName',
        dataField: 'processName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    processName: string;

    @NgField({
        originalDataField: 'WorkHourMin',
        dataField: 'workHourMin',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WorkHourMin',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    workHourMin: string;

    @NgField({
        originalDataField: 'WorkHourMincoefficient',
        dataField: 'workHourMincoefficient',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WorkHourMincoefficient',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    workHourMincoefficient: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgList({
        dataField: 'dgmomglcjgxwhss',
        originalDataField: '',
        type: Modalcontainer3991workprocessmaincardDGMOMGLCJGXWHSEntity

    })

    dgmomglcjgxwhss: EntityList<Modalcontainer3991workprocessmaincardDGMOMGLCJGXWHSEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer3991workprocessmaincardAdministrativeInfoC437Entity
    })
    momCreateEdit: Modalcontainer3991workprocessmaincardAdministrativeInfoC437Entity;
}