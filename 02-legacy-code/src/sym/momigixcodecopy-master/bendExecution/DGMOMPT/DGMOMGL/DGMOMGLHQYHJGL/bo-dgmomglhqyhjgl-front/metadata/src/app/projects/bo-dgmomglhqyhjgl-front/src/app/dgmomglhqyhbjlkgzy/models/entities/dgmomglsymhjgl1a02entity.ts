
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomHJGLId",
    nodeCode: "momHJGLId"
})
export class DGMOMGLSYMHJGL1a02Entity extends Entity {

    @NgField({
        originalDataField: 'MomHJGLId',
        dataField: 'momHJGLId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHJGLId.MomHJGLId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHJGLId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momHJGLId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHJGLId.MomHJGLId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHJGLId_ID: string;

    @NgField({
        originalDataField: 'MomDryingMachineNumber',
        dataField: 'momHJGLId_MomDryingMachineNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHJGLId.MomHJGLId_MomDryingMachineNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHJGLId_MomDryingMachineNumber: string;

    @NgField({
        originalDataField: 'MomDryingMachineName',
        dataField: 'momHJGLId_MomDryingMachineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHJGLId.MomHJGLId_MomDryingMachineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHJGLId_MomDryingMachineName: string;

    @NgField({
        originalDataField: 'MomDryingMachineType',
        dataField: 'momHJGLId_MomDryingMachineType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomHJGLId.MomHJGLId_MomDryingMachineType',
    })
    momHJGLId_MomDryingMachineType: any;

    @NgField({
        originalDataField: 'MomDryingMachineStatus',
        dataField: 'momHJGLId_MomDryingMachineStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomHJGLId.MomHJGLId_MomDryingMachineStatus',
    })
    momHJGLId_MomDryingMachineStatus: any;

}