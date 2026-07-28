
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomApplicant",
    nodeCode: "momApplicant"
})
export class Modalcontainer0695partreturnhistoryGspUserEadfEntity extends Entity {

    @NgField({
        originalDataField: 'MomApplicant',
        dataField: 'momApplicant',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant.MomApplicant',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momApplicant: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momApplicant_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant.MomApplicant_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momApplicant_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momApplicant_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant.MomApplicant_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momApplicant_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momApplicant_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomApplicant.MomApplicant_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momApplicant_Name: string;

}