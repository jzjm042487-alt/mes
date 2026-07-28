
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLHQYXZBZGLRYEntity } from './dgmomglhqyxzbzglryentity';
import { DGMOMGLHQYBZGLA6dcEntity } from './dgmomglhqybzgla6dcentity';
import { AdministrativeInfoBd7dEntity } from './administrativeinfobd7dentity';

@NgEntity({
    originalCode: "DGMOMGLHQYXZBZGL",
    nodeCode: "dgmomglhqyxzbzgls",
    allowEmpty: true
})
export class DGMOMGLHQYXZBZGLEntity extends Entity {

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
        originalDataField: 'MomGroupName',
        dataField: 'momGroupName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomGroupName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momGroupName: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'editflag',
        dataField: 'editflag',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'editflag',
    })
    editflag: any;

    @NgField({
        originalDataField: 'MomIsDefaultTeam',
        dataField: 'momIsDefaultTeam',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomIsDefaultTeam',
    })
    momIsDefaultTeam: any;

    @NgList({
        dataField: 'dgmomglhqyxzbzglrys',
        originalDataField: '',
        type: DGMOMGLHQYXZBZGLRYEntity

    })

    dgmomglhqyxzbzglrys: EntityList<DGMOMGLHQYXZBZGLRYEntity>;
    @NgObject({
        dataField: 'momTeamGroupId',
        originalDataField: 'MomTeamGroupId',
        type: DGMOMGLHQYBZGLA6dcEntity
    })
    momTeamGroupId: DGMOMGLHQYBZGLA6dcEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfoBd7dEntity
    })
    momCreateEdit: AdministrativeInfoBd7dEntity;
}