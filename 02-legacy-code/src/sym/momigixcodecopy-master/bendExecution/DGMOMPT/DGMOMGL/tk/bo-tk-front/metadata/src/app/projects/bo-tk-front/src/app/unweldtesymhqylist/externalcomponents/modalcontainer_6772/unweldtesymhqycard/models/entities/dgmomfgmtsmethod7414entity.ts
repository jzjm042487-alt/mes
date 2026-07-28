
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomInspectionType",
    nodeCode: "momInspectionType"
})
export class Modalcontainer6772unweldtesymhqycardDgMomFgmTSmethod7414Entity extends Entity {

    @NgField({
        originalDataField: 'MomInspectionType',
        dataField: 'momInspectionType',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionType.MomInspectionType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInspectionType: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momInspectionType_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionType.MomInspectionType_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInspectionType_ID: string;

    @NgField({
        originalDataField: 'MomTsMethod',
        dataField: 'momInspectionType_MomTsMethod',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionType.MomInspectionType_MomTsMethod',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momInspectionType_MomTsMethod: string;

}