
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo75e3Entity } from './administrativeinfo75e3entity';

@NgEntity({
    originalCode: "DGMOMGLHQYQXZLWH",
    nodeCode: "dgmomglhqyqxzlwhs",
    allowEmpty: true
})
export class DGMOMGLHQYQXZLWHEntity extends Entity {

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
        originalDataField: 'DefectCode',
        dataField: 'defectCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DefectCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    defectCode: string;

    @NgField({
        originalDataField: 'DefectType',
        dataField: 'defectType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DefectType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    defectType: string;

    @NgField({
        originalDataField: 'MomDataStatus',
        dataField: 'momDataStatus',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataStatus',
    })
    momDataStatus: any;

    @NgObject({
        dataField: 'momCreate',
        originalDataField: 'MomCreate',
        type: AdministrativeInfo75e3Entity
    })
    momCreate: AdministrativeInfo75e3Entity;
}