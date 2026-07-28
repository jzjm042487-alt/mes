
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "FlawDetection",
    nodeCode: "flawDetection"
})
export class DgMomFgmTSmethodC2eaEntity extends Entity {

    @NgField({
        originalDataField: 'FlawDetection',
        dataField: 'flawDetection',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'FlawDetection.FlawDetection',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    flawDetection: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'flawDetection_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'FlawDetection.FlawDetection_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    flawDetection_ID: string;

    @NgField({
        originalDataField: 'MomTsMethod',
        dataField: 'flawDetection_MomTsMethod',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'FlawDetection.FlawDetection_MomTsMethod',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    flawDetection_MomTsMethod: string;

}