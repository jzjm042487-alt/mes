
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "DGMOMGLHQYMJGL",
    nodeCode: "dgmomglhqymjgls",
    allowEmpty: true
})
export class DGMOMGLHQYMJGLEntity extends Entity {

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
        originalDataField: 'MomTemplateName',
        dataField: 'momTemplateName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTemplateName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momTemplateName: string;

    @NgField({
        originalDataField: 'MomDrawingNumber',
        dataField: 'momDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momDrawingNumber: string;

    @NgField({
        originalDataField: 'MomContent',
        dataField: 'momContent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomContent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momContent: string;

    @NgField({
        originalDataField: 'MomDateInclusion',
        dataField: 'momDateInclusion',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomDateInclusion',
        enableTimeZone: true,
    })
    momDateInclusion: string;

    @NgField({
        originalDataField: 'MomCombinedEquipment',
        dataField: 'momCombinedEquipment',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomCombinedEquipment',
    })
    momCombinedEquipment: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

}