
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomEndProcess",
    nodeCode: "momEndProcess"
})
export class Modalcontainer3678pcsjwhDgYjyStandardProcess43caEntity extends Entity {

    @NgField({
        originalDataField: 'MomEndProcess',
        dataField: 'momEndProcess',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEndProcess.MomEndProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEndProcess: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momEndProcess_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEndProcess.MomEndProcess_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEndProcess_ID: string;

    @NgField({
        originalDataField: 'MomProcessType',
        dataField: 'momEndProcess_MomProcessType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomEndProcess.MomEndProcess_MomProcessType',
    })
    momEndProcess_MomProcessType: any;

    @NgField({
        originalDataField: 'MomProcessCode',
        dataField: 'momEndProcess_MomProcessCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEndProcess.MomEndProcess_MomProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momEndProcess_MomProcessCode: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'momEndProcess_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEndProcess.MomEndProcess_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momEndProcess_MomProcessName: string;

    @NgField({
        originalDataField: 'MomProcessContent',
        dataField: 'momEndProcess_MomProcessContent',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomEndProcess.MomEndProcess_MomProcessContent',
    })
    momEndProcess_MomProcessContent: any;

    @NgField({
        originalDataField: 'MomAffiliatedFactory',
        dataField: 'momEndProcess_MomAffiliatedFactory',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEndProcess.MomEndProcess_MomAffiliatedFactory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEndProcess_MomAffiliatedFactory: string;

}