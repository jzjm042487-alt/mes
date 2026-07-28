
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMaterialnew",
    nodeCode: "momMaterialnew"
})
export class DGMOMGLHQYCZGLAA36Entity extends Entity {

    @NgField({
        originalDataField: 'MomMaterialnew',
        dataField: 'momMaterialnew',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialnew.MomMaterialnew',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momMaterialnew: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMaterialnew_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialnew.MomMaterialnew_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialnew_ID: string;

    @NgField({
        originalDataField: 'MomMaterialQuality',
        dataField: 'momMaterialnew_MomMaterialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialnew.MomMaterialnew_MomMaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialnew_MomMaterialQuality: string;

}