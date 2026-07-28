
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DatafilesEntity } from './datafilesentity';
import { AdministrativeInfoA98AEntity } from './administrativeinfoa98aentity';
import { DgMomFgmTSmethodC2eaEntity } from './dgmomfgmtsmethodc2eaentity';

@NgEntity({
    originalCode: "DGMOMGLHQYZDSSC",
    nodeCode: "dgmomglhqyzdsscs"
})
export class DGMOMGLHQYZDSSCEntity extends Entity {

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
        originalDataField: 'InstructorCode',
        dataField: 'instructorCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstructorCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    instructorCode: string;

    @NgField({
        originalDataField: 'InstructorName',
        dataField: 'instructorName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InstructorName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    instructorName: string;

    @NgField({
        originalDataField: 'InstructorType',
        dataField: 'instructorType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'InstructorType',
    })
    instructorType: any;

    @NgList({
        dataField: 'datafiless',
        originalDataField: '',
        type: DatafilesEntity

    })

    datafiless: EntityList<DatafilesEntity>;
    @NgObject({
        dataField: 'createInfo',
        originalDataField: 'CreateInfo',
        type: AdministrativeInfoA98AEntity
    })
    createInfo: AdministrativeInfoA98AEntity;
    @NgObject({
        dataField: 'flawDetection',
        originalDataField: 'FlawDetection',
        type: DgMomFgmTSmethodC2eaEntity
    })
    flawDetection: DgMomFgmTSmethodC2eaEntity;
}