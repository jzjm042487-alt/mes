
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoDf6bEntity } from './administrativeinfodf6bentity';

@NgEntity({
    originalCode: "DGMOMGLHQYJCGXTQQ",
    nodeCode: "dgmomglhqyjcgxtqqs",
    allowEmpty: true
})
export class DGMOMGLHQYJCGXTQQEntity extends Entity {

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
        originalDataField: 'MomProcesCate',
        dataField: 'momProcesCate',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProcesCate',
    })
    momProcesCate: any;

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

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

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoDf6bEntity
    })
    momCreateEdit: AdministrativeInfoDf6bEntity;
}