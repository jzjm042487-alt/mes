
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { GCJMSYMGCGL9b85Entity } from './gcjmsymgcgl9b85entity';
import { AdministrativeInfoD0c7Entity } from './administrativeinfod0c7entity';

@NgEntity({
    originalCode: "DGMOMGLHQYJCYQPZ",
    nodeCode: "dgmomglhqyjcyqpzs",
    allowEmpty: true
})
export class DGMOMGLHQYJCYQPZEntity extends Entity {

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
        originalDataField: 'DetectionType',
        dataField: 'detectionType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'DetectionType',
    })
    detectionType: any;

    @NgField({
        originalDataField: 'LastDetectionTime',
        dataField: 'lastDetectionTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'LastDetectionTime',
        enableTimeZone: true,
    })
    lastDetectionTime: string;

    @NgField({
        originalDataField: 'ValidityPeriod',
        dataField: 'validityPeriod',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'ValidityPeriod',
        enableTimeZone: true,
    })
    validityPeriod: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomIsOverdue',
        dataField: 'momIsOverdue',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsOverdue',
    })
    momIsOverdue: any;

    @NgField({
        originalDataField: 'TestingInstrumCode',
        dataField: 'testingInstrumCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TestingInstrumCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    testingInstrumCode: string;

    @NgField({
        originalDataField: 'TestingInstrumName',
        dataField: 'testingInstrumName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TestingInstrumName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    testingInstrumName: string;

    @NgField({
        originalDataField: 'TestingInstrumType',
        dataField: 'testingInstrumType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TestingInstrumType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    testingInstrumType: string;

    @NgField({
        originalDataField: 'MomSerialNumber',
        dataField: 'momSerialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSerialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSerialNumber: string;

    @NgField({
        originalDataField: 'MomHardCompe',
        dataField: 'momHardCompe',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomHardCompe',
    })
    momHardCompe: any;

    @NgField({
        originalDataField: 'MomBPZJ',
        dataField: 'momBPZJ',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBPZJ',
    })
    momBPZJ: any;

    @NgField({
        originalDataField: 'MomBPJD',
        dataField: 'momBPJD',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBPJD',
    })
    momBPJD: any;

    @NgField({
        originalDataField: 'MomYBLC',
        dataField: 'momYBLC',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomYBLC',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momYBLC: string;

    @NgField({
        originalDataField: 'MomYDJLX',
        dataField: 'momYDJLX',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomYDJLX',
    })
    momYDJLX: any;

    @NgObject({
        dataField: 'workshop',
        originalDataField: 'workshop',
        type: GCJMSYMGCGL9b85Entity
    })
    workshop: GCJMSYMGCGL9b85Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoD0c7Entity
    })
    momCreateEdit: AdministrativeInfoD0c7Entity;
}