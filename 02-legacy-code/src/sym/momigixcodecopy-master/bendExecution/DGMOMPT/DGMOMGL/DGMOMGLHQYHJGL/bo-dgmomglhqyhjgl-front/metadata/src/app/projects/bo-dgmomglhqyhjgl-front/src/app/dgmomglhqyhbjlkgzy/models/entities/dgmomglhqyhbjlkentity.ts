
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMHJGL1a02Entity } from './dgmomglsymhjgl1a02entity';
import { DGMOMGLLJJCKGLKCMX7949Entity } from './dgmomglljjckglkcmx7949entity';
import { GspUser6f2aEntity } from './gspuser6f2aentity';
import { DGMOMGLYKRW6b44Entity } from './dgmomglykrw6b44entity';

@NgEntity({
    originalCode: "DGMOMGLHQYHBJLK",
    nodeCode: "dgmomglhqyhbjlks"
})
export class DGMOMGLHQYHBJLKEntity extends Entity {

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
        originalDataField: 'MomCreateEdit',
        dataField: 'momCreateEdit',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCreateEdit',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCreateEdit: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomBakingStatus',
        dataField: 'momBakingStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomBakingStatus',
    })
    momBakingStatus: any;

    @NgField({
        originalDataField: 'MomBakingStartTime',
        dataField: 'momBakingStartTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomBakingStartTime',
        enableTimeZone: true,
    })
    momBakingStartTime: string;

    @NgField({
        originalDataField: 'MomBakingEndTime',
        dataField: 'momBakingEndTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomBakingEndTime',
        enableTimeZone: true,
    })
    momBakingEndTime: string;

    @NgField({
        originalDataField: 'MomBWStartTime',
        dataField: 'momBWStartTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomBWStartTime',
        enableTimeZone: true,
    })
    momBWStartTime: string;

    @NgField({
        originalDataField: 'MomMaxBWTime',
        dataField: 'momMaxBWTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomMaxBWTime',
        enableTimeZone: true,
    })
    momMaxBWTime: string;

    @NgField({
        originalDataField: 'MomMaxFurnacesNum',
        dataField: 'momMaxFurnacesNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaxFurnacesNum',
    })
    momMaxFurnacesNum: any;

    @NgField({
        originalDataField: 'MomActualFurnacesNum',
        dataField: 'momActualFurnacesNum',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomActualFurnacesNum',
    })
    momActualFurnacesNum: any;

    @NgField({
        originalDataField: 'MomType',
        dataField: 'momType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momType: string;

    @NgField({
        originalDataField: 'MomBakingNumber',
        dataField: 'momBakingNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBakingNumber',
    })
    momBakingNumber: any;

    @NgField({
        originalDataField: 'MomBakingCount',
        dataField: 'momBakingCount',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomBakingCount',
    })
    momBakingCount: any;

    @NgField({
        originalDataField: 'MomInspectionCode',
        dataField: 'momInspectionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInspectionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momInspectionCode: string;

    @NgObject({
        dataField: 'momHJGLId',
        originalDataField: 'MomHJGLId',
        type: DGMOMGLSYMHJGL1a02Entity
    })
    momHJGLId: DGMOMGLSYMHJGL1a02Entity;
    @NgObject({
        dataField: 'momInventoryId',
        originalDataField: 'MomInventoryId',
        type: DGMOMGLLJJCKGLKCMX7949Entity
    })
    momInventoryId: DGMOMGLLJJCKGLKCMX7949Entity;
    @NgObject({
        dataField: 'momEmployeeId',
        originalDataField: 'MomEmployeeId',
        type: GspUser6f2aEntity
    })
    momEmployeeId: GspUser6f2aEntity;
    @NgObject({
        dataField: 'momMigrationTaskId',
        originalDataField: 'MomMigrationTaskId',
        type: DGMOMGLYKRW6b44Entity
    })
    momMigrationTaskId: DGMOMGLYKRW6b44Entity;
}