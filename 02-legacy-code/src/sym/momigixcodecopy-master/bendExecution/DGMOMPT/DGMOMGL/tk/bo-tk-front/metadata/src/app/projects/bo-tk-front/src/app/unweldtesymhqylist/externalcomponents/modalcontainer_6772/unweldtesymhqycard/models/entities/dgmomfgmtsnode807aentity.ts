
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInspectionNode",
    nodeCode: "momInspectionNode"
})
export class Modalcontainer6772unweldtesymhqycardDgMomFgmTSnode807aEntity extends Entity {

    @NgField({
        originalDataField: 'MomInspectionNode',
        dataField: 'momInspectionNode',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionNode.MomInspectionNode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momInspectionNode: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momInspectionNode_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionNode.MomInspectionNode_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInspectionNode_ID: string;

    @NgField({
        originalDataField: 'MomTsNode',
        dataField: 'momInspectionNode_MomTsNode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionNode.MomInspectionNode_MomTsNode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momInspectionNode_MomTsNode: string;

}