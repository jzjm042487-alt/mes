
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomDrawFileUP",
    nodeCode: "momDrawFileUP"
})
export class Modalcontainer1469dgmomglhqywgjtcardAttachmentInfoF616Entity extends Entity {

    @NgField({
        originalDataField: 'AttachmentId',
        dataField: 'attachmentId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDrawFileUP.AttachmentId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    attachmentId: string;

    @NgField({
        originalDataField: 'FileName',
        dataField: 'fileName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDrawFileUP.FileName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [512],
                message: '最大长度为512',
            }
        ]
    })
    fileName: string;

    @NgField({
        originalDataField: 'FileSize',
        dataField: 'fileSize',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDrawFileUP.FileSize',
    })
    fileSize: any;

    @NgField({
        originalDataField: 'FileCreateTime',
        dataField: 'fileCreateTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDrawFileUP.FileCreateTime',
        enableTimeZone: true,
    })
    fileCreateTime: string;

}