
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo6dcbEntity } from './administrativeinfo6dcbentity';

@NgEntity({
    originalCode: "DGMOMGLHQYZPGXTQQ",
    nodeCode: "dgmomglhqyzpgxtqqs",
    allowEmpty: true
})
export class DGMOMGLHQYZPGXTQQEntity extends Entity {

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
        originalDataField: 'MomUpperLimitTurns',
        dataField: 'momUpperLimitTurns',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomUpperLimitTurns',
    })
    momUpperLimitTurns: any;

    @NgField({
        originalDataField: 'MomLowerLimitTurns',
        dataField: 'momLowerLimitTurns',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLowerLimitTurns',
    })
    momLowerLimitTurns: any;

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

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo6dcbEntity
    })
    momCreateEdit: AdministrativeInfo6dcbEntity;
}