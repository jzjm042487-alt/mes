
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { UnWeldTemsmsEntity } from './unweldtemsmsentity';
import { AdministrativeInfo37b6Entity } from './administrativeinfo37b6entity';
import { DgFgmPartType9ca1Entity } from './dgfgmparttype9ca1entity';
import { GCJMSYMGCGLFd91Entity } from './gcjmsymgcglfd91entity';
import { DGMOMGLYJYZZJY9950Entity } from './dgmomglyjyzzjy9950entity';

@NgEntity({
    originalCode: "UnconvenlWeldTems",
    nodeCode: "unconvenlWeldTemss",
    allowEmpty: true
})
export class UnconvenlWeldTemsEntity extends Entity {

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
        originalDataField: 'MomFormInfo',
        dataField: 'momFormInfo',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomFormInfo',

        validRules: [
            {
                type: 'maxLength',
                constraints: [360],
                message: '最大长度为360',
            }
        ]
    })
    momFormInfo: string;

    @NgList({
        dataField: 'unWeldTemsmss',
        originalDataField: '',
        type: UnWeldTemsmsEntity

    })

    unWeldTemsmss: EntityList<UnWeldTemsmsEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo37b6Entity
    })
    momCreateEdit: AdministrativeInfo37b6Entity;
    @NgObject({
        dataField: 'momPartType',
        originalDataField: 'MomPartType',
        type: DgFgmPartType9ca1Entity
    })
    momPartType: DgFgmPartType9ca1Entity;
    @NgObject({
        dataField: 'momWorkShop',
        originalDataField: 'MomWorkShop',
        type: GCJMSYMGCGLFd91Entity
    })
    momWorkShop: GCJMSYMGCGLFd91Entity;
    @NgObject({
        dataField: 'momMakeStandard',
        originalDataField: 'MomMakeStandard',
        type: DGMOMGLYJYZZJY9950Entity
    })
    momMakeStandard: DGMOMGLYJYZZJY9950Entity;
}