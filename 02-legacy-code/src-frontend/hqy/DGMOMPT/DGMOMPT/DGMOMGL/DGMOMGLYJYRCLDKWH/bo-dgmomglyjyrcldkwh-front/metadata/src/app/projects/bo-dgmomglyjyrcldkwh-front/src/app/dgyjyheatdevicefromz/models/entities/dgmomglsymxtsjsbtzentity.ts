
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { SbcnxqEntity } from './sbcnxqentity';
import { BillState6b23Entity } from './billstate6b23entity';
import { ProcessInstance3f10Entity } from './processinstance3f10entity';
import { GCJMSYMGCGL7278Entity } from './gcjmsymgcgl7278entity';
import { AdministrativeInfo4d58Entity } from './administrativeinfo4d58entity';
import { SysOrg3041Entity } from './sysorg3041entity';
import { DgYjylineManagement8a4aEntity } from './dgyjylinemanagement8a4aentity';
import { DGMOMGLHQYBZGLA8f0Entity } from './dgmomglhqybzgla8f0entity';
import { GCJMHQYGZZXGL912bEntity } from './gcjmhqygzzxgl912bentity';

@NgEntity({
    originalCode: "DGMOMGLSYMXTSJSBTZ",
    nodeCode: "dgmomglsymxtsjsbtzs",
    allowEmpty: true
})
export class DGMOMGLSYMXTSJSBTZEntity extends Entity {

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
        originalDataField: 'MomEquipmentNumber',
        dataField: 'momEquipmentNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentNumber: string;

    @NgField({
        originalDataField: 'MomEquipmentName',
        dataField: 'momEquipmentName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentName: string;

    @NgField({
        originalDataField: 'MomSpecificationModel',
        dataField: 'momSpecificationModel',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSpecificationModel',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSpecificationModel: string;

    @NgField({
        originalDataField: 'MomTypeNumber',
        dataField: 'momTypeNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTypeNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTypeNumber: string;

    @NgField({
        originalDataField: 'MomTypeName',
        dataField: 'momTypeName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomTypeName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momTypeName: string;

    @NgField({
        originalDataField: 'MomEquipmentPrimarySecondary',
        dataField: 'momEquipmentPrimarySecondary',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentPrimarySecondary',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momEquipmentPrimarySecondary: string;

    @NgField({
        originalDataField: 'MomFunctionLocation',
        dataField: 'momFunctionLocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFunctionLocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momFunctionLocation: string;

    @NgField({
        originalDataField: 'MomInstallationLocation',
        dataField: 'momInstallationLocation',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomInstallationLocation',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momInstallationLocation: string;

    @NgField({
        originalDataField: 'MomDepartmentCharge',
        dataField: 'momDepartmentCharge',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDepartmentCharge',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDepartmentCharge: string;

    @NgField({
        originalDataField: 'MomSupplier',
        dataField: 'momSupplier',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomSupplier',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momSupplier: string;

    @NgField({
        originalDataField: 'MomDateManufacture',
        dataField: 'momDateManufacture',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDateManufacture',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDateManufacture: string;

    @NgField({
        originalDataField: 'MomDeviceStatus',
        dataField: 'momDeviceStatus',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomDeviceStatus',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momDeviceStatus: string;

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
        originalDataField: 'MomRemarks',
        dataField: 'momRemarks',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomRemarks',
    })
    momRemarks: any;

    @NgField({
        originalDataField: 'MomBy11',
        dataField: 'momBy11',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomBy11',
    })
    momBy11: any;

    @NgField({
        originalDataField: 'MomUpdateUser',
        dataField: 'momUpdateUser',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomUpdateUser',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momUpdateUser: string;

    @NgField({
        originalDataField: 'MomEnableStatus',
        dataField: 'momEnableStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomEnableStatus',
    })
    momEnableStatus: any;

    @NgField({
        originalDataField: 'MomEquipment',
        dataField: 'momEquipment',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomEquipment',
    })
    momEquipment: any;

    @NgField({
        originalDataField: 'MomEquipmentSize',
        dataField: 'momEquipmentSize',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomEquipmentSize',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momEquipmentSize: string;

    @NgField({
        originalDataField: 'MomHeatLength',
        dataField: 'momHeatLength',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHeatLength',
    })
    momHeatLength: any;

    @NgField({
        originalDataField: 'MomHeatHeight',
        dataField: 'momHeatHeight',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHeatHeight',
    })
    momHeatHeight: any;

    @NgField({
        originalDataField: 'MomHeatWidth',
        dataField: 'momHeatWidth',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHeatWidth',
    })
    momHeatWidth: any;

    @NgField({
        originalDataField: 'MomMaxiWeighing',
        dataField: 'momMaxiWeighing',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomMaxiWeighing',
    })
    momMaxiWeighing: any;

    @NgList({
        dataField: 'sbcnxqs',
        originalDataField: '',
        type: SbcnxqEntity

    })

    sbcnxqs: EntityList<SbcnxqEntity>;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillState6b23Entity
    })
    billStatus: BillState6b23Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance3f10Entity
    })
    processInstance: ProcessInstance3f10Entity;
    @NgObject({
        dataField: 'momWorkshop',
        originalDataField: 'MomWorkshop',
        type: GCJMSYMGCGL7278Entity
    })
    momWorkshop: GCJMSYMGCGL7278Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo4d58Entity
    })
    momCreateEdit: AdministrativeInfo4d58Entity;
    @NgObject({
        dataField: 'momOrgMy',
        originalDataField: 'MomOrgMy',
        type: SysOrg3041Entity
    })
    momOrgMy: SysOrg3041Entity;
    @NgObject({
        dataField: 'momproductionine',
        originalDataField: 'Momproductionine',
        type: DgYjylineManagement8a4aEntity
    })
    momproductionine: DgYjylineManagement8a4aEntity;
    @NgObject({
        dataField: 'momInstallationSitePlace',
        originalDataField: 'MomInstallationSitePlace',
        type: DGMOMGLHQYBZGLA8f0Entity
    })
    momInstallationSitePlace: DGMOMGLHQYBZGLA8f0Entity;
    @NgObject({
        dataField: 'momLationSiteJob',
        originalDataField: 'MomLationSiteJob',
        type: GCJMHQYGZZXGL912bEntity
    })
    momLationSiteJob: GCJMHQYGZZXGL912bEntity;
}