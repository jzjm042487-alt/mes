
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLHQYHBJHMXEntity } from './dgmomglhqyhbjhmxentity';
import { GspUser0c4fEntity } from './gspuser0c4fentity';
import { DGMOMGLHQYBZGL927eEntity } from './dgmomglhqybzgl927eentity';
import { DGMOMGLLJJCKGLCKXXB8c1Entity } from './dgmomglljjckglckxxb8c1entity';
import { DGMOMGLCLFSCGL51d6Entity } from './dgmomglclfscgl51d6entity';
import { AdministrativeInfo04c6Entity } from './administrativeinfo04c6entity';
import { DgYjyClassesManageE896Entity } from './dgyjyclassesmanagee896entity';
import { DGMOMGLHQYHBJHMB3144Entity } from './dgmomglhqyhbjhmb3144entity';
import { BillStateA0b7Entity } from './billstatea0b7entity';
import { ProcessInstance33a1Entity } from './processinstance33a1entity';

@NgEntity({
    originalCode: "DGMOMGLHQYHBJH",
    nodeCode: "dgmomglhqyhbjhs",
    allowEmpty: true
})
export class DGMOMGLHQYHBJHEntity extends Entity {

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
        originalDataField: 'MomCode',
        dataField: 'momCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momCode: string;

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
        originalDataField: 'MomBakingStatus',
        dataField: 'momBakingStatus',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomBakingStatus',
    })
    momBakingStatus: any;

    @NgList({
        dataField: 'dgmomglhqyhbjhmxs',
        originalDataField: '',
        type: DGMOMGLHQYHBJHMXEntity

    })

    dgmomglhqyhbjhmxs: EntityList<DGMOMGLHQYHBJHMXEntity>;
    @NgObject({
        dataField: 'momEmployeeID',
        originalDataField: 'MomEmployeeID',
        type: GspUser0c4fEntity
    })
    momEmployeeID: GspUser0c4fEntity;
    @NgObject({
        dataField: 'momTeamGroup',
        originalDataField: 'MomTeamGroup',
        type: DGMOMGLHQYBZGL927eEntity
    })
    momTeamGroup: DGMOMGLHQYBZGL927eEntity;
    @NgObject({
        dataField: 'momWareHouse',
        originalDataField: 'MomWareHouse',
        type: DGMOMGLLJJCKGLCKXXB8c1Entity
    })
    momWareHouse: DGMOMGLLJJCKGLCKXXB8c1Entity;
    @NgObject({
        dataField: 'momProductionManagement',
        originalDataField: 'MomProductionManagement',
        type: DGMOMGLCLFSCGL51d6Entity
    })
    momProductionManagement: DGMOMGLCLFSCGL51d6Entity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo04c6Entity
    })
    momCreateEdit: AdministrativeInfo04c6Entity;
    @NgObject({
        dataField: 'momClassesId',
        originalDataField: 'MomClassesId',
        type: DgYjyClassesManageE896Entity
    })
    momClassesId: DgYjyClassesManageE896Entity;
    @NgObject({
        dataField: 'momTemplateId',
        originalDataField: 'MomTemplateId',
        type: DGMOMGLHQYHBJHMB3144Entity
    })
    momTemplateId: DGMOMGLHQYHBJHMB3144Entity;
    @NgObject({
        dataField: 'billStatus',
        originalDataField: 'BillStatus',
        type: BillStateA0b7Entity
    })
    billStatus: BillStateA0b7Entity;
    @NgObject({
        dataField: 'processInstance',
        originalDataField: 'ProcessInstance',
        type: ProcessInstance33a1Entity
    })
    processInstance: ProcessInstance33a1Entity;
}