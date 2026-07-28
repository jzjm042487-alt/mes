
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DgYjyPartCategory9886Entity } from './dgyjypartcategory9886entity';
import { DgFgmPartType345bEntity } from './dgfgmparttype345bentity';
import { DgYjyStandardProcessC550Entity } from './dgyjystandardprocessc550entity';
import { GCJMSYMGCGL7e59Entity } from './gcjmsymgcgl7e59entity';
import { QcFormTemplate7277Entity } from './qcformtemplate7277entity';
import { AdministrativeInfoD1DbEntity } from './administrativeinfod1dbentity';

@NgEntity({
    originalCode: "DGMOMGLSYMZZPPZ",
    nodeCode: "dgmomglsymzzppzs"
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
        type: DgYjyPartCategory9886Entity
    })
    momComponentCategory: DgYjyPartCategory9886Entity;
    @NgObject({
        dataField: 'momPartCategory',
        originalDataField: 'MomPartCategory',
        type: DgFgmPartType345bEntity
    })
    momPartCategory: DgFgmPartType345bEntity;
    @NgObject({
        dataField: 'momStandardProcessId',
        originalDataField: 'MomStandardProcessId',
        type: DgYjyStandardProcessC550Entity
    })
    momStandardProcessId: DgYjyStandardProcessC550Entity;
    @NgObject({
        dataField: 'momFactoryId',
        originalDataField: 'MomFactoryId',
        type: GCJMSYMGCGL7e59Entity
    })
    momFactoryId: GCJMSYMGCGL7e59Entity;
    @NgObject({
        dataField: 'momQualityInspectionFormId',
        originalDataField: 'MomQualityInspectionFormId',
        type: QcFormTemplate7277Entity
    })
    momQualityInspectionFormId: QcFormTemplate7277Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoD1DbEntity
    })
    momCreateEdit: AdministrativeInfoD1DbEntity;
}