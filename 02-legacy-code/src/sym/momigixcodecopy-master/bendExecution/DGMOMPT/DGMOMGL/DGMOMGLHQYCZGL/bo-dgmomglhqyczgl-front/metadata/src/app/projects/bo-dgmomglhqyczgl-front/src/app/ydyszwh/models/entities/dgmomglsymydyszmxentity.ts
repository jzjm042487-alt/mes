
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo3efcEntity } from './administrativeinfo3efcentity';

@NgEntity({
    originalCode: "DGMOMGLSYMYDYSZMX",
    nodeCode: "dgmomglsymydyszmxs",
    allowEmpty: true
})
export class DGMOMGLSYMYDYSZMXEntity extends Entity {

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

    @NgField({
        originalDataField: 'MomEquipmentName',
        dataField: 'momEquipmentName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentName: string;

    @NgField({
        originalDataField: 'MomOriginalValue',
        dataField: 'momOriginalValue',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOriginalValue',
    })
    momOriginalValue: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo3efcEntity
    })
    momCreateEdit: AdministrativeInfo3efcEntity;
}