
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo1c67Entity } from './administrativeinfo1c67entity';

@NgEntity({
    originalCode: "DGMOMQUALITYDATAXCFZ",
    nodeCode: "dgmomqualitydataxcfzs",
    allowEmpty: true
})
export class DGMOMQUALITYDATAXCFZEntity extends Entity {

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
        originalDataField: 'MomItemGrouping',
        dataField: 'momItemGrouping',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomItemGrouping',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momItemGrouping: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomGroupingType',
        dataField: 'momGroupingType',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '1',
        path: 'MomGroupingType',
    })
    momGroupingType: any;

    @NgField({
        originalDataField: 'MomState',
        dataField: 'momState',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomState',
    })
    momState: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo1c67Entity
    })
    momCreateEdit: AdministrativeInfo1c67Entity;
}