
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomCZGLID",
    nodeCode: "momCZGLID"
})
export class Modalcontainer1186ydyszwhDGMOMGLHQYCZGL58deEntity extends Entity {

    @NgField({
        originalDataField: 'MomCZGLID',
        dataField: 'momCZGLID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCZGLID.MomCZGLID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCZGLID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momCZGLID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCZGLID.MomCZGLID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCZGLID_ID: string;

    @NgField({
        originalDataField: 'MomMaterialQuality',
        dataField: 'momCZGLID_MomMaterialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCZGLID.MomCZGLID_MomMaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momCZGLID_MomMaterialQuality: string;

}