
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "teamClasses",
    nodeCode: "teamClasses"
})
export class DgYjyClassesManage27dbEntity extends Entity {

    @NgField({
        originalDataField: 'teamClasses',
        dataField: 'teamClasses',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamClasses.teamClasses',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamClasses: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'teamClasses_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamClasses.teamClasses_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    teamClasses_ID: string;

    @NgField({
        originalDataField: 'MomClassesCode',
        dataField: 'teamClasses_MomClassesCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamClasses.teamClasses_MomClassesCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    teamClasses_MomClassesCode: string;

    @NgField({
        originalDataField: 'MomClassesName',
        dataField: 'teamClasses_MomClassesName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'teamClasses.teamClasses_MomClassesName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    teamClasses_MomClassesName: string;

}