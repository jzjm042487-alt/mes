
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomEmployeeld",
    nodeCode: "momEmployeeld"
})
export class Modalcontainer1923dgmomglykrwcardGspUserF195Entity extends Entity {

    @NgField({
        originalDataField: 'MomEmployeeld',
        dataField: 'momEmployeeld',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeld.MomEmployeeld',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeld: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momEmployeeld_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeld.MomEmployeeld_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeld_ID: string;

    @NgField({
        originalDataField: 'Code',
        dataField: 'momEmployeeld_Code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeld.MomEmployeeld_Code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeld_Code: string;

    @NgField({
        originalDataField: 'Name',
        dataField: 'momEmployeeld_Name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEmployeeld.MomEmployeeld_Name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEmployeeld_Name: string;

}