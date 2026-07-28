
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomDeviceId",
    nodeCode: "momDeviceId"
})
export class Modalcontainer6964hqyreportwindowDGMOMGLSYMXTSJSBTZ629cEntity extends Entity {

    @NgField({
        originalDataField: 'MomDeviceId',
        dataField: 'momDeviceId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDeviceId.MomDeviceId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDeviceId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momDeviceId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDeviceId.MomDeviceId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDeviceId_ID: string;

    @NgField({
        originalDataField: 'MomEquipmentNumber',
        dataField: 'momDeviceId_MomEquipmentNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDeviceId.MomDeviceId_MomEquipmentNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDeviceId_MomEquipmentNumber: string;

    @NgField({
        originalDataField: 'MomEquipmentName',
        dataField: 'momDeviceId_MomEquipmentName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDeviceId.MomDeviceId_MomEquipmentName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDeviceId_MomEquipmentName: string;

}