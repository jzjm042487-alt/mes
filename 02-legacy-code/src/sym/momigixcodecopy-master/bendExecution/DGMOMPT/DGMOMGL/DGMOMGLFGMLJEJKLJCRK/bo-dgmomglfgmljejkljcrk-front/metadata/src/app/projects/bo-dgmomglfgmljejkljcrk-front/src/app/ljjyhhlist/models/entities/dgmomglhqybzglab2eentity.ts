
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomTeamId",
    nodeCode: "momTeamId"
})
export class DGMOMGLHQYBZGLAb2eEntity extends Entity {

    @NgField({
        originalDataField: 'MomTeamId',
        dataField: 'momTeamId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamId.MomTeamId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momTeamId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamId.MomTeamId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamId_ID: string;

    @NgField({
        originalDataField: 'MomTeamCode',
        dataField: 'momTeamId_MomTeamCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamId.MomTeamId_MomTeamCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamId_MomTeamCode: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'momTeamId_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTeamId.MomTeamId_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTeamId_MomTeamName: string;

}