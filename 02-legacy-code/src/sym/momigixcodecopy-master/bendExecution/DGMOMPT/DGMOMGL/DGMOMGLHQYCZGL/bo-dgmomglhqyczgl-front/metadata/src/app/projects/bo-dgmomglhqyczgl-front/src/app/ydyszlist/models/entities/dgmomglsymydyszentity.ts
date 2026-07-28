
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLSYMYDYSZMXEntity } from './dgmomglsymydyszmxentity';
import { AdministrativeInfo368dEntity } from './administrativeinfo368dentity';
import { DGMOMGLHQYCZGL58deEntity } from './dgmomglhqyczgl58deentity';

@NgEntity({
    originalCode: "DGMOMGLSYMYDYSZ",
    nodeCode: "dgmomglsymydyszs",
    allowEmpty: true
})
export class DGMOMGLSYMYDYSZEntity extends Entity {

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
        originalDataField: 'MomOutsideDiameter',
        dataField: 'momOutsideDiameter',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomOutsideDiameter',
    })
    momOutsideDiameter: any;

    @NgField({
        originalDataField: 'MomWallThickness',
        dataField: 'momWallThickness',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomWallThickness',
    })
    momWallThickness: any;

    @NgField({
        originalDataField: 'MomJobNumber',
        dataField: 'momJobNumber',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomJobNumber',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momJobNumber: string;

    @NgField({
        originalDataField: 'MomHardnessBc',
        dataField: 'momHardnessBc',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomHardnessBc',
    })
    momHardnessBc: any;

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
        originalDataField: 'MomWorkshop',
        dataField: 'momWorkshop',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomWorkshop',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momWorkshop: string;

    @NgList({
        dataField: 'dgmomglsymydyszmxs',
        originalDataField: '',
        type: DGMOMGLSYMYDYSZMXEntity

    })

    dgmomglsymydyszmxs: EntityList<DGMOMGLSYMYDYSZMXEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo368dEntity
    })
    momCreateEdit: AdministrativeInfo368dEntity;
    @NgObject({
        dataField: 'momCZGLID',
        originalDataField: 'MomCZGLID',
        type: DGMOMGLHQYCZGL58deEntity
    })
    momCZGLID: DGMOMGLHQYCZGL58deEntity;
}