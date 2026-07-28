
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer3991workprocessmaincardAdministrativeInfoD7bfEntity } from './administrativeinfod7bfentity';
import { Modalcontainer3991workprocessmaincardDgYjyStandardProcess78a5Entity } from './dgyjystandardprocess78a5entity';

@NgEntity({
    originalCode: "DGMOMGLCJGXWHS",
    nodeCode: "dgmomglcjgxwhss",
    allowEmpty: true
})
export class Modalcontainer3991workprocessmaincardDGMOMGLCJGXWHSEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer3991workprocessmaincardAdministrativeInfoD7bfEntity
    })
    momCreateEdit: Modalcontainer3991workprocessmaincardAdministrativeInfoD7bfEntity;
    @NgObject({
        dataField: 'standArdWH',
        originalDataField: 'StandArdWH',
        type: Modalcontainer3991workprocessmaincardDgYjyStandardProcess78a5Entity
    })
    standArdWH: Modalcontainer3991workprocessmaincardDgYjyStandardProcess78a5Entity;
}