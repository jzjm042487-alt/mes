
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer9345gcjmsymgcglwhformBillState7748Entity } from './billstate7748entity';
import { Modalcontainer9345gcjmsymgcglwhformProcessInstanceA037Entity } from './processinstancea037entity';
import { Modalcontainer9345gcjmsymgcglwhformAdministrativeInfoD663Entity } from './administrativeinfod663entity';
import { Modalcontainer9345gcjmsymgcglwhformGCJMHQYGSGL2a42Entity } from './gcjmhqygsgl2a42entity';
import { Modalcontainer9345gcjmsymgcglwhformGCJMHQYJDGL6372Entity } from './gcjmhqyjdgl6372entity';

@NgEntity({
    originalCode: "GCJMSYMGCGL",
    nodeCode: "gcjmsymgcgls"
})
export class Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLEntity extends Entity {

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
        originalDataField: 'MomFactoryCode',
        dataField: 'momFactoryCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryCode: string;

    @NgField({
        originalDataField: 'MomFactoryName',
        dataField: 'momFactoryName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryName: string;

    @NgField({
        originalDataField: 'MomFactoryShortName',
        dataField: 'momFactoryShortName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryShortName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryShortName: string;

    @NgField({
        originalDataField: 'MomFactoryType',
        dataField: 'momFactoryType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryType: string;

    @NgField({
        originalDataField: 'MomFactoryAddress',
        dataField: 'momFactoryAddress',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFactoryAddress',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFactoryAddress: string;

    @NgField({
        originalDataField: 'MomAffiliatedCompany',
        dataField: 'momAffiliatedCompany',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAffiliatedCompany',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAffiliatedCompany: string;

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
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomRemarks',
    })
    momRemarks: any;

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
        originalDataField: 'MomAffiliatedBase',
        dataField: 'momAffiliatedBase',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAffiliatedBase',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAffiliatedBase: string;

    @NgField({
        originalDataField: 'MomDataStatus',
        dataField: 'momDataStatus',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataStatus',
    })
    momDataStatus: any;

    @NgField({
        originalDataField: 'MomSysId',
        dataField: 'momSysId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSysId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSysId: string;

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: Modalcontainer9345gcjmsymgcglwhformBillState7748Entity
    })
    billStatus: Modalcontainer9345gcjmsymgcglwhformBillState7748Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: Modalcontainer9345gcjmsymgcglwhformProcessInstanceA037Entity
    })
    processInstance: Modalcontainer9345gcjmsymgcglwhformProcessInstanceA037Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer9345gcjmsymgcglwhformAdministrativeInfoD663Entity
    })
    momCreateEdit: Modalcontainer9345gcjmsymgcglwhformAdministrativeInfoD663Entity;
    @NgObject({
        dataField: 'associatedCompany',
        originalDataField: 'AssociatedCompany',
        type: Modalcontainer9345gcjmsymgcglwhformGCJMHQYGSGL2a42Entity
    })
    associatedCompany: Modalcontainer9345gcjmsymgcglwhformGCJMHQYGSGL2a42Entity;
    @NgObject({
        dataField: 'associatedArea',
        originalDataField: 'AssociatedArea',
        type: Modalcontainer9345gcjmsymgcglwhformGCJMHQYJDGL6372Entity
    })
    associatedArea: Modalcontainer9345gcjmsymgcglwhformGCJMHQYJDGL6372Entity;
}