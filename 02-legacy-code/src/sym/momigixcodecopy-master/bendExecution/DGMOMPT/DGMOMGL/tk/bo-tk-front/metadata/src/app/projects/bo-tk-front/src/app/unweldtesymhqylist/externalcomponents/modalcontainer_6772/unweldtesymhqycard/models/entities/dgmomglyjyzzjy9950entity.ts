
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMakeStandard",
    nodeCode: "momMakeStandard"
})
export class Modalcontainer6772unweldtesymhqycardDGMOMGLYJYZZJY9950Entity extends Entity {

    @NgField({
        originalDataField: 'MomMakeStandard',
        dataField: 'momMakeStandard',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMakeStandard.MomMakeStandard',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMakeStandard: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMakeStandard_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMakeStandard.MomMakeStandard_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMakeStandard_ID: string;

    @NgField({
        originalDataField: 'MomLevelName',
        dataField: 'momMakeStandard_MomLevelName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMakeStandard.MomMakeStandard_MomLevelName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMakeStandard_MomLevelName: string;

}