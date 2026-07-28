
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0366tkwhDGMOMGLSYMTKMXBEntity } from './dgmomglsymtkmxbentity';
import { Modalcontainer0366tkwhAdministrativeInfoEd48Entity } from './administrativeinfoed48entity';

@NgEntity({
    originalCode: "DGMOMGLSYMTKB",
    nodeCode: "dgmomglsymtkbs"
})
export class Modalcontainer0366tkwhDGMOMGLSYMTKBEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'topic',
        dataField: 'topic',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'topic',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    topic: string;

    @NgField({
        originalDataField: 'topicType',
        dataField: 'topicType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'topicType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    topicType: string;

    @NgField({
        originalDataField: 'grade',
        dataField: 'grade',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'grade',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    grade: string;

    @NgField({
        originalDataField: 'knowledgePoints',
        dataField: 'knowledgePoints',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'knowledgePoints',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    knowledgePoints: string;

    @NgList({
        dataField: 'dgmomglsymtkmxbs',
        originalDataField: '',
        type: Modalcontainer0366tkwhDGMOMGLSYMTKMXBEntity

    })

    dgmomglsymtkmxbs: EntityList<Modalcontainer0366tkwhDGMOMGLSYMTKMXBEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer0366tkwhAdministrativeInfoEd48Entity
    })
    momCreateEdit: Modalcontainer0366tkwhAdministrativeInfoEd48Entity;
}