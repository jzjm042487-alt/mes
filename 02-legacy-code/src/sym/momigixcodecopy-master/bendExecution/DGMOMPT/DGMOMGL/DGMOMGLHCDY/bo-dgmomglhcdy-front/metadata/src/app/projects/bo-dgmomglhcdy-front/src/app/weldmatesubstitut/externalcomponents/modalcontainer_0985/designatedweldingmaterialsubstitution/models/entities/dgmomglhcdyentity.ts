
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYMXEntity } from './dgmomglhcdymxentity';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHCaffEntity } from './dgmomglljjckgljcsjwhcaffentity';
import { Modalcontainer0985designatedweldingmaterialsubstitutionAdministrativeInfo2dd4Entity } from './administrativeinfo2dd4entity';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLCLFSCGL9ba3Entity } from './dgmomglclfscgl9ba3entity';

@NgEntity({
    originalCode: "DGMOMGLHCDY",
    nodeCode: "dgmomglhcdys"
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYEntity extends Entity {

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
        originalDataField: 'MomSubstituteType',
        dataField: 'momSubstituteType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomSubstituteType',
    })
    momSubstituteType: any;

    @NgField({
        originalDataField: 'MomTime',
        dataField: 'momTime',
        originalDataFieldType: 'DateTime',
        initValue: '0001-01-01T00:00:00',
        path: 'MomTime',
        enableTimeZone: true,
    })
    momTime: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomUseCode',
        dataField: 'momUseCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomUseCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momUseCode: string;

    @NgField({
        originalDataField: 'MomConcat',
        dataField: 'momConcat',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomConcat',

        validRules: [
            {
                type: 'maxLength',
                constraints: [2000],
                message: '最大长度为2000',
            }
        ]
    })
    momConcat: string;

    @NgList({
        dataField: 'dgmomglhcdymxs',
        originalDataField: '',
        type: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYMXEntity

    })

    dgmomglhcdymxs: EntityList<Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYMXEntity>;
    @NgObject({
        dataField: 'momMateriallD',
        originalDataField: 'MomMateriallD',
        type: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHCaffEntity
    })
    momMateriallD: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLLJJCKGLJCSJWHCaffEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer0985designatedweldingmaterialsubstitutionAdministrativeInfo2dd4Entity
    })
    momCreateEdit: Modalcontainer0985designatedweldingmaterialsubstitutionAdministrativeInfo2dd4Entity;
    @NgObject({
        dataField: 'momPartPlanld',
        originalDataField: 'MomPartPlanld',
        type: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLCLFSCGL9ba3Entity
    })
    momPartPlanld: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLCLFSCGL9ba3Entity;
}