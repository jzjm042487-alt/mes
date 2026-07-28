
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomCreateEdit",
    nodeCode: "momCreateEdit"
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionAdministrativeInfo2dd4Entity extends Entity {

    @NgField({
        originalDataField: 'CreatedBy',
        dataField: 'createdBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit.CreatedBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    createdBy: string;

    @NgField({
        originalDataField: 'CreatedOn',
        dataField: 'createdOn',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCreateEdit.CreatedOn',
        enableTimeZone: true,
    })
    createdOn: string;

    @NgField({
        originalDataField: 'LastChangedBy',
        dataField: 'lastChangedBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit.LastChangedBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [256],
                message: '最大长度为256',
            }
        ]
    })
    lastChangedBy: string;

    @NgField({
        originalDataField: 'LastChangedOn',
        dataField: 'lastChangedOn',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomCreateEdit.LastChangedOn',
        enableTimeZone: true,
    })
    lastChangedOn: string;

    @NgField({
        originalDataField: 'CreatedById',
        dataField: 'createdById',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit.CreatedById',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    createdById: string;

    @NgField({
        originalDataField: 'LastChangedById',
        dataField: 'lastChangedById',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit.LastChangedById',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    lastChangedById: string;

}