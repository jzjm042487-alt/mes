
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomSonMaterial",
    nodeCode: "momSonMaterial"
})
export class Modalcontainer6772unweldtesymhqycardDGMOMGLHQYCZGL9e28Entity extends Entity {

    @NgField({
        originalDataField: 'MomSonMaterial',
        dataField: 'momSonMaterial',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSonMaterial.MomSonMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momSonMaterial: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momSonMaterial_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSonMaterial.MomSonMaterial_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSonMaterial_ID: string;

    @NgField({
        originalDataField: 'MomMaterialQuality',
        dataField: 'momSonMaterial_MomMaterialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSonMaterial.MomSonMaterial_MomMaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momSonMaterial_MomMaterialQuality: string;

}