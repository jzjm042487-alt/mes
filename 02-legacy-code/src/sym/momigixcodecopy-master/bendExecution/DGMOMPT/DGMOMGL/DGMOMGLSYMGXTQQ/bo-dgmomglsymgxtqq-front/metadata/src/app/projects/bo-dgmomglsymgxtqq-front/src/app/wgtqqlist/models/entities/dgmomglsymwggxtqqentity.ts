
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo41faEntity } from './administrativeinfo41faentity';

@NgEntity({
    originalCode: "DGMOMGLSYMWGGXTQQ",
    nodeCode: "dgmomglsymwggxtqqs",
    allowEmpty: true
})
export class DGMOMGLSYMWGGXTQQEntity extends Entity {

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
        originalDataField: 'RNumber',
        dataField: 'rNumber',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'RNumber',
    })
    rNumber: any;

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
        type: AdministrativeInfo41faEntity
    })
    momCreateEdit: AdministrativeInfo41faEntity;
}