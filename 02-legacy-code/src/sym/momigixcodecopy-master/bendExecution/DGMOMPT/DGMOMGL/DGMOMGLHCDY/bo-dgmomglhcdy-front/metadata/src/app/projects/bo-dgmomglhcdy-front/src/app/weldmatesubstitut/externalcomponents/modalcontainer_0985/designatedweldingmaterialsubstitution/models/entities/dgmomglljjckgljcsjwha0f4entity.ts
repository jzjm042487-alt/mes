
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomSubstituteMateriallD",
    nodeCode: "momSubstituteMateriallD"
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHA0f4Entity extends Entity {

    @NgField({
        originalDataField: 'MomSubstituteMateriallD',
        dataField: 'momSubstituteMateriallD',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSubstituteMateriallD.MomSubstituteMateriallD',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSubstituteMateriallD: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momSubstituteMateriallD_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSubstituteMateriallD.MomSubstituteMateriallD_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSubstituteMateriallD_ID: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momSubstituteMateriallD_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momSubstituteMateriallD_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momSubstituteMateriallD_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSubstituteMateriallD.MomSubstituteMateriallD_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momSubstituteMateriallD_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momSubstituteMateriallD_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSubstituteMateriallD.MomSubstituteMateriallD_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momSubstituteMateriallD_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momSubstituteMateriallD_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSubstituteMateriallD.MomSubstituteMateriallD_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momSubstituteMateriallD_MomSpecifications: string;

}