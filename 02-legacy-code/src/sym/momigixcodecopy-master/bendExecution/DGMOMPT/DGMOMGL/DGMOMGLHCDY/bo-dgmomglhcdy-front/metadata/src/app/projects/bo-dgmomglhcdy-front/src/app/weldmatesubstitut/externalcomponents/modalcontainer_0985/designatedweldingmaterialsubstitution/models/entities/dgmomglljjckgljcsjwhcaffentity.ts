
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMateriallD",
    nodeCode: "momMateriallD"
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHCaffEntity extends Entity {

    @NgField({
        originalDataField: 'MomMateriallD',
        dataField: 'momMateriallD',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMateriallD.MomMateriallD',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMateriallD: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMateriallD_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMateriallD.MomMateriallD_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMateriallD_ID: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMateriallD_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMateriallD.MomMateriallD_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMateriallD_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momMateriallD_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMateriallD.MomMateriallD_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMateriallD_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momMateriallD_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMateriallD.MomMateriallD_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMateriallD_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momMateriallD_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMateriallD.MomMateriallD_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMateriallD_MomSpecifications: string;

}