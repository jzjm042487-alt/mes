
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomHandledBy",
    nodeCode: "momHandledBy"
})
export class Modalcontainer0695partreturnhistoryGspUser361eEntity extends Entity {

    @NgField({
        originalDataField: 'MomHandledBy',
        dataField: 'momHandledBy',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHandledBy.MomHandledBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHandledBy: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momHandledBy_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHandledBy.MomHandledBy_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHandledBy_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momHandledBy_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHandledBy.MomHandledBy_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHandledBy_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momHandledBy_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHandledBy.MomHandledBy_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHandledBy_Name: string;

}