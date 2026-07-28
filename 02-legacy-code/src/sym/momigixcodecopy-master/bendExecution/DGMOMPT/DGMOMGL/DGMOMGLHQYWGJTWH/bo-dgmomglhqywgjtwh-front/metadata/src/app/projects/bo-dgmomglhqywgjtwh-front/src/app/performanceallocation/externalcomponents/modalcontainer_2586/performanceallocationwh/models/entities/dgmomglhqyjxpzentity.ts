
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2586performanceallocationwhDGMOMGLLJJCSJGXGLA7b3Entity } from './dgmomglljjcsjgxgla7b3entity';
import { Modalcontainer2586performanceallocationwhDgYjyStandardProcessB4d4Entity } from './dgyjystandardprocessb4d4entity';

@NgEntity({
    originalCode: "DGMOMGLHQYJXPZ",
    nodeCode: "dgmomglhqyjxpzs"
})
export class Modalcontainer2586performanceallocationwhDGMOMGLHQYJXPZEntity extends Entity {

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
        originalDataField: 'ExternalDiameter',
        dataField: 'externalDiameter',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ExternalDiameter',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    externalDiameter: string;

    @NgField({
        originalDataField: 'WallThickness',
        dataField: 'wallThickness',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WallThickness',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    wallThickness: string;

    @NgField({
        originalDataField: 'Specifications',
        dataField: 'specifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Specifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    specifications: string;

    @NgField({
        originalDataField: 'Coefficient1',
        dataField: 'coefficient1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Coefficient1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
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
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    coefficient2: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomLength',
        dataField: 'momLength',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLength',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momLength: string;

    @NgField({
        originalDataField: 'MomWidth',
        dataField: 'momWidth',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWidth',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWidth: string;

    @NgField({
        originalDataField: 'MomHeight',
        dataField: 'momHeight',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHeight',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momHeight: string;

    @NgObject({
        dataField: 'processCorrelation',
        originalDataField: 'ProcessCorrelation',
        type: Modalcontainer2586performanceallocationwhDGMOMGLLJJCSJGXGLA7b3Entity
    })
    processCorrelation: Modalcontainer2586performanceallocationwhDGMOMGLLJJCSJGXGLA7b3Entity;
    @NgObject({
        dataField: 'standardProcess',
        originalDataField: 'StandardProcess',
        type: Modalcontainer2586performanceallocationwhDgYjyStandardProcessB4d4Entity
    })
    standardProcess: Modalcontainer2586performanceallocationwhDgYjyStandardProcessB4d4Entity;
}