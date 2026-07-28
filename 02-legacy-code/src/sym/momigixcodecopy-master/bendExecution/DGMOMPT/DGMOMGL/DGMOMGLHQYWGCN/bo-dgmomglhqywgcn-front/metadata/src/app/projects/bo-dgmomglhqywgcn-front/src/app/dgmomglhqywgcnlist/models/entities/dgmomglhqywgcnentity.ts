
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfoE986Entity } from './administrativeinfoe986entity';
import { DgFgmPartTypeAc81Entity } from './dgfgmparttypeac81entity';

@NgEntity({
    originalCode: "DGMOMGLHQYWGCN",
    nodeCode: "dgmomglhqywgcns",
    allowEmpty: true
})
export class DGMOMGLHQYWGCNEntity extends Entity {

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
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomLineType',
        dataField: 'momLineType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomLineType',
    })
    momLineType: any;

    @NgField({
        originalDataField: 'MomRNumber',
        dataField: 'momRNumber',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomRNumber',
    })
    momRNumber: any;

    @NgField({
        originalDataField: 'MomSingleProcessingTime',
        dataField: 'momSingleProcessingTime',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomSingleProcessingTime',
    })
    momSingleProcessingTime: any;

    @NgField({
        originalDataField: 'WorkshopCode',
        dataField: 'workshopCode',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'WorkshopCode',
    })
    workshopCode: any;

    @NgField({
        originalDataField: 'BendMachineEquipment',
        dataField: 'bendMachineEquipment',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'BendMachineEquipment',

        validRules: [
            {
                type: 'maxLength',
                constraints: [100],
                message: '最大长度为100',
            }
        ]
    })
    bendMachineEquipment: string;

    @NgField({
        originalDataField: 'MinWallThick',
        dataField: 'minWallThick',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MinWallThick',
    })
    minWallThick: any;

    @NgField({
        originalDataField: 'MaxWallThick',
        dataField: 'maxWallThick',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MaxWallThick',
    })
    maxWallThick: any;

    @NgField({
        originalDataField: 'MinWallThickComparator',
        dataField: 'minWallThickComparator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MinWallThickComparator',
    })
    minWallThickComparator: any;

    @NgField({
        originalDataField: 'MaxWallThickComparator',
        dataField: 'maxWallThickComparator',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MaxWallThickComparator',
    })
    maxWallThickComparator: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoE986Entity
    })
    momCreateEdit: AdministrativeInfoE986Entity;
    @NgObject({
        dataField: 'momBJSCtype',
        originalDataField: 'MomBJSCtype',
        type: DgFgmPartTypeAc81Entity
    })
    momBJSCtype: DgFgmPartTypeAc81Entity;
}