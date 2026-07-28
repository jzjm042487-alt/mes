
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer6772unweldtesymhqycardUnWeldTemsmsEntity } from './unweldtemsmsentity';
import { Modalcontainer6772unweldtesymhqycardAdministrativeInfo7688Entity } from './administrativeinfo7688entity';
import { Modalcontainer6772unweldtesymhqycardDgFgmPartType9ca1Entity } from './dgfgmparttype9ca1entity';
import { Modalcontainer6772unweldtesymhqycardGCJMSYMGCGLFd91Entity } from './gcjmsymgcglfd91entity';
import { Modalcontainer6772unweldtesymhqycardDGMOMGLYJYZZJY9950Entity } from './dgmomglyjyzzjy9950entity';

@NgEntity({
    originalCode: "UnconvenlWeldTems",
    nodeCode: "unconvenlWeldTemss"
})
export class Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsEntity extends Entity {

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
        type: Modalcontainer6772unweldtesymhqycardUnWeldTemsmsEntity

    })

    unWeldTemsmss: EntityList<Modalcontainer6772unweldtesymhqycardUnWeldTemsmsEntity>;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer6772unweldtesymhqycardAdministrativeInfo7688Entity
    })
    momCreateEdit: Modalcontainer6772unweldtesymhqycardAdministrativeInfo7688Entity;
    @NgObject({
        dataField: 'momPartType',
        originalDataField: 'MomPartType',
        type: Modalcontainer6772unweldtesymhqycardDgFgmPartType9ca1Entity
    })
    momPartType: Modalcontainer6772unweldtesymhqycardDgFgmPartType9ca1Entity;
    @NgObject({
        dataField: 'momWorkShop',
        originalDataField: 'MomWorkShop',
        type: Modalcontainer6772unweldtesymhqycardGCJMSYMGCGLFd91Entity
    })
    momWorkShop: Modalcontainer6772unweldtesymhqycardGCJMSYMGCGLFd91Entity;
    @NgObject({
        dataField: 'momMakeStandard',
        originalDataField: 'MomMakeStandard',
        type: Modalcontainer6772unweldtesymhqycardDGMOMGLYJYZZJY9950Entity
    })
    momMakeStandard: Modalcontainer6772unweldtesymhqycardDGMOMGLYJYZZJY9950Entity;
}