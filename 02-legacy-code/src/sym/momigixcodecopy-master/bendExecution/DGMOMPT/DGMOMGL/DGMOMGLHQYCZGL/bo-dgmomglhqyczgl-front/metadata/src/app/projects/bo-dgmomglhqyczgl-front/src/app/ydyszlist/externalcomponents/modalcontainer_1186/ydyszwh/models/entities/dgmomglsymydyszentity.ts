
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZMXEntity } from './dgmomglsymydyszmxentity';
import { Modalcontainer1186ydyszwhAdministrativeInfo9ac8Entity } from './administrativeinfo9ac8entity';
import { Modalcontainer1186ydyszwhDGMOMGLHQYCZGL58deEntity } from './dgmomglhqyczgl58deentity';

@NgEntity({
    originalCode: "DGMOMGLSYMYDYSZ",
    nodeCode: "dgmomglsymydyszs"
})
export class Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZEntity extends Entity {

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
        type: Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZMXEntity

    })

    dgmomglsymydyszmxs: EntityList<Modalcontainer1186ydyszwhDGMOMGLSYMYDYSZMXEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer1186ydyszwhAdministrativeInfo9ac8Entity
    })
    momCreateEdit: Modalcontainer1186ydyszwhAdministrativeInfo9ac8Entity;
    @NgObject({
        dataField: 'momCZGLID',
        originalDataField: 'MomCZGLID',
        type: Modalcontainer1186ydyszwhDGMOMGLHQYCZGL58deEntity
    })
    momCZGLID: Modalcontainer1186ydyszwhDGMOMGLHQYCZGL58deEntity;
}