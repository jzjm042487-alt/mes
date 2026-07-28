
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo3806Entity } from './administrativeinfo3806entity';
import { DgYjyStandardProcess78a5Entity } from './dgyjystandardprocess78a5entity';

@NgEntity({
    originalCode: "DGMOMGLCJGXWHS",
    nodeCode: "dgmomglcjgxwhss",
    allowEmpty: true
})
export class DGMOMGLCJGXWHSEntity extends Entity {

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
        type: AdministrativeInfo3806Entity
    })
    momCreateEdit: AdministrativeInfo3806Entity;
    @NgObject({
        dataField: 'standArdWH',
        originalDataField: 'StandArdWH',
        type: DgYjyStandardProcess78a5Entity
    })
    standArdWH: DgYjyStandardProcess78a5Entity;
}