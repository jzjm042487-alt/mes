
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomLationSiteJob",
    nodeCode: "momLationSiteJob"
})
export class GCJMHQYGZZXGL912bEntity extends Entity {

    @NgField({
        originalDataField: 'MomLationSiteJob',
        dataField: 'momLationSiteJob',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLationSiteJob.MomLationSiteJob',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momLationSiteJob: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momLationSiteJob_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLationSiteJob.MomLationSiteJob_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momLationSiteJob_ID: string;

    @NgField({
        originalDataField: 'MomWorkCenterName',
        dataField: 'momLationSiteJob_MomWorkCenterName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLationSiteJob.MomLationSiteJob_MomWorkCenterName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momLationSiteJob_MomWorkCenterName: string;

}