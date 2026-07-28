
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { BillStateB576Entity } from './billstateb576entity';
import { ProcessInstance29e8Entity } from './processinstance29e8entity';
import { AdministrativeInfoF513Entity } from './administrativeinfof513entity';
import { GCJMSYMCQGLF05cEntity } from './gcjmsymcqglf05centity';
import { GCJMHQYJDGL0274Entity } from './gcjmhqyjdgl0274entity';
import { GCJMSYMGCGL1317Entity } from './gcjmsymgcgl1317entity';
import { GCJMHQYGSGL6b7eEntity } from './gcjmhqygsgl6b7eentity';

@NgEntity({
    originalCode: "GCJMSYMQYGL",
    nodeCode: "gcjmsymqygls",
    allowEmpty: true
})
export class GCJMSYMQYGLEntity extends Entity {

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
        originalDataField: 'MomRegionCode',
        dataField: 'momRegionCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRegionCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momRegionCode: string;

    @NgField({
        originalDataField: 'MomAreaName',
        dataField: 'momAreaName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAreaName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momAreaName: string;

    @NgField({
        originalDataField: 'MomHead',
        dataField: 'momHead',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHead',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHead: string;

    @NgField({
        originalDataField: 'MomPlantArea',
        dataField: 'momPlantArea',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPlantArea',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPlantArea: string;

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

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillStateB576Entity
    })
    billStatus: BillStateB576Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance29e8Entity
    })
    processInstance: ProcessInstance29e8Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoF513Entity
    })
    momCreateEdit: AdministrativeInfoF513Entity;
    @NgObject({
        dataField: 'momAssociatedPlant',
        originalDataField: 'MomAssociatedPlant',
        type: GCJMSYMCQGLF05cEntity
    })
    momAssociatedPlant: GCJMSYMCQGLF05cEntity;
    @NgObject({
        dataField: 'associatedArea',
        originalDataField: 'AssociatedArea',
        type: GCJMHQYJDGL0274Entity
    })
    associatedArea: GCJMHQYJDGL0274Entity;
    @NgObject({
        dataField: 'momAssociatedFactory',
        originalDataField: 'MomAssociatedFactory',
        type: GCJMSYMGCGL1317Entity
    })
    momAssociatedFactory: GCJMSYMGCGL1317Entity;
    @NgObject({
        dataField: 'associatedCompany',
        originalDataField: 'AssociatedCompany',
        type: GCJMHQYGSGL6b7eEntity
    })
    associatedCompany: GCJMHQYGSGL6b7eEntity;
}