
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo1c7fEntity } from './administrativeinfo1c7fentity';

@NgEntity({
    originalCode: "DGMOMGLSYFCHQY",
    nodeCode: "dgmomglsyfchqys",
    allowEmpty: true
})
export class DGMOMGLSYFCHQYEntity extends Entity {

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
        originalDataField: 'UnifiedNumber',
        dataField: 'unifiedNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'UnifiedNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    unifiedNumber: string;

    @NgField({
        originalDataField: 'DeviceName',
        dataField: 'deviceName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DeviceName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    deviceName: string;

    @NgField({
        originalDataField: 'Model',
        dataField: 'model',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Model',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    model: string;

    @NgField({
        originalDataField: 'MeasurementRange',
        dataField: 'measurementRange',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MeasurementRange',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    measurementRange: string;

    @NgField({
        originalDataField: 'Accuracy',
        dataField: 'accuracy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Accuracy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    accuracy: string;

    @NgField({
        originalDataField: 'PostingDate',
        dataField: 'postingDate',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'PostingDate',
        enableTimeZone: true,
    })
    postingDate: string;

    @NgField({
        originalDataField: 'LastCalibrationTime',
        dataField: 'lastCalibrationTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'LastCalibrationTime',
        enableTimeZone: true,
    })
    lastCalibrationTime: string;

    @NgField({
        originalDataField: 'ValidUntilTime',
        dataField: 'validUntilTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'ValidUntilTime',
        enableTimeZone: true,
    })
    validUntilTime: string;

    @NgField({
        originalDataField: 'SlowInspectionNum',
        dataField: 'slowInspectionNum',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'SlowInspectionNum',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    slowInspectionNum: string;

    @NgField({
        originalDataField: 'SlowInspectionTime',
        dataField: 'slowInspectionTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'SlowInspectionTime',
        enableTimeZone: true,
    })
    slowInspectionTime: string;

    @NgField({
        originalDataField: 'EnableStatus',
        dataField: 'enableStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'EnableStatus',
    })
    enableStatus: any;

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
        type: AdministrativeInfo1c7fEntity
    })
    momCreateEdit: AdministrativeInfo1c7fEntity;
}