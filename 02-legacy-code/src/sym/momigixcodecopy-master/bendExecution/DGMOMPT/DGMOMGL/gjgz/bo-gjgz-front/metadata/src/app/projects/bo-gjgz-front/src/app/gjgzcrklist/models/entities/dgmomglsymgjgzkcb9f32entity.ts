
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomGJKCId",
    nodeCode: "momGJKCId"
})
export class DGMOMGLSYMGJGZKCB9f32Entity extends Entity {

    @NgField({
        originalDataField: 'MomGJKCId',
        dataField: 'momGJKCId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGJKCId.MomGJKCId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGJKCId: string;

    @NgField({
        originalDataField: 'MomPhysicalInventory',
        dataField: 'momGJKCId_MomPhysicalInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomGJKCId.MomGJKCId_MomPhysicalInventory',
    })
    momGJKCId_MomPhysicalInventory: any;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momGJKCId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGJKCId.MomGJKCId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGJKCId_ID: string;

}