
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomEquipmentId",
    nodeCode: "momEquipmentId"
})
export class DGMOMGLSYMXTSJSBTZAee7Entity extends Entity {

    @NgField({
        originalDataField: 'MomEquipmentId',
        dataField: 'momEquipmentId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momEquipmentId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId_ID: string;

    @NgField({
        originalDataField: 'MomEquipmentNumber',
        dataField: 'momEquipmentId_MomEquipmentNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId_MomEquipmentNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId_MomEquipmentNumber: string;

    @NgField({
        originalDataField: 'MomEquipmentName',
        dataField: 'momEquipmentId_MomEquipmentName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId_MomEquipmentName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId_MomEquipmentName: string;

    @NgField({
        originalDataField: 'MomSpecificationModel',
        dataField: 'momEquipmentId_MomSpecificationModel',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId_MomSpecificationModel',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId_MomSpecificationModel: string;

    @NgField({
        originalDataField: 'MomTypeNumber',
        dataField: 'momEquipmentId_MomTypeNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId_MomTypeNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId_MomTypeNumber: string;

    @NgField({
        originalDataField: 'MomTypeName',
        dataField: 'momEquipmentId_MomTypeName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentId.MomEquipmentId_MomTypeName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentId_MomTypeName: string;

}