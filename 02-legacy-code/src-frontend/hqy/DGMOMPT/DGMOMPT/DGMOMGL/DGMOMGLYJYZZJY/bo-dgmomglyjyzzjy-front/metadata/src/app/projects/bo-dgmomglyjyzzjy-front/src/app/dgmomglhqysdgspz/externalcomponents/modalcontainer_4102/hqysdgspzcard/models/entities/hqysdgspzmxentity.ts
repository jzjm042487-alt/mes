
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4102hqysdgspzcardDgYjyStandardProcessAe6AEntity } from './dgyjystandardprocessae6aentity';
import { Modalcontainer4102hqysdgspzcardAdministrativeInfoCb96Entity } from './administrativeinfocb96entity';

@NgEntity({
    originalCode: "HQYSDGSPZMX",
    nodeCode: "hqysdgspzmxs",
    allowEmpty: true
})
export class Modalcontainer4102hqysdgspzcardHQYSDGSPZMXEntity extends Entity {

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
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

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
    parentID: string;

    @NgField({
        originalDataField: 'Coefficient1',
        dataField: 'coefficient1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Coefficient1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    coefficient1: string;

    @NgField({
        originalDataField: 'Coefficient2',
        dataField: 'coefficient2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'Coefficient2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    coefficient2: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgObject({
        dataField: 'process',
        originalDataField: 'Process',
        type: Modalcontainer4102hqysdgspzcardDgYjyStandardProcessAe6AEntity
    })
    process: Modalcontainer4102hqysdgspzcardDgYjyStandardProcessAe6AEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer4102hqysdgspzcardAdministrativeInfoCb96Entity
    })
    momCreateEdit: Modalcontainer4102hqysdgspzcardAdministrativeInfoCb96Entity;
}