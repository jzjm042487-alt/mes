
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer8888dgmomglhqyczglwhformGCJMSYMGCGL96bfEntity } from './gcjmsymgcgl96bfentity';
import { Modalcontainer8888dgmomglhqyczglwhformAdministrativeInfo0f3fEntity } from './administrativeinfo0f3fentity';

@NgEntity({
    originalCode: "DGMOMGLHQYCZGL",
    nodeCode: "dgmomglhqyczgls"
})
export class Modalcontainer8888dgmomglhqyczglwhformDGMOMGLHQYCZGLEntity extends Entity {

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
        originalDataField: 'MomMaterialPage',
        dataField: 'momMaterialPage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialPage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialPage: string;

    @NgField({
        originalDataField: 'MomMaterialType',
        dataField: 'momMaterialType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomMaterialType',
    })
    momMaterialType: any;

    @NgField({
        originalDataField: 'MomMaterialQuality',
        dataField: 'momMaterialQuality',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMaterialQuality',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMaterialQuality: string;

    @NgField({
        originalDataField: 'MomMark',
        dataField: 'momMark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomMark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momMark: string;

    @NgField({
        originalDataField: 'MomRemark',
        dataField: 'momRemark',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomRemark',

        validRules: [
            {
                type: 'maxLength',
                constraints: [5200],
                message: '最大长度为5200',
            }
        ]
    })
    momRemark: string;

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
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomSpecifiCations',
        dataField: 'momSpecifiCations',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecifiCations',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3000],
                message: '最大长度为3000',
            }
        ]
    })
    momSpecifiCations: string;

    @NgField({
        originalDataField: 'MomGroove',
        dataField: 'momGroove',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGroove',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3000],
                message: '最大长度为3000',
            }
        ]
    })
    momGroove: string;

    @NgField({
        originalDataField: 'MomIsYDCheck',
        dataField: 'momIsYDCheck',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsYDCheck',
    })
    momIsYDCheck: any;

    @NgField({
        originalDataField: 'MomHardnessTop',
        dataField: 'momHardnessTop',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHardnessTop',
    })
    momHardnessTop: any;

    @NgField({
        originalDataField: 'MomHardnessBot',
        dataField: 'momHardnessBot',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHardnessBot',
    })
    momHardnessBot: any;

    @NgField({
        originalDataField: 'MomHardnessBc',
        dataField: 'momHardnessBc',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHardnessBc',
    })
    momHardnessBc: any;

    @NgField({
        originalDataField: 'MomYTHMaterial',
        dataField: 'momYTHMaterial',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomYTHMaterial',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    momYTHMaterial: string;

    @NgObject({
        dataField: 'momWorkshop',
        originalDataField: 'MomWorkshop',
        type: Modalcontainer8888dgmomglhqyczglwhformGCJMSYMGCGL96bfEntity
    })
    momWorkshop: Modalcontainer8888dgmomglhqyczglwhformGCJMSYMGCGL96bfEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer8888dgmomglhqyczglwhformAdministrativeInfo0f3fEntity
    })
    momCreateEdit: Modalcontainer8888dgmomglhqyczglwhformAdministrativeInfo0f3fEntity;
}