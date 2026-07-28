
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4102hqysdgspzcardHQYSDGSPZMXEntity } from './hqysdgspzmxentity';
import { Modalcontainer4102hqysdgspzcardGCJMSYMGCGL5ca2Entity } from './gcjmsymgcgl5ca2entity';
import { Modalcontainer4102hqysdgspzcardAdministrativeInfoE481Entity } from './administrativeinfoe481entity';

@NgEntity({
    originalCode: "DGMOMGLHQYSDGSPZ",
    nodeCode: "dgmomglhqysdgspzs"
})
export class Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZEntity extends Entity {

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
        originalDataField: 'Type',
        dataField: 'type',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'Type',
    })
    type: any;

    @NgField({
        originalDataField: 'WorkingDays',
        dataField: 'workingDays',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'WorkingDays',
    })
    workingDays: any;

    @NgField({
        originalDataField: 'NumberOfWorkers',
        dataField: 'numberOfWorkers',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'NumberOfWorkers',
    })
    numberOfWorkers: any;

    @NgField({
        originalDataField: 'DailyWorkingHours',
        dataField: 'dailyWorkingHours',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'DailyWorkingHours',
    })
    dailyWorkingHours: any;

    @NgField({
        originalDataField: 'Coefficient1',
        dataField: 'coefficient1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Coefficient1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    coefficient1: string;

    @NgField({
        originalDataField: 'Coefficient2',
        dataField: 'coefficient2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Coefficient2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    coefficient2: string;

    @NgField({
        originalDataField: 'Coefficient3',
        dataField: 'coefficient3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Coefficient3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    coefficient3: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'ProcessGroup',
        dataField: 'processGroup',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    processGroup: string;

    @NgList({
        dataField: 'hqysdgspzmxs',
        originalDataField: '',
        type: Modalcontainer4102hqysdgspzcardHQYSDGSPZMXEntity

    })

    hqysdgspzmxs: EntityList<Modalcontainer4102hqysdgspzcardHQYSDGSPZMXEntity>;
    @NgObject({
        dataField: 'workshop',
        originalDataField: 'Workshop',
        type: Modalcontainer4102hqysdgspzcardGCJMSYMGCGL5ca2Entity
    })
    workshop: Modalcontainer4102hqysdgspzcardGCJMSYMGCGL5ca2Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer4102hqysdgspzcardAdministrativeInfoE481Entity
    })
    momCreateEdit: Modalcontainer4102hqysdgspzcardAdministrativeInfoE481Entity;
}