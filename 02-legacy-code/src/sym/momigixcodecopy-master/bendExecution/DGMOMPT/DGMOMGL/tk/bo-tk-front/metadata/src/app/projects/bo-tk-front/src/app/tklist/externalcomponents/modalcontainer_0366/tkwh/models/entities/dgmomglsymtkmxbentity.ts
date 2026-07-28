
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0366tkwhAdministrativeInfoDe57Entity } from './administrativeinfode57entity';

@NgEntity({
    originalCode: "DGMOMGLSYMTKMXB",
    nodeCode: "dgmomglsymtkmxbs",
    allowEmpty: true
})
export class Modalcontainer0366tkwhDGMOMGLSYMTKMXBEntity extends Entity {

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
        originalDataField: 'MomOption',
        dataField: 'momOption',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOption',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momOption: string;

    @NgField({
        originalDataField: 'correctAnswer',
        dataField: 'correctAnswer',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'correctAnswer',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    correctAnswer: string;

    @NgField({
        originalDataField: 'analysis',
        dataField: 'analysis',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'analysis',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    analysis: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer0366tkwhAdministrativeInfoDe57Entity
    })
    momCreateEdit: Modalcontainer0366tkwhAdministrativeInfoDe57Entity;
}