
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer3135yjygsdgxcardProsassociationmxEntity } from './prosassociationmxentity';
import { Modalcontainer3135yjygsdgxcardProgrouppermxEntity } from './progrouppermxentity';
import { Modalcontainer3135yjygsdgxcardGCJMSYMGCGL546bEntity } from './gcjmsymgcgl546bentity';
import { Modalcontainer3135yjygsdgxcardAdministrativeInfoCe91Entity } from './administrativeinfoce91entity';

@NgEntity({
    originalCode: "DGMOMGLYJYGSDGX",
    nodeCode: "dgmomglyjygsdgxs"
})
export class Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXEntity extends Entity {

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
        originalDataField: 'ProcessesName',
        dataField: 'processesName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessesName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    processesName: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomIsProBalance',
        dataField: 'momIsProBalance',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsProBalance',
    })
    momIsProBalance: any;

    @NgList({
        dataField: 'prosassociationmxs',
        originalDataField: '',
        type: Modalcontainer3135yjygsdgxcardProsassociationmxEntity

    })

    prosassociationmxs: EntityList<Modalcontainer3135yjygsdgxcardProsassociationmxEntity>;
    @NgList({
        dataField: 'progrouppermxs',
        originalDataField: '',
        type: Modalcontainer3135yjygsdgxcardProgrouppermxEntity

    })

    progrouppermxs: EntityList<Modalcontainer3135yjygsdgxcardProgrouppermxEntity>;
    @NgObject({
        dataField: 'workshop',
        originalDataField: 'Workshop',
        type: Modalcontainer3135yjygsdgxcardGCJMSYMGCGL546bEntity
    })
    workshop: Modalcontainer3135yjygsdgxcardGCJMSYMGCGL546bEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer3135yjygsdgxcardAdministrativeInfoCe91Entity
    })
    momCreateEdit: Modalcontainer3135yjygsdgxcardAdministrativeInfoCe91Entity;
}