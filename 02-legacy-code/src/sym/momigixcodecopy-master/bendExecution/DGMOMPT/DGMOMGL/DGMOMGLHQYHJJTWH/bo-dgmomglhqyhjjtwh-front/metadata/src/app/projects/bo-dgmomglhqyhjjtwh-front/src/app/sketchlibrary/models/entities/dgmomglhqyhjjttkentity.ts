
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AttachmentInfo35f1Entity } from './attachmentinfo35f1entity';
import { AdministrativeInfo541bEntity } from './administrativeinfo541bentity';

@NgEntity({
    originalCode: "DGMOMGLHQYHJJTTK",
    nodeCode: "dgmomglhqyhjjttks",
    allowEmpty: true
})
export class DGMOMGLHQYHJJTTKEntity extends Entity {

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
        originalDataField: 'MomISendVal',
        dataField: 'momISendVal',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomISendVal',
    })
    momISendVal: any;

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
        dataField: 'diagramFileUP',
        originalDataField: 'DiagramFileUP',
        type: AttachmentInfo35f1Entity
    })
    diagramFileUP: AttachmentInfo35f1Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo541bEntity
    })
    momCreateEdit: AdministrativeInfo541bEntity;
}