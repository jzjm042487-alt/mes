
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer3135yjygsdgxcardAdministrativeInfo2da3Entity } from './administrativeinfo2da3entity';

@NgEntity({
    originalCode: "prosassociationmx",
    nodeCode: "prosassociationmxs",
    allowEmpty: true
})
export class Modalcontainer3135yjygsdgxcardProsassociationmxEntity extends Entity {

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
        originalDataField: 'StandardProcess',
        dataField: 'standardProcess',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandardProcess',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    standardProcess: string;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'StandardProcessName',
        dataField: 'standardProcessName',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandardProcessName',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    standardProcessName: string;

    @NgField({
        originalDataField: 'DistributionRatio',
        dataField: 'distributionRatio',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'DistributionRatio',
    })
    distributionRatio: any;

    @NgField({
        originalDataField: 'StandardProcessCode',
        dataField: 'standardProcessCode',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'StandardProcessCode',

        validRules: [
            {
                type: 'maxLength',
                constraints: [3600],
                message: '最大长度为3600',
            }
        ]
    })
    standardProcessCode: string;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer3135yjygsdgxcardAdministrativeInfo2da3Entity
    })
    momCreateEdit: Modalcontainer3135yjygsdgxcardAdministrativeInfo2da3Entity;
}