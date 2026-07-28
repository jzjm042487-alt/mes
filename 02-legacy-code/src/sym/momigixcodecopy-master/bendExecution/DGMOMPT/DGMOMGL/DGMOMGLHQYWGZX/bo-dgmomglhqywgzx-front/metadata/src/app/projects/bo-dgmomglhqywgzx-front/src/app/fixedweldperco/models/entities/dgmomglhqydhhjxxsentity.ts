
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo40dbEntity } from './administrativeinfo40dbentity';

@NgEntity({
    originalCode: "DGMOMGLHQYDHHJXXS",
    nodeCode: "dgmomglhqydhhjxxss",
    allowEmpty: true
})
export class DGMOMGLHQYDHHJXXSEntity extends Entity {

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
        originalDataField: 'ExternalDiameter',
        dataField: 'externalDiameter',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ExternalDiameter',
    })
    externalDiameter: any;

    @NgField({
        originalDataField: 'WallThickness',
        dataField: 'wallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'WallThickness',
    })
    wallThickness: any;

    @NgField({
        originalDataField: 'Rounding',
        dataField: 'rounding',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'Rounding',
    })
    rounding: any;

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
        type: AdministrativeInfo40dbEntity
    })
    momCreateEdit: AdministrativeInfo40dbEntity;
}