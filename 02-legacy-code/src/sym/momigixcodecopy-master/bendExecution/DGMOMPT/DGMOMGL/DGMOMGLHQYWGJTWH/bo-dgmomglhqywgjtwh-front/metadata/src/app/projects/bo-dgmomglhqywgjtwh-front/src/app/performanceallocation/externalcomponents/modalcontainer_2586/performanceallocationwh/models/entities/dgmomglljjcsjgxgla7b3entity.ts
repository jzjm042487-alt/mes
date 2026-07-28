
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "ProcessCorrelation",
    nodeCode: "processCorrelation"
})
export class Modalcontainer2586performanceallocationwhDGMOMGLLJJCSJGXGLA7b3Entity extends Entity {

    @NgField({
        originalDataField: 'ProcessCorrelation',
        dataField: 'processCorrelation',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessCorrelation.ProcessCorrelation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    processCorrelation: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'processCorrelation_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessCorrelation.ProcessCorrelation_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    processCorrelation_ID: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'processCorrelation_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessCorrelation.ProcessCorrelation_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    processCorrelation_MomProcessName: string;

}