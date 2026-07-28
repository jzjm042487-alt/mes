
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer5343dgmomglsymbzglglyhformGspOrgViewTree5afcEntity } from './gsporgviewtree5afcentity';

@NgEntity({
    originalCode: "GspUserWithOrgName",
    nodeCode: "gspUserWithOrgNames"
})
export class Modalcontainer5343dgmomglsymbzglglyhformGspUserWithOrgNameEntity extends Entity {

    @NgField({
        originalDataField: 'id',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'name',
        dataField: 'name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [120],
                message: '最大长度为120',
            }
        ]
    })
    name: string;

    @NgField({
        originalDataField: 'pagestotal',
        dataField: 'pagestotal',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'pagestotal',
    })
    pagestotal: any;

    @NgObject({
        dataField: 'sysorgid',
        originalDataField: 'sysorgid',
        type: Modalcontainer5343dgmomglsymbzglglyhformGspOrgViewTree5afcEntity
    })
    sysorgid: Modalcontainer5343dgmomglsymbzglglyhformGspOrgViewTree5afcEntity;
}