
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0638dgmomglhqyzpjtwhAttachmentInfo6bbfEntity } from './attachmentinfo6bbfentity';

@NgEntity({
    originalCode: "DGMOMHQYZPJT",
    nodeCode: "dgmomhqyzpjts"
})
export class Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTEntity extends Entity {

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
        originalDataField: 'DiagramName',
        dataField: 'diagramName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DiagramName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    diagramName: string;

    @NgField({
        originalDataField: 'DiagramCode',
        dataField: 'diagramCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DiagramCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    diagramCode: string;

    @NgField({
        originalDataField: 'DiagramFileimg',
        dataField: 'diagramFileimg',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DiagramFileimg',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    diagramFileimg: string;

    @NgField({
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomlsAbandon',
    })
    momlsAbandon: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'diagramFileUP',
        originalDataField: 'DiagramFileUP',
        type: Modalcontainer0638dgmomglhqyzpjtwhAttachmentInfo6bbfEntity
    })
    diagramFileUP: Modalcontainer0638dgmomglhqyzpjtwhAttachmentInfo6bbfEntity;
}