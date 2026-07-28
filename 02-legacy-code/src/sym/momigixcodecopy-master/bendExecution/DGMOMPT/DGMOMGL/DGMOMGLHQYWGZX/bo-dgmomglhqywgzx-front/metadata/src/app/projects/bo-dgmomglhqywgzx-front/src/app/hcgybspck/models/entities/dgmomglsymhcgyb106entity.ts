
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { BillState0539Entity } from './billstate0539entity';
import { ProcessInstance0a68Entity } from './processinstance0a68entity';
import { AdministrativeInfo488eEntity } from './administrativeinfo488eentity';

@NgEntity({
    originalCode: "DGMOMGLSYMHCGYB106",
    nodeCode: "dgmomglsymhcgyB106s"
})
export class DGMOMGLSYMHCGYB106Entity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'StructuralComponent',
        dataField: 'structuralComponent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StructuralComponent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    structuralComponent: string;

    @NgField({
        originalDataField: 'BaseMaterial1',
        dataField: 'baseMaterial1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BaseMaterial1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    baseMaterial1: string;

    @NgField({
        originalDataField: 'BaseMaterial2',
        dataField: 'baseMaterial2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BaseMaterial2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    baseMaterial2: string;

    @NgField({
        originalDataField: 'WeldingMethod',
        dataField: 'weldingMethod',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WeldingMethod',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    weldingMethod: string;

    @NgField({
        originalDataField: 'WeldingMaterialGrade',
        dataField: 'weldingMaterialGrade',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WeldingMaterialGrade',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    weldingMaterialGrade: string;

    @NgField({
        originalDataField: 'Specifications',
        dataField: 'specifications',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Specifications',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    specifications: string;

    @NgField({
        originalDataField: 'WeldingCurrent',
        dataField: 'weldingCurrent',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WeldingCurrent',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    weldingCurrent: string;

    @NgField({
        originalDataField: 'WeldingVoltage',
        dataField: 'weldingVoltage',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WeldingVoltage',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    weldingVoltage: string;

    @NgField({
        originalDataField: 'WeldingSpeed',
        dataField: 'weldingSpeed',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'WeldingSpeed',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    weldingSpeed: string;

    @NgField({
        originalDataField: 'PreheatingTemperature',
        dataField: 'preheatingTemperature',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'PreheatingTemperature',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    preheatingTemperature: string;

    @NgField({
        originalDataField: 'InterpassTemperature',
        dataField: 'interpassTemperature',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'InterpassTemperature',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    interpassTemperature: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomNotes',

        validRules: [
            {
                type: 'maxLength',
                constraints: [500],
                message: '最大长度为500',
            }
        ]
    })
    momNotes: string;

    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillState0539Entity
    })
    billStatus: BillState0539Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance0a68Entity
    })
    processInstance: ProcessInstance0a68Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo488eEntity
    })
    momCreateEdit: AdministrativeInfo488eEntity;
}