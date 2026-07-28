
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo0b2dEntity } from './administrativeinfo0b2dentity';
import { DGMOMGLHQYCZGLAA36Entity } from './dgmomglhqyczglaa36entity';

@NgEntity({
    originalCode: "DGMOMGLHQYBLCN",
    nodeCode: "dgmomglhqyblcns",
    allowEmpty: true
})
export class DGMOMGLHQYBLCNEntity extends Entity {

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
        originalDataField: 'MomMaterial',
        dataField: 'momMaterial',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'SA-213TP310HCbN',
        path: 'MomMaterial',
    })
    momMaterial: any;

    @NgField({
        originalDataField: 'MomLowerLimitWallThickness',
        dataField: 'momLowerLimitWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLowerLimitWallThickness',
    })
    momLowerLimitWallThickness: any;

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
        originalDataField: 'MomUpperLimitWallThickness',
        dataField: 'momUpperLimitWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomUpperLimitWallThickness',
    })
    momUpperLimitWallThickness: any;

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
        originalDataField: 'MomSingleProcessingTime',
        dataField: 'momSingleProcessingTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomSingleProcessingTime',
    })
    momSingleProcessingTime: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomWallThicknessRange',
        dataField: 'momWallThicknessRange',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWallThicknessRange',
    })
    momWallThicknessRange: any;

    @NgField({
        originalDataField: 'MomCapacity',
        dataField: 'momCapacity',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomCapacity',
    })
    momCapacity: any;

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
        originalDataField: 'MomProcessingType',
        dataField: 'momProcessingType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProcessingType',
    })
    momProcessingType: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo0b2dEntity
    })
    momCreateEdit: AdministrativeInfo0b2dEntity;
    @NgObject({
        dataField: 'momMaterialnew',
        originalDataField: 'MomMaterialnew',
        type: DGMOMGLHQYCZGLAA36Entity
    })
    momMaterialnew: DGMOMGLHQYCZGLAA36Entity;
}