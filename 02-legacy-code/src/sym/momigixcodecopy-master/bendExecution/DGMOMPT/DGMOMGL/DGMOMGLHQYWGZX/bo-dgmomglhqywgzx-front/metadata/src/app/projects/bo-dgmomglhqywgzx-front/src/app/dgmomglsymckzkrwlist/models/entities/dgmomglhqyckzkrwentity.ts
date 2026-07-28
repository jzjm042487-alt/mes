
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoA4c8Entity } from './administrativeinfoa4c8entity';

@NgEntity({
    originalCode: "DGMOMGLHQYCKZKRW",
    nodeCode: "dgmomglhqyckzkrws",
    allowEmpty: true
})
export class DGMOMGLHQYCKZKRWEntity extends Entity {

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
        originalDataField: 'TaskID',
        dataField: 'taskID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'TaskID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    taskID: string;

    @NgField({
        originalDataField: 'MomState',
        dataField: 'momState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomState',
    })
    momState: any;

    @NgField({
        originalDataField: 'Stops',
        dataField: 'stops',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Stops',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    stops: string;

    @NgField({
        originalDataField: 'PartNo',
        dataField: 'partNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    partNo: string;

    @NgField({
        originalDataField: 'PartDrawingNo',
        dataField: 'partDrawingNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PartDrawingNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    partDrawingNo: string;

    @NgField({
        originalDataField: 'MaterialQuality',
        dataField: 'materialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    materialQuality: string;

    @NgField({
        originalDataField: 'OutsideDiameter',
        dataField: 'outsideDiameter',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'OutsideDiameter',
    })
    outsideDiameter: any;

    @NgField({
        originalDataField: 'WallThickness',
        dataField: 'wallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'WallThickness',
    })
    wallThickness: any;

    @NgField({
        originalDataField: 'MaterialLength',
        dataField: 'materialLength',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MaterialLength',
    })
    materialLength: any;

    @NgField({
        originalDataField: 'MaterialReallength',
        dataField: 'materialReallength',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MaterialReallength',
    })
    materialReallength: any;

    @NgField({
        originalDataField: 'Splicing',
        dataField: 'splicing',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Splicing',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    splicing: string;

    @NgField({
        originalDataField: 'boove1',
        dataField: 'boove1',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'boove1',
    })
    boove1: any;

    @NgField({
        originalDataField: 'boove2',
        dataField: 'boove2',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'boove2',
    })
    boove2: any;

    @NgField({
        originalDataField: 'MaterialNumber',
        dataField: 'materialNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MaterialNumber',
    })
    materialNumber: any;

    @NgField({
        originalDataField: 'DemandQty',
        dataField: 'demandQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'DemandQty',
    })
    demandQty: any;

    @NgField({
        originalDataField: 'ReturnQty',
        dataField: 'returnQty',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'ReturnQty',
    })
    returnQty: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomArrivalStatus',
        dataField: 'momArrivalStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomArrivalStatus',
    })
    momArrivalStatus: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoA4c8Entity
    })
    momCreateEdit: AdministrativeInfoA4c8Entity;
}