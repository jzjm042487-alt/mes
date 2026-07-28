
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "AssociatedCompony",
    nodeCode: "associatedCompony"
})
export class Modalcontainer2433gcjmhqyjdglcardformGCJMHQYGSGLAfffEntity extends Entity {

    @NgField({
        originalDataField: 'AssociatedCompony',
        dataField: 'associatedCompony',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedCompony.AssociatedCompony',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedCompony: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'associatedCompony_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedCompony.AssociatedCompony_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedCompony_ID: string;

    @NgField({
        originalDataField: 'MomCompanyName',
        dataField: 'associatedCompony_MomCompanyName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedCompony.AssociatedCompony_MomCompanyName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    associatedCompony_MomCompanyName: string;

}