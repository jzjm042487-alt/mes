
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer8557hqydictionarycardAdministrativeInfoEda5Entity } from './administrativeinfoeda5entity';

@NgEntity({
    originalCode: "DGMOMGLHQYZDSJ",
    nodeCode: "dgmomglhqyzdsjs",
    allowEmpty: true
})
export class Modalcontainer8557hqydictionarycardDGMOMGLHQYZDSJEntity extends Entity {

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
        originalDataField: 'DictionaryCode',
        dataField: 'dictionaryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionaryCode: string;

    @NgField({
        originalDataField: 'DictionaryTip',
        dataField: 'dictionaryTip',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryTip',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionaryTip: string;

    @NgField({
        originalDataField: 'DictionaryKey',
        dataField: 'dictionaryKey',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryKey',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionaryKey: string;

    @NgField({
        originalDataField: 'DictionarySort',
        dataField: 'dictionarySort',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionarySort',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionarySort: string;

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
        type: Modalcontainer8557hqydictionarycardAdministrativeInfoEda5Entity
    })
    momCreateEdit: Modalcontainer8557hqydictionarycardAdministrativeInfoEda5Entity;
}