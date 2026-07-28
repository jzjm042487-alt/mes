
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "teamId",
    nodeCode: "teamId"
})
export class DGMOMGLHQYBZGL9e98Entity extends Entity {

    @NgField({
        originalDataField: 'teamId',
        dataField: 'teamId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamId.teamId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamId: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'teamId_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamId.teamId_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamId_MomTeamName: string;

    @NgField({
        originalDataField: 'MomTeamCode',
        dataField: 'teamId_MomTeamCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamId.teamId_MomTeamCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamId_MomTeamCode: string;

}