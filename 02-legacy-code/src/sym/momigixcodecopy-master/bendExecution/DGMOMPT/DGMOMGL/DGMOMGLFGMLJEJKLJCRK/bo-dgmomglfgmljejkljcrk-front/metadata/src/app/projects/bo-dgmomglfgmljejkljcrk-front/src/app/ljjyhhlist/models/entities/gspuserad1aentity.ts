
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomRecipient",
    nodeCode: "momRecipient"
})
export class GspUserAd1AEntity extends Entity {

    @NgField({
        originalDataField: 'MomRecipient',
        dataField: 'momRecipient',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRecipient.MomRecipient',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momRecipient: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momRecipient_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRecipient.MomRecipient_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momRecipient_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momRecipient_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRecipient.MomRecipient_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momRecipient_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momRecipient_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRecipient.MomRecipient_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momRecipient_Name: string;

}