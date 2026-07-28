
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "AssociatedArea",
    nodeCode: "associatedArea"
})
export class Modalcontainer9345gcjmsymgcglwhformGCJMHQYJDGL6372Entity extends Entity {

    @NgField({
        originalDataField: 'AssociatedArea',
        dataField: 'associatedArea',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedArea.AssociatedArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedArea: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'associatedArea_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedArea.AssociatedArea_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedArea_ID: string;

    @NgField({
        originalDataField: 'MomBaseName',
        dataField: 'associatedArea_MomBaseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'AssociatedArea.AssociatedArea_MomBaseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    associatedArea_MomBaseName: string;

}