
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';

@NgEntity({
    originalCode: "MomToolinaId",
    nodeCode: "momToolinaId"
})
export class DGMOMGLSYMGJGZJCXXB9c3aEntity extends Entity {

    @NgField({
        originalDataField: 'MomToolinaId',
        dataField: 'momToolinaId',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momToolinaId: string;

    @NgField({
        originalDataField: 'ID',
        dataField: 'momToolinaId_ID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_ID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momToolinaId_ID: string;

    @NgField({
        originalDataField: 'MomMaterialCode',
        dataField: 'momToolinaId_MomMaterialCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomMaterialCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momToolinaId_MomMaterialCode: string;

    @NgField({
        originalDataField: 'MomMaterialName',
        dataField: 'momToolinaId_MomMaterialName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomMaterialName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momToolinaId_MomMaterialName: string;

    @NgField({
        originalDataField: 'MomMaterialType',
        dataField: 'momToolinaId_MomMaterialType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomMaterialType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momToolinaId_MomMaterialType: string;

    @NgField({
        originalDataField: 'MomModelNumber',
        dataField: 'momToolinaId_MomModelNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomModelNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momToolinaId_MomModelNumber: string;

    @NgField({
        originalDataField: 'MomSpecification',
        dataField: 'momToolinaId_MomSpecification',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomSpecification',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momToolinaId_MomSpecification: string;

    @NgField({
        originalDataField: 'MomType',
        dataField: 'momToolinaId_MomType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momToolinaId_MomType: string;

    @NgField({
        originalDataField: 'MomUnit',
        dataField: 'momToolinaId_MomUnit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomToolinaId.MomToolinaId_MomUnit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momToolinaId_MomUnit: string;

}