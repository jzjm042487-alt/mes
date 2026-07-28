
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { BillState000bEntity } from './billstate000bentity';
import { ProcessInstanceEf0aEntity } from './processinstanceef0aentity';
import { AdministrativeInfoAc07Entity } from './administrativeinfoac07entity';
import { GCJMSYMQYGL3778Entity } from './gcjmsymqygl3778entity';
import { GCJMSYMCQGLC092Entity } from './gcjmsymcqglc092entity';
import { GCJMSYMGCGL06bdEntity } from './gcjmsymgcgl06bdentity';
import { GCJMHQYJDGL22fcEntity } from './gcjmhqyjdgl22fcentity';
import { GCJMHQYGSGL6bcaEntity } from './gcjmhqygsgl6bcaentity';

@NgEntity({
    originalCode: "GCJMHQYGZZXGL",
    nodeCode: "gcjmhqygzzxgls",
    allowEmpty: true
})
export class GCJMHQYGZZXGLEntity extends Entity {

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
        originalDataField: 'MomWorkCenterCode',
        dataField: 'momWorkCenterCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkCenterCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWorkCenterCode: string;

    @NgField({
        originalDataField: 'MomWorkCenterName',
        dataField: 'momWorkCenterName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkCenterName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momWorkCenterName: string;

    @NgField({
        originalDataField: 'MomWorkCenterType',
        dataField: 'momWorkCenterType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomWorkCenterType',
    })
    momWorkCenterType: any;

    @NgField({
        originalDataField: 'MomMaterialPreparationCenter',
        dataField: 'momMaterialPreparationCenter',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMaterialPreparationCenter',
    })
    momMaterialPreparationCenter: any;

    @NgField({
        originalDataField: 'MomRegion',
        dataField: 'momRegion',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRegion',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momRegion: string;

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
        originalDataField: 'Momremarks',
        dataField: 'momremarks',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momremarks',

        validRules: [
            {
                type: 'maxLength',
                constraints: [5000],
                message: '最大长度为5000',
            }
        ]
    })
    momremarks: string;

    @NgField({
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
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
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy10: string;

    @NgField({
        originalDataField: 'MomlsAbandon',
        dataField: 'momlsAbandon',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomlsAbandon',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momlsAbandon: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomDataState',
    })
    momDataState: any;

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
        type: BillState000bEntity
    })
    billStatus: BillState000bEntity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstanceEf0aEntity
    })
    processInstance: ProcessInstanceEf0aEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoAc07Entity
    })
    momCreateEdit: AdministrativeInfoAc07Entity;
    @NgObject({
        dataField: 'momMomAssociatedArea',
        originalDataField: 'MomMomAssociatedArea',
        type: GCJMSYMQYGL3778Entity
    })
    momMomAssociatedArea: GCJMSYMQYGL3778Entity;
    @NgObject({
        dataField: 'momAssociatedPlant',
        originalDataField: 'MomAssociatedPlant',
        type: GCJMSYMCQGLC092Entity
    })
    momAssociatedPlant: GCJMSYMCQGLC092Entity;
    @NgObject({
        dataField: 'momAssociatedFactory',
        originalDataField: 'MomAssociatedFactory',
        type: GCJMSYMGCGL06bdEntity
    })
    momAssociatedFactory: GCJMSYMGCGL06bdEntity;
    @NgObject({
        dataField: 'associatedArea',
        originalDataField: 'AssociatedArea',
        type: GCJMHQYJDGL22fcEntity
    })
    associatedArea: GCJMHQYJDGL22fcEntity;
    @NgObject({
        dataField: 'associatedCompany',
        originalDataField: 'AssociatedCompany',
        type: GCJMHQYGSGL6bcaEntity
    })
    associatedCompany: GCJMHQYGSGL6bcaEntity;
}