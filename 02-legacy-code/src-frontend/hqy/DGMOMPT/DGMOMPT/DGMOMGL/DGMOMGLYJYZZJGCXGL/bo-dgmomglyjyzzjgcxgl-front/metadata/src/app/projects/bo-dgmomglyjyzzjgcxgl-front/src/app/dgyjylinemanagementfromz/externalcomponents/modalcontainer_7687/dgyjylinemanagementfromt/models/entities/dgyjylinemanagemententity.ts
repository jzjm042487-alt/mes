
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity } from './gcjmhqygzzxgl30b9entity';
import { Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity } from './administrativeinfoc79eentity';
import { Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity } from './dgmomglljjckglkqxx2a3dentity';
import { Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity } from './dgmomglljjckglkqxxdc83entity';

@NgEntity({
    originalCode: "DgYjylineManagement",
    nodeCode: "dgYjylineManagements"
})
export class Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementEntity extends Entity {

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
        originalDataField: 'MomLineCode',
        dataField: 'momLineCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLineCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momLineCode: string;

    @NgField({
        originalDataField: 'MomLineName',
        dataField: 'momLineName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomLineName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momLineName: string;

    @NgField({
        originalDataField: 'MomProductionType',
        dataField: 'momProductionType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProductionType',
    })
    momProductionType: any;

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomLineMethod',
        dataField: 'momLineMethod',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomLineMethod',
    })
    momLineMethod: any;

    @NgField({
        originalDataField: 'MomLineState',
        dataField: 'momLineState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '1',
        path: 'MomLineState',
    })
    momLineState: any;

    @NgField({
        originalDataField: 'MomFeature',
        dataField: 'momFeature',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomFeature',
    })
    momFeature: any;

    @NgField({
        originalDataField: 'MomIsSawing',
        dataField: 'momIsSawing',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsSawing',
    })
    momIsSawing: any;

    @NgField({
        originalDataField: 'MomSawingOnelength',
        dataField: 'momSawingOnelength',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomSawingOnelength',
    })
    momSawingOnelength: any;

    @NgField({
        originalDataField: 'MomProductionlinebpan',
        dataField: 'momProductionlinebpan',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProductionlinebpan',
    })
    momProductionlinebpan: any;

    @NgField({
        originalDataField: 'MomLineType',
        dataField: 'momLineType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '1',
        path: 'MomLineType',
    })
    momLineType: any;

    @NgField({
        originalDataField: 'currentDate',
        dataField: 'currentDate',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'currentDate',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    currentDate: string;

    @NgField({
        originalDataField: 'serialNumber',
        dataField: 'serialNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'serialNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    serialNumber: string;

    @NgField({
        originalDataField: 'workshopCode',
        dataField: 'workshopCode',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'workshopCode',
    })
    workshopCode: any;

    @NgObject({
        dataField: 'momWorkCenterName',
        originalDataField: 'MomWorkCenterName',
        type: Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity
    })
    momWorkCenterName: Modalcontainer7687dgyjylinemanagementfromtGCJMHQYGZZXGL30b9Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity
    })
    momCreateEdit: Modalcontainer7687dgyjylinemanagementfromtAdministrativeInfoC79eEntity;
    @NgObject({
        dataField: 'momXBK',
        originalDataField: 'MomXBK',
        type: Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity
    })
    momXBK: Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXX2a3dEntity;
    @NgObject({
        dataField: 'momStore',
        originalDataField: 'MomStore',
        type: Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity
    })
    momStore: Modalcontainer7687dgyjylinemanagementfromtDGMOMGLLJJCKGLKQXXDc83Entity;
}