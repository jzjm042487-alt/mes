
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo24bbEntity } from './administrativeinfo24bbentity';
import { GCJMSYMGCGL28bcEntity } from './gcjmsymgcgl28bcentity';
import { AttachmentInfo78efEntity } from './attachmentinfo78efentity';

@NgEntity({
    originalCode: "DgYjyheatTreatment",
    nodeCode: "dgYjyheatTreatments",
    allowEmpty: true
})
export class DgYjyheatTreatmentEntity extends Entity {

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
        originalDataField: 'MomHeatNumber',
        dataField: 'momHeatNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHeatNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momHeatNumber: string;

    @NgField({
        originalDataField: 'MomPage',
        dataField: 'momPage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomPage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momPage: string;

    @NgField({
        originalDataField: 'MomMaterial',
        dataField: 'momMaterial',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterial: string;

    @NgField({
        originalDataField: 'MomHeatPreservation',
        dataField: 'momHeatPreservation',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHeatPreservation',
    })
    momHeatPreservation: any;

    @NgField({
        originalDataField: 'MomUpperLimit',
        dataField: 'momUpperLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomUpperLimit',
    })
    momUpperLimit: any;

    @NgField({
        originalDataField: 'MomLowerLimit',
        dataField: 'momLowerLimit',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomLowerLimit',
    })
    momLowerLimit: any;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomAddTime',
        dataField: 'momAddTime',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomAddTime',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momAddTime: string;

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomState',
        dataField: 'momState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomState',
    })
    momState: any;

    @NgField({
        originalDataField: 'MomNumberPage',
        dataField: 'momNumberPage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNumberPage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momNumberPage: string;

    @NgField({
        originalDataField: 'MomInStoveTemp',
        dataField: 'momInStoveTemp',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInStoveTemp',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momInStoveTemp: string;

    @NgField({
        originalDataField: 'MomInterrogSpeed',
        dataField: 'momInterrogSpeed',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInterrogSpeed',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momInterrogSpeed: string;

    @NgField({
        originalDataField: 'MomHoldingTime',
        dataField: 'momHoldingTime',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomHoldingTime',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momHoldingTime: string;

    @NgField({
        originalDataField: 'MomCoolingRate',
        dataField: 'momCoolingRate',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCoolingRate',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momCoolingRate: string;

    @NgField({
        originalDataField: 'MomCoolingType',
        dataField: 'momCoolingType',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCoolingType',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momCoolingType: string;

    @NgField({
        originalDataField: 'MomOutStoveTemp',
        dataField: 'momOutStoveTemp',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomOutStoveTemp',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momOutStoveTemp: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo24bbEntity
    })
    momCreateEdit: AdministrativeInfo24bbEntity;
    @NgObject({
        dataField: 'momWorkshop',
        originalDataField: 'MomWorkshop',
        type: GCJMSYMGCGL28bcEntity
    })
    momWorkshop: GCJMSYMGCGL28bcEntity;
    @NgObject({
        dataField: 'mompdfFile',
        originalDataField: 'MompdfFile',
        type: AttachmentInfo78efEntity
    })
    mompdfFile: AttachmentInfo78efEntity;
}