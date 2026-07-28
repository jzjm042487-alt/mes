
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "StandardProcess",
    nodeCode: "standardProcess"
})
export class Modalcontainer2586performanceallocationwhDgYjyStandardProcessB4d4Entity extends Entity {

    @NgField({
        originalDataField: 'StandardProcess',
        dataField: 'standardProcess',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandardProcess.StandardProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    standardProcess: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'standardProcess_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandardProcess.StandardProcess_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    standardProcess_ID: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'standardProcess_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandardProcess.StandardProcess_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    standardProcess_MomProcessName: string;

}