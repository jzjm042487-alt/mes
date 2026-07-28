
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4046zzpconfigcardDgYjyPartCategory9886Entity } from './dgyjypartcategory9886entity';
import { Modalcontainer4046zzpconfigcardDgFgmPartType345bEntity } from './dgfgmparttype345bentity';
import { Modalcontainer4046zzpconfigcardDgYjyStandardProcessC550Entity } from './dgyjystandardprocessc550entity';
import { Modalcontainer4046zzpconfigcardGCJMSYMGCGL7e59Entity } from './gcjmsymgcgl7e59entity';
import { Modalcontainer4046zzpconfigcardQcFormTemplate7277Entity } from './qcformtemplate7277entity';
import { Modalcontainer4046zzpconfigcardAdministrativeInfoD1DbEntity } from './administrativeinfod1dbentity';

@NgEntity({
    originalCode: "DGMOMGLSYMZZPPZ",
    nodeCode: "dgmomglsymzzppzs"
})
export class Modalcontainer4046zzpconfigcardDGMOMGLSYMZZPPZEntity extends Entity {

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
        originalDataField: 'MomProcessType',
        dataField: 'momProcessType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomProcessType',
    })
    momProcessType: any;

    @NgField({
        originalDataField: 'MomZZPForm',
        dataField: 'momZZPForm',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomZZPForm',
    })
    momZZPForm: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomEnable',
        dataField: 'momEnable',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomEnable',
    })
    momEnable: any;

    @NgObject({
        dataField: 'momComponentCategory',
        originalDataField: 'MomComponentCategory',
        type: Modalcontainer4046zzpconfigcardDgYjyPartCategory9886Entity
    })
    momComponentCategory: Modalcontainer4046zzpconfigcardDgYjyPartCategory9886Entity;
    @NgObject({
        dataField: 'momPartCategory',
        originalDataField: 'MomPartCategory',
        type: Modalcontainer4046zzpconfigcardDgFgmPartType345bEntity
    })
    momPartCategory: Modalcontainer4046zzpconfigcardDgFgmPartType345bEntity;
    @NgObject({
        dataField: 'momStandardProcessId',
        originalDataField: 'MomStandardProcessId',
        type: Modalcontainer4046zzpconfigcardDgYjyStandardProcessC550Entity
    })
    momStandardProcessId: Modalcontainer4046zzpconfigcardDgYjyStandardProcessC550Entity;
    @NgObject({
        dataField: 'momFactoryId',
        originalDataField: 'MomFactoryId',
        type: Modalcontainer4046zzpconfigcardGCJMSYMGCGL7e59Entity
    })
    momFactoryId: Modalcontainer4046zzpconfigcardGCJMSYMGCGL7e59Entity;
    @NgObject({
        dataField: 'momQualityInspectionFormId',
        originalDataField: 'MomQualityInspectionFormId',
        type: Modalcontainer4046zzpconfigcardQcFormTemplate7277Entity
    })
    momQualityInspectionFormId: Modalcontainer4046zzpconfigcardQcFormTemplate7277Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer4046zzpconfigcardAdministrativeInfoD1DbEntity
    })
    momCreateEdit: Modalcontainer4046zzpconfigcardAdministrativeInfoD1DbEntity;
}