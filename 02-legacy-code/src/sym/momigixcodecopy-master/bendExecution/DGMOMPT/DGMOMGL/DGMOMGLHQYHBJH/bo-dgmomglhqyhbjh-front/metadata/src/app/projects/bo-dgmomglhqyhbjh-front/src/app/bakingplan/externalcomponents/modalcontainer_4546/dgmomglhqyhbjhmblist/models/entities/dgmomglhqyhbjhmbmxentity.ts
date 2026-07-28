
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLJCSJWH6e1dEntity } from './dgmomglljjckgljcsjwh6e1dentity';

@NgEntity({
    originalCode: "DGMOMGLHQYHBJHMBMX",
    nodeCode: "dgmomglhqyhbjhmbmxs",
    allowEmpty: true
})
export class Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLHQYHBJHMBMXEntity extends Entity {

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
        originalDataField: 'MomSafetyStock',
        dataField: 'momSafetyStock',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSafetyStock',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSafetyStock: string;

    @NgField({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momMaterialId',
        originalDataField: 'MomMaterialId',
        type: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLJCSJWH6e1dEntity
    })
    momMaterialId: Modalcontainer4546dgmomglhqyhbjhmblistDGMOMGLLJJCKGLJCSJWH6e1dEntity;
}