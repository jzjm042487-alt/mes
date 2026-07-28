
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer7657gcjmsymcqglwhformBillState2d91Entity } from './billstate2d91entity';
import { Modalcontainer7657gcjmsymcqglwhformProcessInstance71baEntity } from './processinstance71baentity';
import { Modalcontainer7657gcjmsymcqglwhformAdministrativeInfo87f2Entity } from './administrativeinfo87f2entity';
import { Modalcontainer7657gcjmsymcqglwhformGCJMSYMGCGL8a60Entity } from './gcjmsymgcgl8a60entity';

@NgEntity({
    originalCode: "GCJMSYMCQGL",
    nodeCode: "gcjmsymcqgls"
})
export class Modalcontainer7657gcjmsymcqglwhformGCJMSYMCQGLEntity extends Entity {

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
        originalDataField: 'MomPlantCode',
        dataField: 'momPlantCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPlantCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPlantCode: string;

    @NgField({
        originalDataField: 'MomPlantName',
        dataField: 'momPlantName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPlantName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPlantName: string;

    @NgField({
        originalDataField: 'MomPlantType',
        dataField: 'momPlantType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPlantType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPlantType: string;

    @NgField({
        originalDataField: 'MomAffiliatedFactory',
        dataField: 'momAffiliatedFactory',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAffiliatedFactory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAffiliatedFactory: string;

    @NgField({
        originalDataField: 'MomDataType',
        dataField: 'momDataType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDataType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDataType: string;

    @NgField({
        originalDataField: 'MomRemarks',
        dataField: 'momRemarks',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRemarks',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momRemarks: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy2: string;

    @NgField({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy3: string;

    @NgField({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy4',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy4: string;

    @NgField({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy5',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy5: string;

    @NgField({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy6',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy6: string;

    @NgField({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy7',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy7: string;

    @NgField({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy8',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy8: string;

    @NgField({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy9',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy9: string;

    @NgField({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy10',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBy10: string;

    @NgField({
        originalDataField: 'MomDataStatus',
        dataField: 'momDataStatus',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataStatus',
    })
    momDataStatus: any;

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: Modalcontainer7657gcjmsymcqglwhformBillState2d91Entity
    })
    billStatus: Modalcontainer7657gcjmsymcqglwhformBillState2d91Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: Modalcontainer7657gcjmsymcqglwhformProcessInstance71baEntity
    })
    processInstance: Modalcontainer7657gcjmsymcqglwhformProcessInstance71baEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer7657gcjmsymcqglwhformAdministrativeInfo87f2Entity
    })
    momCreateEdit: Modalcontainer7657gcjmsymcqglwhformAdministrativeInfo87f2Entity;
    @NgObject({
        dataField: 'momAssociatedFactory',
        originalDataField: 'MomAssociatedFactory',
        type: Modalcontainer7657gcjmsymcqglwhformGCJMSYMGCGL8a60Entity
    })
    momAssociatedFactory: Modalcontainer7657gcjmsymcqglwhformGCJMSYMGCGL8a60Entity;
}