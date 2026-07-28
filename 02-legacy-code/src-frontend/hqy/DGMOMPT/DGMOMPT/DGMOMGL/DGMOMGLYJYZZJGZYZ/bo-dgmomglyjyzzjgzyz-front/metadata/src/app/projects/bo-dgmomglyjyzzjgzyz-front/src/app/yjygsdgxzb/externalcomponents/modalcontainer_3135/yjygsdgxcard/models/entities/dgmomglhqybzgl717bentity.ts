
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "TeamGroup",
    nodeCode: "teamGroup"
})
export class Modalcontainer3135yjygsdgxcardDGMOMGLHQYBZGL717bEntity extends Entity {

    @NgField({
        originalDataField: 'TeamGroup',
        dataField: 'teamGroup',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TeamGroup.TeamGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamGroup: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'teamGroup_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TeamGroup.TeamGroup_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamGroup_ID: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'teamGroup_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TeamGroup.TeamGroup_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamGroup_MomTeamName: string;

}