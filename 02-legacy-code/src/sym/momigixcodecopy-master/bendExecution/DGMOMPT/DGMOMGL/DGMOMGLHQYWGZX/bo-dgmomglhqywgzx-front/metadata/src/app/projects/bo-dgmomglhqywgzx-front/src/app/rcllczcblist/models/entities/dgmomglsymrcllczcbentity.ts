
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo0cf6Entity } from './administrativeinfo0cf6entity';

@NgEntity({
    originalCode: "DGMOMGLSYMRCLLCZCB",
    nodeCode: "dgmomglsymrcllczcbs",
    allowEmpty: true
})
export class DGMOMGLSYMRCLLCZCBEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'MomLayerNumber',
        dataField: 'momLayerNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLayerNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momLayerNumber: string;

    @NgField({
        originalDataField: 'MomXBKId',
        dataField: 'momXBKId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomXBKId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momXBKId: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomHeatTreatmentNum',
        dataField: 'momHeatTreatmentNum',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHeatTreatmentNum',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momHeatTreatmentNum: string;

    @NgField({
        originalDataField: 'MomDispatcherOrderId',
        dataField: 'momDispatcherOrderId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherOrderId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatcherOrderId: string;

    @NgField({
        originalDataField: 'MomStyleNumber',
        dataField: 'momStyleNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomStyleNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momStyleNumber: string;

    @NgField({
        originalDataField: 'MomDispatcherDetailId',
        dataField: 'momDispatcherDetailId',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDispatcherDetailId',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDispatcherDetailId: string;

    @NgField({
        originalDataField: 'MomSpotCheckScreen',
        dataField: 'momSpotCheckScreen',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomSpotCheckScreen',
    })
    momSpotCheckScreen: any;

    @NgField({
        originalDataField: 'MomPosition',
        dataField: 'momPosition',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPosition',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momPosition: string;

    @NgField({
        originalDataField: 'MomMaterial',
        dataField: 'momMaterial',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momMaterial: string;

    @NgField({
        originalDataField: 'MomSpecifications',
        dataField: 'momSpecifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSpecifications: string;

    @NgField({
        originalDataField: 'jobNumber',
        dataField: 'jobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'jobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    jobNumber: string;

    @NgField({
        originalDataField: 'partNumber',
        dataField: 'partNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'partNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    partNumber: string;

    @NgField({
        originalDataField: 'compNumber',
        dataField: 'compNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'compNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    compNumber: string;

    @NgField({
        originalDataField: 'batchNo',
        dataField: 'batchNo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'batchNo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    batchNo: string;

    @NgField({
        originalDataField: 'materialForm',
        dataField: 'materialForm',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'materialForm',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    materialForm: string;

    @NgField({
        originalDataField: 'isQualified',
        dataField: 'isQualified',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'isQualified',
    })
    isQualified: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo0cf6Entity
    })
    momCreateEdit: AdministrativeInfo0cf6Entity;
}