
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomEmployeeId",
    nodeCode: "momEmployeeId"
})
export class Modalcontainer0593dgmomglhqypdmxformGspUser439eEntity extends Entity {

    @NgField({
        originalDataField: 'MomEmployeeId',
        dataField: 'momEmployeeId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeId.MomEmployeeId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momEmployeeId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeId.MomEmployeeId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeId_ID: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momEmployeeId_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeId.MomEmployeeId_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeId_Name: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momEmployeeId_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeId.MomEmployeeId_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeId_Code: string;

}