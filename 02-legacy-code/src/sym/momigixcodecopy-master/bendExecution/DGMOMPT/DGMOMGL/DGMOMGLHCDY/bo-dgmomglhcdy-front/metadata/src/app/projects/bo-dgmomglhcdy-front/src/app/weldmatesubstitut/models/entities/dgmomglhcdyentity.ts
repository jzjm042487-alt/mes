
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLHCDYMXEntity } from './dgmomglhcdymxentity';
import { DGMOMGLLJJCKGLJCSJWHCaffEntity } from './dgmomglljjckgljcsjwhcaffentity';
import { AdministrativeInfo77cdEntity } from './administrativeinfo77cdentity';
import { DGMOMGLCLFSCGL9ba3Entity } from './dgmomglclfscgl9ba3entity';

@NgEntity({
    originalCode: "DGMOMGLHCDY",
    nodeCode: "dgmomglhcdys",
    allowEmpty: true
})
export class DGMOMGLHCDYEntity extends Entity {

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
        type: DGMOMGLHCDYMXEntity

    })

    dgmomglhcdymxs: EntityList<DGMOMGLHCDYMXEntity>;
    @NgObject({
        dataField: 'momMateriallD',
        originalDataField: 'MomMateriallD',
        type: DGMOMGLLJJCKGLJCSJWHCaffEntity
    })
    momMateriallD: DGMOMGLLJJCKGLJCSJWHCaffEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo77cdEntity
    })
    momCreateEdit: AdministrativeInfo77cdEntity;
    @NgObject({
        dataField: 'momPartPlanld',
        originalDataField: 'MomPartPlanld',
        type: DGMOMGLCLFSCGL9ba3Entity
    })
    momPartPlanld: DGMOMGLCLFSCGL9ba3Entity;
}