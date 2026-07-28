
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer2433gcjmhqyjdglcardformGspUserAd6cEntity } from './gspuserad6centity';
import { Modalcontainer2433gcjmhqyjdglcardformAdministrativeInfo6675Entity } from './administrativeinfo6675entity';
import { Modalcontainer2433gcjmhqyjdglcardformGCJMHQYGSGLAfffEntity } from './gcjmhqygsglafffentity';

@NgEntity({
    originalCode: "GCJMHQYJDGL",
    nodeCode: "gcjmhqyjdgls"
})
export class Modalcontainer2433gcjmhqyjdglcardformGCJMHQYJDGLEntity extends Entity {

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
        originalDataField: 'MomBaseCode',
        dataField: 'momBaseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseCode: string;

    @NgField({
        originalDataField: 'MomBaseName',
        dataField: 'momBaseName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseName: string;

    @NgField({
        originalDataField: 'MomBaseAddress',
        dataField: 'momBaseAddress',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseAddress',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseAddress: string;

    @NgField({
        originalDataField: 'MomBaseCompany',
        dataField: 'momBaseCompany',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBaseCompany',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBaseCompany: string;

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
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomlsAbandon',
    })
    momlsAbandon: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDataState',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDataState: string;

    @NgField({
        originalDataField: 'Momremarks',
        dataField: 'momremarks',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Momremarks',

        validRules: [
            {
                type: 'maxLength',
                constraints: [5200],
                message: '最大长度为5200',
            }
        ]
    })
    momremarks: string;

    @NgObject({
        dataField: 'momBaseLeader',
        originalDataField: 'MomBaseLeader',
        type: Modalcontainer2433gcjmhqyjdglcardformGspUserAd6cEntity
    })
    momBaseLeader: Modalcontainer2433gcjmhqyjdglcardformGspUserAd6cEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer2433gcjmhqyjdglcardformAdministrativeInfo6675Entity
    })
    momCreateEdit: Modalcontainer2433gcjmhqyjdglcardformAdministrativeInfo6675Entity;
    @NgObject({
        dataField: 'associatedCompony',
        originalDataField: 'AssociatedCompony',
        type: Modalcontainer2433gcjmhqyjdglcardformGCJMHQYGSGLAfffEntity
    })
    associatedCompony: Modalcontainer2433gcjmhqyjdglcardformGCJMHQYGSGLAfffEntity;
}