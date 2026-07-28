
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLHQYCZGL5ac4Entity } from './dgmomglhqyczgl5ac4entity';
import { AdministrativeInfo6733Entity } from './administrativeinfo6733entity';

@NgEntity({
    originalCode: "DGMOMGLHQYRCLGXCN",
    nodeCode: "dgmomglhqyrclgxcns",
    allowEmpty: true
})
export class DGMOMGLHQYRCLGXCNEntity extends Entity {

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
        originalDataField: 'MomLowerLimitWallThickness',
        dataField: 'momLowerLimitWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLowerLimitWallThickness',
    })
    momLowerLimitWallThickness: any;

    @NgField({
        originalDataField: 'MomUpperLimitWallThickness',
        dataField: 'momUpperLimitWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomUpperLimitWallThickness',
    })
    momUpperLimitWallThickness: any;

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
        originalDataField: 'MomUpperLimitOperator',
        dataField: 'momUpperLimitOperator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomUpperLimitOperator',
    })
    momUpperLimitOperator: any;

    @NgField({
        originalDataField: 'MomHotPressureScreenNo',
        dataField: 'momHotPressureScreenNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHotPressureScreenNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momHotPressureScreenNo: string;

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

    @NgObject({
        dataField: 'momMaterialnew',
        originalDataField: 'MomMaterialnew',
        type: DGMOMGLHQYCZGL5ac4Entity
    })
    momMaterialnew: DGMOMGLHQYCZGL5ac4Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo6733Entity
    })
    momCreateEdit: AdministrativeInfo6733Entity;
}