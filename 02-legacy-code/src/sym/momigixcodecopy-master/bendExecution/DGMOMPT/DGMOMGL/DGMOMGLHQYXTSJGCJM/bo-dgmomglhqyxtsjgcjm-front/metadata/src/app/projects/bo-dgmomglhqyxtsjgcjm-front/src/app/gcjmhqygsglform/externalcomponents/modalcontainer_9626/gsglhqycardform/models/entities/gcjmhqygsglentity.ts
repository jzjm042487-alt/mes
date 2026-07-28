
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer9626gsglhqycardformBillState8d18Entity } from './billstate8d18entity';
import { Modalcontainer9626gsglhqycardformProcessInstance3966Entity } from './processinstance3966entity';
import { Modalcontainer9626gsglhqycardformAdministrativeInfoB51BEntity } from './administrativeinfob51bentity';

@NgEntity({
    originalCode: "GCJMHQYGSGL",
    nodeCode: "gcjmhqygsgls"
})
export class Modalcontainer9626gsglhqycardformGCJMHQYGSGLEntity extends Entity {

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
        originalDataField: 'MomSerialNumber',
        dataField: 'momSerialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSerialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momSerialNumber: string;

    @NgField({
        originalDataField: 'MomCompanyCode',
        dataField: 'momCompanyCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompanyCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momCompanyCode: string;

    @NgField({
        originalDataField: 'MomCompanyName',
        dataField: 'momCompanyName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompanyName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momCompanyName: string;

    @NgField({
        originalDataField: 'MomCompanyAddress',
        dataField: 'momCompanyAddress',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompanyAddress',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momCompanyAddress: string;

    @NgField({
        originalDataField: 'MomCompanyTel',
        dataField: 'momCompanyTel',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCompanyTel',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momCompanyTel: string;

    @NgField({
        originalDataField: 'MomCompanyType',
        dataField: 'momCompanyType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomCompanyType',
    })
    momCompanyType: any;

    @NgField({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [5000],
                message: '最大长度为5000',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomBy2',
    })
    momBy2: any;

    @NgField({
        originalDataField: 'Momremarks',
        dataField: 'momremarks',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momremarks',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momremarks: string;

    @NgField({
        originalDataField: 'MomIsAbandom',
        dataField: 'momIsAbandom',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: 'Flase',
        path: 'MomIsAbandom',
    })
    momIsAbandom: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: Modalcontainer9626gsglhqycardformBillState8d18Entity
    })
    billStatus: Modalcontainer9626gsglhqycardformBillState8d18Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: Modalcontainer9626gsglhqycardformProcessInstance3966Entity
    })
    processInstance: Modalcontainer9626gsglhqycardformProcessInstance3966Entity;
    @NgObject({
        dataField: 'momCreate',
        originalDataField: 'MomCreate',
        type: Modalcontainer9626gsglhqycardformAdministrativeInfoB51BEntity
    })
    momCreate: Modalcontainer9626gsglhqycardformAdministrativeInfoB51BEntity;
}