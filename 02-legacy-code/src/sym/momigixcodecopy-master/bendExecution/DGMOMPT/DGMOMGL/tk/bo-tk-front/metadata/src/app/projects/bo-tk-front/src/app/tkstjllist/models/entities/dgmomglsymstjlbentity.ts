
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMSTJLMXBEntity } from './dgmomglsymstjlmxbentity';
import { AdministrativeInfoE0b0Entity } from './administrativeinfoe0b0entity';

@NgEntity({
    originalCode: "DGMOMGLSYMSTJLB",
    nodeCode: "dgmomglsymstjlbs",
    allowEmpty: true
})
export class DGMOMGLSYMSTJLBEntity extends Entity {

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
        originalDataField: 'taskNumber',
        dataField: 'taskNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'taskNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    taskNumber: string;

    @NgField({
        originalDataField: 'taskStatus',
        dataField: 'taskStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'taskStatus',
    })
    taskStatus: any;

    @NgField({
        originalDataField: 'userId',
        dataField: 'userId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'userId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    userId: string;

    @NgField({
        originalDataField: 'stUser',
        dataField: 'stUser',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'stUser',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    stUser: string;

    @NgField({
        originalDataField: 'startTime',
        dataField: 'startTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'startTime',
        enableTimeZone: true,
    })
    startTime: string;

    @NgField({
        originalDataField: 'endTime',
        dataField: 'endTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'endTime',
        enableTimeZone: true,
    })
    endTime: string;

    @NgList({
        dataField: 'dgmomglsymstjlmxbs',
        originalDataField: '',
        type: DGMOMGLSYMSTJLMXBEntity

    })

    dgmomglsymstjlmxbs: EntityList<DGMOMGLSYMSTJLMXBEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoE0b0Entity
    })
    momCreateEdit: AdministrativeInfoE0b0Entity;
}