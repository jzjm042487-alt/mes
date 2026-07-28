
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomEmployeeID",
    nodeCode: "momEmployeeID"
})
export class Modalcontainer1443dgmomglsymbzglwhformGspUser0d7cEntity extends Entity {

    @NgField({
        originalDataField: 'MomEmployeeID',
        dataField: 'momEmployeeID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeID.MomEmployeeID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeID: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momEmployeeID_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeID.MomEmployeeID_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeID_Name: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momEmployeeID_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeID.MomEmployeeID_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeID_Code: string;

    @NgField({
        originalDataField: 'OrgIdPath',
        dataField: 'momEmployeeID_OrgIdPath',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeID.MomEmployeeID_OrgIdPath',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeID_OrgIdPath: string;

}