
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoCC84Entity } from './administrativeinfocc84entity';

@NgEntity({
    originalCode: "DGMOMGLHQYZPCN",
    nodeCode: "dgmomglhqyzpcns",
    allowEmpty: true
})
export class DGMOMGLHQYZPCNEntity extends Entity {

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
        originalDataField: 'MomLowerLimitTurns',
        dataField: 'momLowerLimitTurns',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLowerLimitTurns',
    })
    momLowerLimitTurns: any;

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
        originalDataField: 'MomUpperLimitTurns',
        dataField: 'momUpperLimitTurns',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomUpperLimitTurns',
    })
    momUpperLimitTurns: any;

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
        originalDataField: 'MomWeldingScreensNumber',
        dataField: 'momWeldingScreensNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWeldingScreensNumber',
    })
    momWeldingScreensNumber: any;

    @NgField({
        originalDataField: 'MomSingleScreenTime',
        dataField: 'momSingleScreenTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomSingleScreenTime',
    })
    momSingleScreenTime: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDataState',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDataState: string;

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
        originalDataField: 'MomLimitTurnsRange',
        dataField: 'momLimitTurnsRange',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLimitTurnsRange',
    })
    momLimitTurnsRange: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoCC84Entity
    })
    momCreateEdit: AdministrativeInfoCC84Entity;
}