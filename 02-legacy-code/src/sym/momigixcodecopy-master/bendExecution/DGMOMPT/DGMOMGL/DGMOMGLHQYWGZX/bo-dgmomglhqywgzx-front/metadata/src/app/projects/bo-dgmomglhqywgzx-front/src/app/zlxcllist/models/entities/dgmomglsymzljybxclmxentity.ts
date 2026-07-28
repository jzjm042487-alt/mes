
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo4a93Entity } from './administrativeinfo4a93entity';
import { AttachmentInfoFca9Entity } from './attachmentinfofca9entity';

@NgEntity({
    originalCode: "DGMOMGLSYMZLJYBXCLMX",
    nodeCode: "dgmomglsymzljybxclmxs",
    allowEmpty: true
})
export class DGMOMGLSYMZLJYBXCLMXEntity extends Entity {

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

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomChildTitle',
        dataField: 'momChildTitle',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomChildTitle',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momChildTitle: string;

    @NgField({
        originalDataField: 'MomLinkInformation',
        dataField: 'momLinkInformation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLinkInformation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momLinkInformation: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo4a93Entity
    })
    momCreateEdit: AdministrativeInfo4a93Entity;
    @NgObject({
        dataField: 'momPictureId',
        originalDataField: 'MomPictureId',
        type: AttachmentInfoFca9Entity
    })
    momPictureId: AttachmentInfoFca9Entity;
}