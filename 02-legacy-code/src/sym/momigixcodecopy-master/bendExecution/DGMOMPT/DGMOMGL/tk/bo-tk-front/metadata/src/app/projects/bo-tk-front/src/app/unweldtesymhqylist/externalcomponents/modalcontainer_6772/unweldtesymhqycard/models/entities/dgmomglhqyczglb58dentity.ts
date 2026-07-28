
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomWoodMaterial",
    nodeCode: "momWoodMaterial"
})
export class Modalcontainer6772unweldtesymhqycardDGMOMGLHQYCZGLB58dEntity extends Entity {

    @NgField({
        originalDataField: 'MomWoodMaterial',
        dataField: 'momWoodMaterial',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWoodMaterial.MomWoodMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momWoodMaterial: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momWoodMaterial_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWoodMaterial.MomWoodMaterial_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWoodMaterial_ID: string;

    @NgField({
        originalDataField: 'MomMaterialQuality',
        dataField: 'momWoodMaterial_MomMaterialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWoodMaterial.MomWoodMaterial_MomMaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWoodMaterial_MomMaterialQuality: string;

}