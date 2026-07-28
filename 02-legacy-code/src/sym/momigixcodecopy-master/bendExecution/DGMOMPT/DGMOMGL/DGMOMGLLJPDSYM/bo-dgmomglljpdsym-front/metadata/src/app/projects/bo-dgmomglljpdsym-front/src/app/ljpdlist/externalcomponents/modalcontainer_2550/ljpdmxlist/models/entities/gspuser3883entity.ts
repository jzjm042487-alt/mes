
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomEmployee",
    nodeCode: "momEmployee"
})
export class Modalcontainer2550ljpdmxlistGspUser3883Entity extends Entity {

    @NgField({
        originalDataField: 'MomEmployee',
        dataField: 'momEmployee',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployee.MomEmployee',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployee: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momEmployee_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployee.MomEmployee_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployee_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momEmployee_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployee.MomEmployee_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployee_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momEmployee_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployee.MomEmployee_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployee_Name: string;

}