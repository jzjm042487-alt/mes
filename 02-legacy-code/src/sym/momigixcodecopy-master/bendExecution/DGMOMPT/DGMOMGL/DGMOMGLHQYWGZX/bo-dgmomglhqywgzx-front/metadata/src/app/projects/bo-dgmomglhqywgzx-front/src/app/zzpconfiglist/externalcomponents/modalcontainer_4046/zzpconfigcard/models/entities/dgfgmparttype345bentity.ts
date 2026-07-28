
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartCategory",
    nodeCode: "momPartCategory"
})
export class Modalcontainer4046zzpconfigcardDgFgmPartType345bEntity extends Entity {

    @NgField({
        originalDataField: 'MomPartCategory',
        dataField: 'momPartCategory',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartCategory.MomPartCategory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartCategory: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momPartCategory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartCategory.MomPartCategory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartCategory_ID: string;

    @NgField({
        originalDataField: 'MomPartType',
        dataField: 'momPartCategory_MomPartType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartCategory.MomPartCategory_MomPartType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartCategory_MomPartType: string;

}