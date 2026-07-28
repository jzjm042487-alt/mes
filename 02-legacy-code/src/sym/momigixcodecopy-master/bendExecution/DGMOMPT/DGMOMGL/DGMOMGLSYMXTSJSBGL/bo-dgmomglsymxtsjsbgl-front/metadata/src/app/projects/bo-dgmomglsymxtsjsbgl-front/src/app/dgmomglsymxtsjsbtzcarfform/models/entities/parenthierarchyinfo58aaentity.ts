
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "treeinfo",
    nodeCode: "momOrgMy_treeinfo"
})
export class ParentHierarchyInfo58aaEntity extends Entity {

    @NgField({
        originalDataField: 'ParentElement',
        dataField: 'parentElement',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOrgMy.MomOrgMy_treeinfo.ParentElement',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentElement: string;

    @NgField({
        originalDataField: 'Sequence',
        dataField: 'sequence',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOrgMy.MomOrgMy_treeinfo.Sequence',
    })
    sequence: any;

    @NgField({
        originalDataField: 'Layer',
        dataField: 'layer',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOrgMy.MomOrgMy_treeinfo.Layer',
    })
    layer: any;

    @NgField({
        originalDataField: 'IsDetail',
        dataField: 'isDetail',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomOrgMy.MomOrgMy_treeinfo.IsDetail',
    })
    isDetail: any;

}