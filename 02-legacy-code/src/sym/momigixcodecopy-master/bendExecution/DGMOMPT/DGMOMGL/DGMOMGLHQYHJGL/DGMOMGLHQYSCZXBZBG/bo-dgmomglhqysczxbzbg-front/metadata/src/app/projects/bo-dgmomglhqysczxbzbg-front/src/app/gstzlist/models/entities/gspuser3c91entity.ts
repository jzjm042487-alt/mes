
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomAdjuster",
    nodeCode: "momAdjuster"
})
export class GspUser3c91Entity extends Entity {

    @NgField({
        originalDataField: 'MomAdjuster',
        dataField: 'momAdjuster',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAdjuster.MomAdjuster',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAdjuster: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momAdjuster_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAdjuster.MomAdjuster_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAdjuster_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momAdjuster_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAdjuster.MomAdjuster_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAdjuster_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momAdjuster_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAdjuster.MomAdjuster_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAdjuster_Name: string;

}