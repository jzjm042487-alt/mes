
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomlnOrOutBoundId",
    nodeCode: "momlnOrOutBoundId"
})
export class Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLSLCRKCf0dEntity extends Entity {

    @NgField({
        originalDataField: 'MomlnOrOutBoundId',
        dataField: 'momlnOrOutBoundId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlnOrOutBoundId: string;

    @NgField({
        originalDataField: 'MomMaterialCode(MomMaterialId)',
        dataField: 'momlnOrOutBoundld_MomMaterialId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnOrOutBoundld_MomMaterialId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName(MomMaterialId)',
        dataField: 'momlnOrOutBoundld_MomMaterialId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnOrOutBoundld_MomMaterialId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMark(MomMaterialId)',
        dataField: 'momlnOrOutBoundld_MomMaterialId_MomMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnOrOutBoundld_MomMaterialId_MomMark: string;

    @NgField({
        originalDataField: 'MomSpecifications(MomMaterialId)',
        dataField: 'momlnOrOutBoundld_MomMaterialId_MomSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [99],
                message: '最大长度为99',
            }
        ]
    })
    momlnOrOutBoundld_MomMaterialId_MomSpecifications: string;

    @NgField({
        originalDataField: 'MomIsSpecialUse(MomMaterialId)',
        dataField: 'momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomIsSpecialUse',
    })
    momlnOrOutBoundld_MomMaterialId_MomIsSpecialUse: any;

    @NgField({
        originalDataField: 'MomUnit(MomMaterialId)',
        dataField: 'momlnOrOutBoundld_MomMaterialId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlnOrOutBoundId.MomlnOrOutBoundld_MomMaterialId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momlnOrOutBoundld_MomMaterialId_MomUnit: string;

}