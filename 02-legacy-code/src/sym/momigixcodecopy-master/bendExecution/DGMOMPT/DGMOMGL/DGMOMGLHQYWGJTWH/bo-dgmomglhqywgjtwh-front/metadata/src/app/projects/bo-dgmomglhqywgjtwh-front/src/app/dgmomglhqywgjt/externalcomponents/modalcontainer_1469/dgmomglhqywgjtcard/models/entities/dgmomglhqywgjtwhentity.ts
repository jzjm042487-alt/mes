
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer1469dgmomglhqywgjtcardAdministrativeInfoAc1bEntity } from './administrativeinfoac1bentity';
import { Modalcontainer1469dgmomglhqywgjtcardAttachmentInfoF616Entity } from './attachmentinfof616entity';

@NgEntity({
    originalCode: "DGMOMGLHQYWGJTWH",
    nodeCode: "dgmomglhqywgjtwhs"
})
export class Modalcontainer1469dgmomglhqywgjtcardDGMOMGLHQYWGJTWHEntity extends Entity {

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
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MombendCode',
        dataField: 'mombendCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MombendCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mombendCode: string;

    @NgField({
        originalDataField: 'MombendName',
        dataField: 'mombendName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MombendName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    mombendName: string;

    @NgField({
        originalDataField: 'MomLeftStrSecLength',
        dataField: 'momLeftStrSecLength',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLeftStrSecLength',
    })
    momLeftStrSecLength: any;

    @NgField({
        originalDataField: 'MomRightStrSecLength',
        dataField: 'momRightStrSecLength',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomRightStrSecLength',
    })
    momRightStrSecLength: any;

    @NgField({
        originalDataField: 'MomBendingRadius',
        dataField: 'momBendingRadius',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBendingRadius',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBendingRadius: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlsAbandon',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlsAbandon: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomImg',
        dataField: 'momImg',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomImg',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momImg: string;

    @NgField({
        originalDataField: 'MomTemplateValue',
        dataField: 'momTemplateValue',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '1',
        path: 'MomTemplateValue',
    })
    momTemplateValue: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer1469dgmomglhqywgjtcardAdministrativeInfoAc1bEntity
    })
    momCreateEdit: Modalcontainer1469dgmomglhqywgjtcardAdministrativeInfoAc1bEntity;
    @NgObject({
        dataField: 'momDrawFileUP',
        originalDataField: 'MomDrawFileUP',
        type: Modalcontainer1469dgmomglhqywgjtcardAttachmentInfoF616Entity
    })
    momDrawFileUP: Modalcontainer1469dgmomglhqywgjtcardAttachmentInfoF616Entity;
}