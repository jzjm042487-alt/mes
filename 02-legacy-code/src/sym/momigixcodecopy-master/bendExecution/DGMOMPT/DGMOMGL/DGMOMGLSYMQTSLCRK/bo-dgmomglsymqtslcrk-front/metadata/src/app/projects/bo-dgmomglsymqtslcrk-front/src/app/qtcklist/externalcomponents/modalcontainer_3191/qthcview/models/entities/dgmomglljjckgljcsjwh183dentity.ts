
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMaterialId",
    nodeCode: "momMaterialId"
})
export class Modalcontainer3191qthcviewDGMOMGLLJJCKGLJCSJWH183dEntity extends Entity {

    @NgField({
        originalDataField: 'MomMaterialId',
        dataField: 'momMaterialId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialId: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomIsSpecialUse',
        dataField: 'momMaterialId_MomIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMaterialId.MomMaterialId_MomIsSpecialUse',
    })
    momMaterialId_MomIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialId.MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialId_MomUnit: string;

}