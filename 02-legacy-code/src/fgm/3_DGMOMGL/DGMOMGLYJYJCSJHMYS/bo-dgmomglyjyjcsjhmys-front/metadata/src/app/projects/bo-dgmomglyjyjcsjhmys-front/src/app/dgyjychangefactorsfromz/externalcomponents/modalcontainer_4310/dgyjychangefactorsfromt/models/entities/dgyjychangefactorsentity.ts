
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4310dgyjychangefactorsfromtAdministrativeInfo9019Entity } from './administrativeinfo9019entity';
import { Modalcontainer4310dgyjychangefactorsfromtGCJMSYMGCGL224fEntity } from './gcjmsymgcgl224fentity';
import { Modalcontainer4310dgyjychangefactorsfromtGCJMHQYGZZXGL2a59Entity } from './gcjmhqygzzxgl2a59entity';
import { Modalcontainer4310dgyjychangefactorsfromtDgYjylineManagement385eEntity } from './dgyjylinemanagement385eentity';

@NgEntity({
    originalCode: "DgYjyChangeFactors",
    nodeCode: "dgYjyChangeFactorss"
})
export class Modalcontainer4310dgyjychangefactorsfromtDgYjyChangeFactorsEntity extends Entity {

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
        originalDataField: 'MomBy1',
        dataField: 'momBy1',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy1',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy1: string;

    @NgField({
        originalDataField: 'MomBy2',
        dataField: 'momBy2',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy2',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy2: string;

    @NgField({
        originalDataField: 'MomBy3',
        dataField: 'momBy3',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy3',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy3: string;

    @NgField({
        originalDataField: 'MomBy4',
        dataField: 'momBy4',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy4',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy4: string;

    @NgField({
        originalDataField: 'MomBy5',
        dataField: 'momBy5',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy5',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy5: string;

    @NgField({
        originalDataField: 'MomBy6',
        dataField: 'momBy6',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy6',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy6: string;

    @NgField({
        originalDataField: 'MomBy7',
        dataField: 'momBy7',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy7',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy7: string;

    @NgField({
        originalDataField: 'MomBy8',
        dataField: 'momBy8',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy8',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy8: string;

    @NgField({
        originalDataField: 'MomBy9',
        dataField: 'momBy9',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy9',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy9: string;

    @NgField({
        originalDataField: 'MomBy10',
        dataField: 'momBy10',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy10',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momBy10: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomChangeFactors',
        dataField: 'momChangeFactors',
        originalDataFieldType: 'Enum',
        defaultValue: '',
        initValue: '0',
        path: 'MomChangeFactors',
    })
    momChangeFactors: any;

    @NgField({
        originalDataField: 'MomChangeTimes',
        dataField: 'momChangeTimes',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomChangeTimes',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momChangeTimes: any;

    @NgField({
        originalDataField: 'MomChangeTime',
        dataField: 'momChangeTime',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomChangeTime',

        validRules: [
            {
                type: 'maxLength',
                constraints: [255],
                message: '最大长度为255',
            }
        ]
    })
    momChangeTime: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer4310dgyjychangefactorsfromtAdministrativeInfo9019Entity
    })
    momCreateEdit: Modalcontainer4310dgyjychangefactorsfromtAdministrativeInfo9019Entity;
    @NgObject({
        dataField: 'momFactoryName',
        originalDataField: 'MomFactoryName',
        type: Modalcontainer4310dgyjychangefactorsfromtGCJMSYMGCGL224fEntity
    })
    momFactoryName: Modalcontainer4310dgyjychangefactorsfromtGCJMSYMGCGL224fEntity;
    @NgObject({
        dataField: 'momWorkCenterName',
        originalDataField: 'MomWorkCenterName',
        type: Modalcontainer4310dgyjychangefactorsfromtGCJMHQYGZZXGL2a59Entity
    })
    momWorkCenterName: Modalcontainer4310dgyjychangefactorsfromtGCJMHQYGZZXGL2a59Entity;
    @NgObject({
        dataField: 'momLineManagemen',
        originalDataField: 'MomLineManagemen',
        type: Modalcontainer4310dgyjychangefactorsfromtDgYjylineManagement385eEntity
    })
    momLineManagemen: Modalcontainer4310dgyjychangefactorsfromtDgYjylineManagement385eEntity;
}