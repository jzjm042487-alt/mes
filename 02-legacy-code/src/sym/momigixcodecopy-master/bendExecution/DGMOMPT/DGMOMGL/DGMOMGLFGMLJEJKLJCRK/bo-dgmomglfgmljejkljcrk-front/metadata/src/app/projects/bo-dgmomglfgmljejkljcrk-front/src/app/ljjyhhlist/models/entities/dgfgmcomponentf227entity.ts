
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartList",
    nodeCode: "momPartList"
})
export class DgFgmComponentF227Entity extends Entity {

    @NgField({
        originalDataField: 'MomPartList',
        dataField: 'momPartList',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartList: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momPartList_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartList_ID: string;

    @NgField({
        originalDataField: 'Drawing',
        dataField: 'momPartList_Drawing',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_Drawing',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_Drawing: string;

    @NgField({
        originalDataField: 'CompCode',
        dataField: 'momPartList_CompCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_CompCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_CompCode: string;

    @NgField({
        originalDataField: 'CompName',
        dataField: 'momPartList_CompName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_CompName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_CompName: string;

    @NgField({
        originalDataField: 'PlmName',
        dataField: 'momPartList_PlmName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_PlmName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_PlmName: string;

    @NgField({
        originalDataField: 'Qty',
        dataField: 'momPartList_Qty',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_Qty',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_Qty: string;

    @NgField({
        originalDataField: 'Mrl',
        dataField: 'momPartList_Mrl',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_Mrl',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_Mrl: string;

    @NgField({
        originalDataField: 'PlmGuige',
        dataField: 'momPartList_PlmGuige',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_PlmGuige',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_PlmGuige: string;

    @NgField({
        originalDataField: 'SeqNo',
        dataField: 'momPartList_SeqNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_SeqNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_SeqNo: string;

}