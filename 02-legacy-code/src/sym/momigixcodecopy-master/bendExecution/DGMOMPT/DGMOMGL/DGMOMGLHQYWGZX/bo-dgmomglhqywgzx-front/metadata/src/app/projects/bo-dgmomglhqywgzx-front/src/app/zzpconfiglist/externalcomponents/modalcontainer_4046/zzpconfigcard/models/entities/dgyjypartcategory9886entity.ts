
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomComponentCategory",
    nodeCode: "momComponentCategory"
})
export class Modalcontainer4046zzpconfigcardDgYjyPartCategory9886Entity extends Entity {

    @NgField({
        originalDataField: 'MomComponentCategory',
        dataField: 'momComponentCategory',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentCategory.MomComponentCategory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momComponentCategory: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momComponentCategory_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentCategory.MomComponentCategory_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momComponentCategory_ID: string;

    @NgField({
        originalDataField: 'MomComponentTypeName',
        dataField: 'momComponentCategory_MomComponentTypeName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomComponentCategory.MomComponentCategory_MomComponentTypeName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momComponentCategory_MomComponentTypeName: string;

}