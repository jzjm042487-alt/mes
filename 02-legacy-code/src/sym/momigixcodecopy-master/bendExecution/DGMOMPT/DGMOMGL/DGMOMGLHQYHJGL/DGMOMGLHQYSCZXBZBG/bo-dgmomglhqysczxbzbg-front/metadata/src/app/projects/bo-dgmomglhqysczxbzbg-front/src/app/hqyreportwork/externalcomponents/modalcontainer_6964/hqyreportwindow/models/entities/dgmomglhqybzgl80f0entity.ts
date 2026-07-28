
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomTeamGroup",
    nodeCode: "momTeamGroup"
})
export class Modalcontainer6964hqyreportwindowDGMOMGLHQYBZGL80f0Entity extends Entity {

    @NgField({
        originalDataField: 'MomTeamGroup',
        dataField: 'momTeamGroup',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroup.MomTeamGroup',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroup: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momTeamGroup_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroup.MomTeamGroup_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroup_ID: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'momTeamGroup_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroup.MomTeamGroup_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroup_MomTeamName: string;

}