
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "LJTHHelpVo",
    nodeCode: "ljthHelpVos",
    allowEmpty: true
})
export class Modalcontainer5248ljthhelplistLJTHHelpVoEntity extends Entity {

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
        originalDataField: 'PartDrawingNumber',
        dataField: 'partDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    partDrawingNumber: string;

    @NgField({
        originalDataField: 'ProcessRouteLine',
        dataField: 'processRouteLine',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ProcessRouteLine',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    processRouteLine: string;

    @NgField({
        originalDataField: 'PartDrawingCode',
        dataField: 'partDrawingCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartDrawingCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    partDrawingCode: string;

    @NgField({
        originalDataField: 'PartDrawingName',
        dataField: 'partDrawingName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartDrawingName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    partDrawingName: string;

    @NgField({
        originalDataField: 'PartSpecifications',
        dataField: 'partSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    partSpecifications: string;

    @NgField({
        originalDataField: 'PartNumber',
        dataField: 'partNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'PartNumber',
    })
    partNumber: any;

    @NgField({
        originalDataField: 'MomMaterial',
        dataField: 'momMaterial',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterial: string;

    @NgField({
        originalDataField: 'MomWeight',
        dataField: 'momWeight',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWeight',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWeight: string;

    @NgField({
        originalDataField: 'MomPartNumber',
        dataField: 'momPartNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momPartNumber: string;

    @NgField({
        originalDataField: 'MomBJGUID',
        dataField: 'momBJGUID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBJGUID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBJGUID: string;

}