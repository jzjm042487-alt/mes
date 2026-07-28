
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomClassesId",
    nodeCode: "momClassesId"
})
export class Modalcontainer1923dgmomglykrwcardDgYjyClassesManage11d0Entity extends Entity {

    @NgField({
        originalDataField: 'MomClassesId',
        dataField: 'momClassesId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomClassesId.MomClassesId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momClassesId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momClassesId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomClassesId.MomClassesId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momClassesId_ID: string;

    @NgField({
        originalDataField: 'MomClassesName',
        dataField: 'momClassesId_MomClassesName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomClassesId.MomClassesId_MomClassesName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momClassesId_MomClassesName: string;

    @NgField({
        originalDataField: 'MomClassesCode',
        dataField: 'momClassesId_MomClassesCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomClassesId.MomClassesId_MomClassesCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momClassesId_MomClassesCode: string;

}