
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomBBId",
    nodeCode: "momBBId"
})
export class Modalcontainer4053ljpdrwwhDGMOMGLSYMLJCRKBBA2f2Entity extends Entity {

    @NgField({
        originalDataField: 'MomBBId',
        dataField: 'momBBId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBBId.MomBBId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momBBId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momBBId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBBId.MomBBId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBBId_ID: string;

    @NgField({
        originalDataField: 'MomBoxNo',
        dataField: 'momBBId_MomBoxNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBBId.MomBBId_MomBoxNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBBId_MomBoxNo: string;

    @NgField({
        originalDataField: 'CurrentInventory',
        dataField: 'momBBId_CurrentInventory',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBBId.MomBBId_CurrentInventory',
    })
    momBBId_CurrentInventory: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momBBId_MomJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBBId.MomBBId_MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momBBId_MomJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNo',
        dataField: 'momBBId_MomPartDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBBId.MomBBId_MomPartDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momBBId_MomPartDrawingNo: string;

}