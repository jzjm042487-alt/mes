
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo9901Entity } from './administrativeinfo9901entity';
import { DGMOMGLSYMGJGZJCXXB59d5Entity } from './dgmomglsymgjgzjcxxb59d5entity';
import { DGMOMGLLJJCKGLKQXX5668Entity } from './dgmomglljjckglkqxx5668entity';
import { DGMOMGLLJJCKGLHWXXD062Entity } from './dgmomglljjckglhwxxd062entity';
import { GspUser07b8Entity } from './gspuser07b8entity';
import { BillStateEa27Entity } from './billstateea27entity';
import { ProcessInstance70a5Entity } from './processinstance70a5entity';

@NgEntity({
    originalCode: "DGMOMGLSYMGJGZJYHHB",
    nodeCode: "dgmomglsymgjgzjyhhbs"
})
export class DGMOMGLSYMGJGZJYHHBEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomReplaceReturnState',
        dataField: 'momReplaceReturnState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomReplaceReturnState',
    })
    momReplaceReturnState: any;

    @NgField({
        originalDataField: 'MomGJKCIdGH',
        dataField: 'momGJKCIdGH',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGJKCIdGH',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGJKCIdGH: string;

    @NgField({
        originalDataField: 'MomReplacementTime',
        dataField: 'momReplacementTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomReplacementTime',
        enableTimeZone: true,
    })
    momReplacementTime: string;

    @NgField({
        originalDataField: 'MomReplacement',
        dataField: 'momReplacement',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReplacement',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momReplacement: string;

    @NgField({
        originalDataField: 'MomReplaceReason',
        dataField: 'momReplaceReason',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomReplaceReason',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momReplaceReason: string;

    @NgField({
        originalDataField: 'MomReturnTime',
        dataField: 'momReturnTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomReturnTime',
        enableTimeZone: true,
    })
    momReturnTime: string;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomRealReturnTime',
        dataField: 'momRealReturnTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomRealReturnTime',
        enableTimeZone: true,
    })
    momRealReturnTime: string;

    @NgField({
        originalDataField: 'MomPassOrNotPass',
        dataField: 'momPassOrNotPass',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPassOrNotPass',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPassOrNotPass: string;

    @NgField({
        originalDataField: 'MomWorkShopId',
        dataField: 'momWorkShopId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkShopId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    momWorkShopId: string;

    @NgField({
        originalDataField: 'MomProcessType',
        dataField: 'momProcessType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomProcessType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momProcessType: string;

    @NgField({
        originalDataField: 'MomProcessState',
        dataField: 'momProcessState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProcessState',
    })
    momProcessState: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo9901Entity
    })
    momCreateEdit: AdministrativeInfo9901Entity;
    @NgObject({
        dataField: 'momToolinaId',
        originalDataField: 'MomToolinaId',
        type: DGMOMGLSYMGJGZJCXXB59d5Entity
    })
    momToolinaId: DGMOMGLSYMGJGZJCXXB59d5Entity;
    @NgObject({
        dataField: 'momReservoirAreaId',
        originalDataField: 'MomReservoirAreaId',
        type: DGMOMGLLJJCKGLKQXX5668Entity
    })
    momReservoirAreaId: DGMOMGLLJJCKGLKQXX5668Entity;
    @NgObject({
        dataField: 'momGoodSalLocationId',
        originalDataField: 'MomGoodSalLocationId',
        type: DGMOMGLLJJCKGLHWXXD062Entity
    })
    momGoodSalLocationId: DGMOMGLLJJCKGLHWXXD062Entity;
    @NgObject({
        dataField: 'momProcessUser',
        originalDataField: 'MomProcessUser',
        type: GspUser07b8Entity
    })
    momProcessUser: GspUser07b8Entity;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillStateEa27Entity
    })
    billStatus: BillStateEa27Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance70a5Entity
    })
    processInstance: ProcessInstance70a5Entity;
}