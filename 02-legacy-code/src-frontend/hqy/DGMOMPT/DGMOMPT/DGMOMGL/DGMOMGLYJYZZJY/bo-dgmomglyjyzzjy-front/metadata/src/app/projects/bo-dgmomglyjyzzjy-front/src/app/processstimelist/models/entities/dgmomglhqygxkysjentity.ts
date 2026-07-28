
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoA15fEntity } from './administrativeinfoa15fentity';

@NgEntity({
    originalCode: "DGMOMGLHQYGXKYSJ",
    nodeCode: "dgmomglhqygxkysjs",
    allowEmpty: true
})
export class DGMOMGLHQYGXKYSJEntity extends Entity {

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
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'ProcessName',
    })
    processName: any;

    @NgField({
        originalDataField: 'ProcessType',
        dataField: 'processType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'ProcessType',
    })
    processType: any;

    @NgField({
        originalDataField: 'NumberOfDevices',
        dataField: 'numberOfDevices',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'NumberOfDevices',
    })
    numberOfDevices: any;

    @NgField({
        originalDataField: 'Classes',
        dataField: 'classes',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'Classes',
    })
    classes: any;

    @NgField({
        originalDataField: 'ClassesTime',
        dataField: 'classesTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ClassesTime',
    })
    classesTime: any;

    @NgField({
        originalDataField: 'ClassesNumber',
        dataField: 'classesNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ClassesNumber',
    })
    classesNumber: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoA15fEntity
    })
    momCreateEdit: AdministrativeInfoA15fEntity;
}