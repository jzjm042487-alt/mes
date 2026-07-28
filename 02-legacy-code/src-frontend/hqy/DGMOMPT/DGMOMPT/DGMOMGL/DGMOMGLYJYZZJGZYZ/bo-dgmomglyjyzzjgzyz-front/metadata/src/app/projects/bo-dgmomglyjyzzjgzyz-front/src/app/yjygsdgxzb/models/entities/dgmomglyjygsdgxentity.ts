
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { ProsassociationmxEntity } from './prosassociationmxentity';
import { ProgrouppermxEntity } from './progrouppermxentity';
import { GCJMSYMGCGL546bEntity } from './gcjmsymgcgl546bentity';
import { AdministrativeInfo0779Entity } from './administrativeinfo0779entity';

@NgEntity({
    originalCode: "DGMOMGLYJYGSDGX",
    nodeCode: "dgmomglyjygsdgxs",
    allowEmpty: true
})
export class DGMOMGLYJYGSDGXEntity extends Entity {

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
        type: ProsassociationmxEntity

    })

    prosassociationmxs: EntityList<ProsassociationmxEntity>;
    @NgList({
        dataField: 'progrouppermxs',
        originalDataField: '',
        type: ProgrouppermxEntity

    })

    progrouppermxs: EntityList<ProgrouppermxEntity>;
    @NgObject({
        dataField: 'workshop',
        originalDataField: 'Workshop',
        type: GCJMSYMGCGL546bEntity
    })
    workshop: GCJMSYMGCGL546bEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo0779Entity
    })
    momCreateEdit: AdministrativeInfo0779Entity;
}