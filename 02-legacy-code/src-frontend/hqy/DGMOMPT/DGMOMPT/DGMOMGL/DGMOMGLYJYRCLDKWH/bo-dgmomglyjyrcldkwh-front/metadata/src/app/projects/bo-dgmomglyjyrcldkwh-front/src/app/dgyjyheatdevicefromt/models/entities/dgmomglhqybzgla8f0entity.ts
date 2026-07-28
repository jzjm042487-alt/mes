
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInstallationSitePlace",
    nodeCode: "momInstallationSitePlace"
})
export class DGMOMGLHQYBZGLA8f0Entity extends Entity {

    @NgField({
        originalDataField: 'MomInstallationSitePlace',
        dataField: 'momInstallationSitePlace',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInstallationSitePlace.MomInstallationSitePlace',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInstallationSitePlace: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momInstallationSitePlace_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInstallationSitePlace.MomInstallationSitePlace_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInstallationSitePlace_ID: string;

    @NgField({
        originalDataField: 'MomTeamName',
        dataField: 'momInstallationSitePlace_MomTeamName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInstallationSitePlace.MomInstallationSitePlace_MomTeamName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInstallationSitePlace_MomTeamName: string;

}