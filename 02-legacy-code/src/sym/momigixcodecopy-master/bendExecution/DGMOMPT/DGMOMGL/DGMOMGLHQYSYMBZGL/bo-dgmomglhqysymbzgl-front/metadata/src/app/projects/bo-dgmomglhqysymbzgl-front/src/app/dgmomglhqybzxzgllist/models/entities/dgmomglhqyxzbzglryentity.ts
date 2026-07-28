
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { GspUserE8d8Entity } from './gspusere8d8entity';
import { AdministrativeInfo4362Entity } from './administrativeinfo4362entity';

@NgEntity({
    originalCode: "DGMOMGLHQYXZBZGLRY",
    nodeCode: "dgmomglhqyxzbzglrys"
})
export class DGMOMGLHQYXZBZGLRYEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomPosition',
        dataField: 'momPosition',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPosition',

        validRules: [
            {
                type: 'maxLength',
                constraints: [1000],
                message: '最大长度为1000',
            }
        ]
    })
    momPosition: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: GspUserE8d8Entity
    })
    momEmployeeId: GspUserE8d8Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo4362Entity
    })
    momCreateEdit: AdministrativeInfo4362Entity;
}