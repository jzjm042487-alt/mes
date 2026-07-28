
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWeldType",
    nodeCode: "momWeldType"
})
export class Modalcontainer6772unweldtesymhqycardDgMomFgmWeldTypeCeC3Entity extends Entity {

    @NgField({
        originalDataField: 'MomWeldType',
        dataField: 'momWeldType',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeldType.MomWeldType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWeldType: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWeldType_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeldType.MomWeldType_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWeldType_ID: string;

    @NgField({
        originalDataField: 'MomWeldTypeName',
        dataField: 'momWeldType_MomWeldTypeName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeldType.MomWeldType_MomWeldTypeName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [600],
                message: '最大长度为600',
            }
        ]
    })
    momWeldType_MomWeldTypeName: string;

}