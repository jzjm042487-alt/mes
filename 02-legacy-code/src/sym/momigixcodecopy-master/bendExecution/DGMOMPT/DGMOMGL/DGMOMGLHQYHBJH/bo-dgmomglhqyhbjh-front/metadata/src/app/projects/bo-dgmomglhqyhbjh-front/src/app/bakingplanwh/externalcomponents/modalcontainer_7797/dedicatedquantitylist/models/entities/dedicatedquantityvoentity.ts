
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "DedicatedQuantityVo",
    nodeCode: "dedicatedQuantityVos",
    allowEmpty: true
})
export class Modalcontainer7797dedicatedquantitylistDedicatedQuantityVoEntity extends Entity {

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
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomPartDrawingNumber',
        dataField: 'momPartDrawingNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPartDrawingNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPartDrawingNumber: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialName: string;

    @NgField({
        originalDataField: 'MomBrand',
        dataField: 'momBrand',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBrand',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBrand: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSpecifications: string;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'ckId',
        dataField: 'ckId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ckId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    ckId: string;

    @NgField({
        originalDataField: 'wlId',
        dataField: 'wlId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'wlId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    wlId: string;

}