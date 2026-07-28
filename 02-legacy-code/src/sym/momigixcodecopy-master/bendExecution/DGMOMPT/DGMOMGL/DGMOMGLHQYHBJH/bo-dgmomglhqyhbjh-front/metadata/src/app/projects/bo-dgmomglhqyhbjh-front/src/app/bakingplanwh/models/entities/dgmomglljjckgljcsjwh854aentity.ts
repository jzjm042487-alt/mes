
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomMaterialID",
    nodeCode: "momMaterialID"
})
export class DGMOMGLLJJCKGLJCSJWH854aEntity extends Entity {

    @NgField({
        originalDataField: 'MomMaterialID',
        dataField: 'momMaterialID',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialID: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momMaterialID_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterialID_ID: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momMaterialID_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialID_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momMaterialID_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialID_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momMaterialID_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialID_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momMaterialID_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momMaterialID_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momMaterialID_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialID.MomMaterialID_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialID_MomUnit: string;

}