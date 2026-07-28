
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomStandardProcessId",
    nodeCode: "momStandardProcessId"
})
export class Modalcontainer4046zzpconfigcardDgYjyStandardProcessC550Entity extends Entity {

    @NgField({
        originalDataField: 'MomStandardProcessId',
        dataField: 'momStandardProcessId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStandardProcessId.MomStandardProcessId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStandardProcessId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momStandardProcessId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStandardProcessId.MomStandardProcessId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStandardProcessId_ID: string;

    @NgField({
        originalDataField: 'MomProcessType',
        dataField: 'momStandardProcessId_MomProcessType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomStandardProcessId.MomStandardProcessId_MomProcessType',
    })
    momStandardProcessId_MomProcessType: any;

    @NgField({
        originalDataField: 'MomProcessCode',
        dataField: 'momStandardProcessId_MomProcessCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStandardProcessId.MomStandardProcessId_MomProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momStandardProcessId_MomProcessCode: string;

    @NgField({
        originalDataField: 'MomProcessName',
        dataField: 'momStandardProcessId_MomProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStandardProcessId.MomStandardProcessId_MomProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momStandardProcessId_MomProcessName: string;

}