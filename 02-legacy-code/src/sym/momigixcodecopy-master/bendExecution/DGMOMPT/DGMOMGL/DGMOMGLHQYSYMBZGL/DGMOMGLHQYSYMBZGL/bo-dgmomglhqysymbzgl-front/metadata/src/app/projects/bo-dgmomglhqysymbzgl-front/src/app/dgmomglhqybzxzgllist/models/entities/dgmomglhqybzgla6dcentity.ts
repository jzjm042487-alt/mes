
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomTeamGroupId",
    nodeCode: "momTeamGroupId"
})
export class DGMOMGLHQYBZGLA6dcEntity extends Entity {

    @NgField({
        originalDataField: 'MomTeamGroupId',
        dataField: 'momTeamGroupId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroupId.MomTeamGroupId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroupId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momTeamGroupId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroupId.MomTeamGroupId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroupId_ID: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'momTeamGroupId_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroupId.MomTeamGroupId_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroupId_MomTeamName: string;

    @NgField({
        originalDataField: 'MomTeamCode',
        dataField: 'momTeamGroupId_MomTeamCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamGroupId.MomTeamGroupId_MomTeamCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamGroupId_MomTeamCode: string;

}