
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0740tkstjlmxwhAdministrativeInfo22d8Entity } from './administrativeinfo22d8entity';
import { Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB54ceEntity } from './dgmomglsymtkb54ceentity';
import { Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB9bfdEntity } from './dgmomglsymtkb9bfdentity';

@NgEntity({
    originalCode: "DGMOMGLSYMSTJLMXB",
    nodeCode: "dgmomglsymstjlmxbs",
    allowEmpty: true
})
export class Modalcontainer0740tkstjlmxwhDGMOMGLSYMSTJLMXBEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'bcChooseAnswer',
        dataField: 'bcChooseAnswer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'bcChooseAnswer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    bcChooseAnswer: string;

    @NgField({
        originalDataField: 'stNumber',
        dataField: 'stNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'stNumber',
    })
    stNumber: any;

    @NgField({
        originalDataField: 'isCorrect',
        dataField: 'isCorrect',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'isCorrect',
    })
    isCorrect: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer0740tkstjlmxwhAdministrativeInfo22d8Entity
    })
    momCreateEdit: Modalcontainer0740tkstjlmxwhAdministrativeInfo22d8Entity;
    @NgObject({
        dataField: 'tkMainId',
        originalDataField: 'tkMainId',
        type: Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB54ceEntity
    })
    tkMainId: Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB54ceEntity;
    @NgObject({
        dataField: 'tkChildId',
        originalDataField: 'tkChildId',
        type: Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB9bfdEntity
    })
    tkChildId: Modalcontainer0740tkstjlmxwhDGMOMGLSYMTKB9bfdEntity;
}