
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "AssociatedCompany",
    nodeCode: "associatedCompany"
})
export class Modalcontainer9345gcjmsymgcglwhformGCJMHQYGSGL2a42Entity extends Entity {

    @NgField({
        originalDataField: 'AssociatedCompany',
        dataField: 'associatedCompany',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedCompany.AssociatedCompany',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedCompany: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'associatedCompany_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedCompany.AssociatedCompany_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedCompany_ID: string;

    @NgField({
        originalDataField: 'MomCompanyName',
        dataField: 'associatedCompany_MomCompanyName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedCompany.AssociatedCompany_MomCompanyName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    associatedCompany_MomCompanyName: string;

}