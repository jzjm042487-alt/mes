
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomCreate",
    nodeCode: "momCreate"
})
export class Modalcontainer9626gsglhqycardformAdministrativeInfoB51BEntity extends Entity {

    @NgField({
        originalDataField: 'CreatedBy',
        dataField: 'createdBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreate.CreatedBy',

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
        path: 'MomCreate.CreatedOn',
        enableTimeZone: true,
    })
    createdOn: string;

    @NgField({
        originalDataField: 'LastChangedBy',
        dataField: 'lastChangedBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreate.LastChangedBy',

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
        path: 'MomCreate.LastChangedOn',
        enableTimeZone: true,
    })
    lastChangedOn: string;

}