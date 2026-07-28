
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMaterial",
    nodeCode: "momMaterial"
})
export class Modalcontainer3678pcsjwhDGMOMGLHQYCZGLF64bEntity extends Entity {

    @NgField({
        originalDataField: 'MomMaterial',
        dataField: 'momMaterial',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial.MomMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momMaterial: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMaterial_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial.MomMaterial_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterial_ID: string;

    @NgField({
        originalDataField: 'MomMaterialPage',
        dataField: 'momMaterial_MomMaterialPage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial.MomMaterial_MomMaterialPage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterial_MomMaterialPage: string;

    @NgField({
        originalDataField: 'MomMaterialType',
        dataField: 'momMaterial_MomMaterialType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMaterial.MomMaterial_MomMaterialType',
    })
    momMaterial_MomMaterialType: any;

    @NgField({
        originalDataField: 'MomMaterialQuality',
        dataField: 'momMaterial_MomMaterialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial.MomMaterial_MomMaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterial_MomMaterialQuality: string;

    @NgField({
        originalDataField: 'MomWorkshop',
        dataField: 'momMaterial_MomWorkshop',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial.MomMaterial_MomWorkshop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterial_MomWorkshop: string;

}