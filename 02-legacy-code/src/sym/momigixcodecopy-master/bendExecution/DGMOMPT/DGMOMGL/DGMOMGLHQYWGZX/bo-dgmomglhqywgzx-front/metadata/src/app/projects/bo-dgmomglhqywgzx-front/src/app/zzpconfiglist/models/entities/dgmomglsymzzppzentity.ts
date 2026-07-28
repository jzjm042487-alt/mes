
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DgYjyPartCategory801dEntity } from './dgyjypartcategory801dentity';
import { DgFgmPartTypeDfDaEntity } from './dgfgmparttypedfdaentity';
import { DgYjyStandardProcessAd5AEntity } from './dgyjystandardprocessad5aentity';
import { GCJMSYMGCGL7e59Entity } from './gcjmsymgcgl7e59entity';
import { QcFormTemplate6fcbEntity } from './qcformtemplate6fcbentity';
import { AdministrativeInfo262aEntity } from './administrativeinfo262aentity';

@NgEntity({
    originalCode: "DGMOMGLSYMZZPPZ",
    nodeCode: "dgmomglsymzzppzs",
    allowEmpty: true
})
export class DGMOMGLSYMZZPPZEntity extends Entity {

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
        type: DgYjyPartCategory801dEntity
    })
    momComponentCategory: DgYjyPartCategory801dEntity;
    @NgObject({
        dataField: 'momPartCategory',
        originalDataField: 'MomPartCategory',
        type: DgFgmPartTypeDfDaEntity
    })
    momPartCategory: DgFgmPartTypeDfDaEntity;
    @NgObject({
        dataField: 'momStandardProcessId',
        originalDataField: 'MomStandardProcessId',
        type: DgYjyStandardProcessAd5AEntity
    })
    momStandardProcessId: DgYjyStandardProcessAd5AEntity;
    @NgObject({
        dataField: 'momFactoryId',
        originalDataField: 'MomFactoryId',
        type: GCJMSYMGCGL7e59Entity
    })
    momFactoryId: GCJMSYMGCGL7e59Entity;
    @NgObject({
        dataField: 'momQualityInspectionFormId',
        originalDataField: 'MomQualityInspectionFormId',
        type: QcFormTemplate6fcbEntity
    })
    momQualityInspectionFormId: QcFormTemplate6fcbEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo262aEntity
    })
    momCreateEdit: AdministrativeInfo262aEntity;
}