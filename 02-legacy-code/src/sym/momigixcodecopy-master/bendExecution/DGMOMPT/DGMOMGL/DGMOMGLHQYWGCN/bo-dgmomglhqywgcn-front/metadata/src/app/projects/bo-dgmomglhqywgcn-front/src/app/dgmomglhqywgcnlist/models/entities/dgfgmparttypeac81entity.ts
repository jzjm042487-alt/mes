
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomBJSCtype",
    nodeCode: "momBJSCtype"
})
export class DgFgmPartTypeAc81Entity extends Entity {

    @NgField({
        originalDataField: 'MomBJSCtype',
        dataField: 'momBJSCtype',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBJSCtype.MomBJSCtype',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBJSCtype: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momBJSCtype_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBJSCtype.MomBJSCtype_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBJSCtype_ID: string;

    @NgField({
        originalDataField: 'MomPartType',
        dataField: 'momBJSCtype_MomPartType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBJSCtype.MomBJSCtype_MomPartType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBJSCtype_MomPartType: string;

}