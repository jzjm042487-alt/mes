
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer8015wtqdfkwh104AttachmentInfo81c1Entity } from './attachmentinfo81c1entity';

@NgEntity({
    originalCode: "PictureBefore",
    nodeCode: "pictureBefores",
    allowEmpty: true
})
export class Modalcontainer8015wtqdfkwh104PictureBeforeEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgObject({
        dataField: 'fileInfo',
        originalDataField: 'FileInfo',
        type: Modalcontainer8015wtqdfkwh104AttachmentInfo81c1Entity
    })
    fileInfo: Modalcontainer8015wtqdfkwh104AttachmentInfo81c1Entity;
}