
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "DiagramFileUP",
    nodeCode: "diagramFileUP"
})
export class Modalcontainer0638dgmomglhqyzpjtwhAttachmentInfo6bbfEntity extends Entity {

    @NgField({
        originalDataField: 'AttachmentId',
        dataField: 'attachmentId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DiagramFileUP.AttachmentId',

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
        path: 'DiagramFileUP.FileName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [128],
                message: '最大长度为128',
            }
        ]
    })
    fileName: string;

    @NgField({
        originalDataField: 'FileSize',
        dataField: 'fileSize',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'DiagramFileUP.FileSize',
    })
    fileSize: any;

    @NgField({
        originalDataField: 'FileCreateTime',
        dataField: 'fileCreateTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'DiagramFileUP.FileCreateTime',
        enableTimeZone: true,
    })
    fileCreateTime: string;

}