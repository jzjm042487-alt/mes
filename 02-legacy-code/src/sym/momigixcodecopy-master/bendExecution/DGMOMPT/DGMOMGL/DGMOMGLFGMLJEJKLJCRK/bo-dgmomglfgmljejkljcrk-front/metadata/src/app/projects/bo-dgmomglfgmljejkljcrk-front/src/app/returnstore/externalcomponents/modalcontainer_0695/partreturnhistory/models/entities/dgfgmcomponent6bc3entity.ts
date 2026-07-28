
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomPartList",
    nodeCode: "momPartList"
})
export class Modalcontainer0695partreturnhistoryDgFgmComponent6bc3Entity extends Entity {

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
        originalDataField: 'SingleWeight',
        dataField: 'momPartList_SingleWeight',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_SingleWeight',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_SingleWeight: string;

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
        originalDataField: 'RouteLine',
        dataField: 'momPartList_RouteLine',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_RouteLine',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_RouteLine: string;

    @NgField({
        originalDataField: 'SsbjGuid',
        dataField: 'momPartList_SsbjGuid',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartList.MomPartList_SsbjGuid',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPartList_SsbjGuid: string;

}