
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo8c4aEntity } from './administrativeinfo8c4aentity';

@NgEntity({
    originalCode: "DGMOMGLSYMXZRY",
    nodeCode: "dgmomglsymxzrys",
    allowEmpty: true
})
export class DGMOMGLSYMXZRYEntity extends Entity {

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
        originalDataField: 'MomCollaboratorId',
        dataField: 'momCollaboratorId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCollaboratorId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momCollaboratorId: string;

    @NgField({
        originalDataField: 'MomCollaborator',
        dataField: 'momCollaborator',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCollaborator',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momCollaborator: string;

    @NgField({
        originalDataField: 'MomLoginPersonId',
        dataField: 'momLoginPersonId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLoginPersonId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momLoginPersonId: string;

    @NgField({
        originalDataField: 'MomLoginPerson',
        dataField: 'momLoginPerson',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLoginPerson',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momLoginPerson: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo8c4aEntity
    })
    momCreateEdit: AdministrativeInfo8c4aEntity;
}