
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "Process",
    nodeCode: "process"
})
export class Modalcontainer4102hqysdgspzcardDgYjyStandardProcessAe6AEntity extends Entity {

    @NgField({
        originalDataField: 'Process',
        dataField: 'process',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Process.Process',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    process: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'process_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Process.Process_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    process_ID: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'process_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Process.Process_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    process_MomProcessName: string;

    @NgField({
        originalDataField: 'MomProcessCode',
        dataField: 'process_MomProcessCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Process.Process_MomProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    process_MomProcessCode: string;

    @NgField({
        originalDataField: 'MomProcessContent',
        dataField: 'process_MomProcessContent',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'Process.Process_MomProcessContent',
    })
    process_MomProcessContent: any;

}