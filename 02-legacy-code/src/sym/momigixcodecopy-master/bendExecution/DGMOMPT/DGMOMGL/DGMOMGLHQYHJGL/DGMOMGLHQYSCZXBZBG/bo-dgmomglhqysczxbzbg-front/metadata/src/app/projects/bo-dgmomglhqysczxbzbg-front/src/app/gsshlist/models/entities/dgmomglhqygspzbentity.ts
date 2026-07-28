
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo10aaEntity } from './administrativeinfo10aaentity';
import { DispatchOrder3aa2Entity } from './dispatchorder3aa2entity';
import { GspUser76ecEntity } from './gspuser76ecentity';
import { GspUser3c91Entity } from './gspuser3c91entity';
import { DGMOMGLHQYSCZXBHBZ91a6Entity } from './dgmomglhqysczxbhbz91a6entity';

@NgEntity({
    originalCode: "DGMOMGLHQYGSPZB",
    nodeCode: "dgmomglhqygspzbs",
    allowEmpty: true
})
export class DGMOMGLHQYGSPZBEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomOriginalWorkHours',
        dataField: 'momOriginalWorkHours',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOriginalWorkHours',
    })
    momOriginalWorkHours: any;

    @NgField({
        originalDataField: 'MomActualHour',
        dataField: 'momActualHour',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomActualHour',
    })
    momActualHour: any;

    @NgField({
        originalDataField: 'MomAuditStatus',
        dataField: 'momAuditStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomAuditStatus',
    })
    momAuditStatus: any;

    @NgField({
        originalDataField: 'MomAuditTime',
        dataField: 'momAuditTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomAuditTime',
        enableTimeZone: true,
    })
    momAuditTime: string;

    @NgField({
        originalDataField: 'MomAdjustTime',
        dataField: 'momAdjustTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomAdjustTime',
        enableTimeZone: true,
    })
    momAdjustTime: string;

    @NgField({
        originalDataField: 'MomCodeNumber',
        dataField: 'momCodeNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCodeNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCodeNumber: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo10aaEntity
    })
    momCreateEdit: AdministrativeInfo10aaEntity;
    @NgObject({
        dataField: 'momDispatcherOrderId',
        originalDataField: 'MomDispatcherOrderId',
        type: DispatchOrder3aa2Entity
    })
    momDispatcherOrderId: DispatchOrder3aa2Entity;
    @NgObject({
        dataField: 'momAuditUser',
        originalDataField: 'MomAuditUser',
        type: GspUser76ecEntity
    })
    momAuditUser: GspUser76ecEntity;
    @NgObject({
        dataField: 'momAdjuster',
        originalDataField: 'MomAdjuster',
        type: GspUser3c91Entity
    })
    momAdjuster: GspUser3c91Entity;
    @NgObject({
        dataField: 'momBhbzMxId',
        originalDataField: 'MomBhbzMxId',
        type: DGMOMGLHQYSCZXBHBZ91a6Entity
    })
    momBhbzMxId: DGMOMGLHQYSCZXBHBZ91a6Entity;
}