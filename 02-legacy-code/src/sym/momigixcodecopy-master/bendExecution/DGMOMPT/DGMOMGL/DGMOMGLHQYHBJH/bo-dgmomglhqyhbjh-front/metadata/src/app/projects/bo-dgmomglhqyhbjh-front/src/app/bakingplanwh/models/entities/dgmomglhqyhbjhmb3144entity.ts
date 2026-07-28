
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomTemplateId",
    nodeCode: "momTemplateId"
})
export class DGMOMGLHQYHBJHMB3144Entity extends Entity {

    @NgField({
        originalDataField: 'MomTemplateId',
        dataField: 'momTemplateId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTemplateId.MomTemplateId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTemplateId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momTemplateId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTemplateId.MomTemplateId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTemplateId_ID: string;

    @NgField({
        originalDataField: 'MomTemplateName',
        dataField: 'momTemplateId_MomTemplateName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTemplateId.MomTemplateId_MomTemplateName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTemplateId_MomTemplateName: string;

}