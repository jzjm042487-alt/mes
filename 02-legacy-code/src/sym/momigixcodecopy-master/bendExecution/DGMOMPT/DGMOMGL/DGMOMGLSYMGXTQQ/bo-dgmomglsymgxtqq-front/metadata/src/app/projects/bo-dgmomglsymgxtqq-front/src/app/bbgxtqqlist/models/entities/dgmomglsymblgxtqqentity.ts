
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoC321Entity } from './administrativeinfoc321entity';

@NgEntity({
    originalCode: "DGMOMGLSYMBLGXTQQ",
    nodeCode: "dgmomglsymblgxtqqs",
    allowEmpty: true
})
export class DGMOMGLSYMBLGXTQQEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'Version',
        dataField: 'version',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'Version',
        enableTimeZone: true,
    })
    version: string;

    @NgField({
        originalDataField: 'MomLineType',
        dataField: 'momLineType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomLineType',
    })
    momLineType: any;

    @NgField({
        originalDataField: 'MomMaterialnew',
        dataField: 'momMaterialnew',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialnew',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momMaterialnew: string;

    @NgField({
        originalDataField: 'MomUpperLimitWallThickness',
        dataField: 'momUpperLimitWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomUpperLimitWallThickness',
    })
    momUpperLimitWallThickness: any;

    @NgField({
        originalDataField: 'MomLowerLimitWallThickness',
        dataField: 'momLowerLimitWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLowerLimitWallThickness',
    })
    momLowerLimitWallThickness: any;

    @NgField({
        originalDataField: 'MomUpperLimitOperator',
        dataField: 'momUpperLimitOperator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomUpperLimitOperator',
    })
    momUpperLimitOperator: any;

    @NgField({
        originalDataField: 'MomLowerLimitOperator',
        dataField: 'momLowerLimitOperator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomLowerLimitOperator',
    })
    momLowerLimitOperator: any;

    @NgField({
        originalDataField: 'MomLeadTime',
        dataField: 'momLeadTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLeadTime',
    })
    momLeadTime: any;

    @NgField({
        originalDataField: 'MomWallThickrange',
        dataField: 'momWallThickrange',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWallThickrange',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momWallThickrange: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoC321Entity
    })
    momCreateEdit: AdministrativeInfoC321Entity;
}