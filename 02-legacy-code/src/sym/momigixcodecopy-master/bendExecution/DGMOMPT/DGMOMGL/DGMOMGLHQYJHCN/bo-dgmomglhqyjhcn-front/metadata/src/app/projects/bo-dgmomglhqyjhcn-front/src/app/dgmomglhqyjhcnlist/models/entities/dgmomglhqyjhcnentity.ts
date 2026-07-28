
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo195dEntity } from './administrativeinfo195dentity';

@NgEntity({
    originalCode: "DGMOMGLHQYJHCN",
    nodeCode: "dgmomglhqyjhcns",
    allowEmpty: true
})
export class DGMOMGLHQYJHCNEntity extends Entity {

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
        originalDataField: 'MomHeadNumber',
        dataField: 'momHeadNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHeadNumber',
    })
    momHeadNumber: any;

    @NgField({
        originalDataField: 'MomSingleHeadWeldTime',
        dataField: 'momSingleHeadWeldTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomSingleHeadWeldTime',
    })
    momSingleHeadWeldTime: any;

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

    @NgField({
        originalDataField: 'MomRangeUpper',
        dataField: 'momRangeUpper',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomRangeUpper',
    })
    momRangeUpper: any;

    @NgField({
        originalDataField: 'MomRangeLower',
        dataField: 'momRangeLower',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomRangeLower',
    })
    momRangeLower: any;

    @NgField({
        originalDataField: 'OuterDiameterRange',
        dataField: 'outerDiameterRange',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'OuterDiameterRange',
    })
    outerDiameterRange: any;

    @NgField({
        originalDataField: 'MomRangeUpperOperator',
        dataField: 'momRangeUpperOperator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomRangeUpperOperator',
    })
    momRangeUpperOperator: any;

    @NgField({
        originalDataField: 'MomRangeLowerOperator',
        dataField: 'momRangeLowerOperator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomRangeLowerOperator',
    })
    momRangeLowerOperator: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo195dEntity
    })
    momCreateEdit: AdministrativeInfo195dEntity;
}