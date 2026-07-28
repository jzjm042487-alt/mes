
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomBaseLeader",
    nodeCode: "momBaseLeader"
})
export class Modalcontainer2433gcjmhqyjdglcardformGspUserAd6cEntity extends Entity {

    @NgField({
        originalDataField: 'MomBaseLeader',
        dataField: 'momBaseLeader',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseLeader.MomBaseLeader',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseLeader: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momBaseLeader_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseLeader.MomBaseLeader_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseLeader_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momBaseLeader_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseLeader.MomBaseLeader_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseLeader_Name: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momBaseLeader_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseLeader.MomBaseLeader_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseLeader_ID: string;

}