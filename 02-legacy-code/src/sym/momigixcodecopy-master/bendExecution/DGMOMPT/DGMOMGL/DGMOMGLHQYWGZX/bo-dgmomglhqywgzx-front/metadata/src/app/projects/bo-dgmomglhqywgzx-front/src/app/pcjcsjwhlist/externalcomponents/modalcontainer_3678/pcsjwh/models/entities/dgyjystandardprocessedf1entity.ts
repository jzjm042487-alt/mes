
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomStartProcess",
    nodeCode: "momStartProcess"
})
export class Modalcontainer3678pcsjwhDgYjyStandardProcessEdf1Entity extends Entity {

    @NgField({
        originalDataField: 'MomStartProcess',
        dataField: 'momStartProcess',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStartProcess.MomStartProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStartProcess: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momStartProcess_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStartProcess.MomStartProcess_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStartProcess_ID: string;

    @NgField({
        originalDataField: 'MomProcessType',
        dataField: 'momStartProcess_MomProcessType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomStartProcess.MomStartProcess_MomProcessType',
    })
    momStartProcess_MomProcessType: any;

    @NgField({
        originalDataField: 'MomProcessCode',
        dataField: 'momStartProcess_MomProcessCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStartProcess.MomStartProcess_MomProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momStartProcess_MomProcessCode: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'momStartProcess_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStartProcess.MomStartProcess_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momStartProcess_MomProcessName: string;

    @NgField({
        originalDataField: 'MomProcessContent',
        dataField: 'momStartProcess_MomProcessContent',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomStartProcess.MomStartProcess_MomProcessContent',
    })
    momStartProcess_MomProcessContent: any;

}