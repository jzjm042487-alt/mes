
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { ParentHierarchyInfoBed9Entity } from './parenthierarchyinfobed9entity';

@NgEntity({
    originalCode: "MomOrgMy",
    nodeCode: "momOrgMy"
})
export class SysOrg3041Entity extends Entity {

    @NgField({
        originalDataField: 'MomOrgMy',
        dataField: 'momOrgMy',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOrgMy.MomOrgMy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOrgMy: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momOrgMy_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOrgMy.MomOrgMy_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momOrgMy_ID: string;

    @NgField({
        originalDataField: 'code',
        dataField: 'momOrgMy_code',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOrgMy.MomOrgMy_code',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOrgMy_code: string;

    @NgField({
        originalDataField: 'name',
        dataField: 'momOrgMy_name',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOrgMy.MomOrgMy_name',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momOrgMy_name: string;

    @NgObject({
        dataField: 'momOrgMy_treeinfo',
        originalDataField: 'treeinfo',
        hierarchyType:'parent',
        type: ParentHierarchyInfoBed9Entity
    })
    momOrgMy_treeinfo: ParentHierarchyInfoBed9Entity;
}