
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer8557hqydictionarycardDGMOMGLHQYZDSJEntity } from './dgmomglhqyzdsjentity';
import { Modalcontainer8557hqydictionarycardAdministrativeInfo6e3fEntity } from './administrativeinfo6e3fentity';

@NgEntity({
    originalCode: "DGMOMGLHQYZDGL",
    nodeCode: "dgmomglhqyzdgls"
})
export class Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLEntity extends Entity {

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
        originalDataField: 'DictionaryNumber',
        dataField: 'dictionaryNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionaryNumber: string;

    @NgField({
        originalDataField: 'DictionaryName',
        dataField: 'dictionaryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionaryName: string;

    @NgField({
        originalDataField: 'DictionaryType',
        dataField: 'dictionaryType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    dictionaryType: string;

    @NgField({
        originalDataField: 'DictionaryRemark',
        dataField: 'dictionaryRemark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DictionaryRemark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    dictionaryRemark: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'DictionaryStatus',
        dataField: 'dictionaryStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'DictionaryStatus',
    })
    dictionaryStatus: any;

    @NgList({
        dataField: 'dgmomglhqyzdsjs',
        originalDataField: '',
        type: Modalcontainer8557hqydictionarycardDGMOMGLHQYZDSJEntity

    })

    dgmomglhqyzdsjs: EntityList<Modalcontainer8557hqydictionarycardDGMOMGLHQYZDSJEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer8557hqydictionarycardAdministrativeInfo6e3fEntity
    })
    momCreateEdit: Modalcontainer8557hqydictionarycardAdministrativeInfo6e3fEntity;
}